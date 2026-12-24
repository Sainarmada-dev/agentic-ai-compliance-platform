package dev.sainarmada.compliance.governance;
import dev.sainarmada.compliance.agent.WorkflowSupervisor;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class ReviewService {
    public record AuditEvent(Instant at,String actor,String action) {}
    public record Report(UUID id,WorkflowSupervisor.Report workflow,ReportEvaluation.Result evaluation,String reviewStatus,List<AuditEvent> audit) {}
    private final Map<UUID,Report> reports=new ConcurrentHashMap<>();
    private final ReportEvaluation evaluator=new ReportEvaluation();
    public Report create(WorkflowSupervisor.Report workflow,String actor){
        var report=new Report(UUID.randomUUID(),workflow,evaluator.evaluate(workflow.advisory(),workflow.retrievedPolicyIds()),"PENDING_HUMAN_REVIEW",List.of(new AuditEvent(Instant.now(),actor,"REPORT_CREATED")));
        reports.put(report.id(),report);return report;
    }
    public Optional<Report> get(UUID id){return Optional.ofNullable(reports.get(id));}
    public Optional<Report> review(UUID id,String actor){
        return Optional.ofNullable(reports.computeIfPresent(id,(key,old)->{
            if(!old.reviewStatus().equals("PENDING_HUMAN_REVIEW"))return old;
            var events=new ArrayList<>(old.audit());events.add(new AuditEvent(Instant.now(),actor,"ANALYST_ACKNOWLEDGED"));
            return new Report(id,old.workflow(),old.evaluation(),"ANALYST_ACKNOWLEDGED",List.copyOf(events));
        }));
    }
}
