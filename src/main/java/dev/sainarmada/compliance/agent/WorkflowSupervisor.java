package dev.sainarmada.compliance.agent;
import dev.sainarmada.compliance.domain.OnboardingCase;
import dev.sainarmada.compliance.ai.ComplianceAiService;
import java.util.*;
import java.util.function.Function;
public class WorkflowSupervisor {
    public record Step(String agent,String status,String detail) {}
    public record Report(UUID caseId,int riskScore,String riskLevel,List<Step> steps,
        String advisory,List<String> retrievedPolicyIds,String decisionStatus) {}
    private final Function<OnboardingCase,ComplianceAiService.Analysis> analysis;
    public WorkflowSupervisor(Function<OnboardingCase,ComplianceAiService.Analysis> analysis){this.analysis=analysis;}
    public Report run(OnboardingCase value){
        var steps=new ArrayList<Step>();
        steps.add(new Step("onboarding","COMPLETE","Synthetic case loaded"));
        var risk=value.assessment();
        steps.add(new Step("risk","COMPLETE","Deterministic risk assessment preserved"));
        String advisory=""; List<String> policies=List.of();
        try {
            var result=analysis.apply(value);
            advisory=result.narrative(); policies=List.copyOf(result.retrievedPolicyIds());
            steps.add(new Step("policy-analysis","COMPLETE","Advisory generated"));
            steps.add(new Step("evaluation",advisory==null||advisory.isBlank()||policies.isEmpty()?"REVIEW_REQUIRED":"BASIC_CHECK_PASSED","Checks presence only; not factual verification"));
        } catch(RuntimeException ex){
            steps.add(new Step("policy-analysis","FAILED","Model or retrieval unavailable"));
            steps.add(new Step("evaluation","SKIPPED","No reliable advisory"));
        }
        steps.add(new Step("reporting","COMPLETE","Human review required"));
        return new Report(value.id(),risk.score(),risk.level().name(),List.copyOf(steps),advisory,policies,"PENDING_HUMAN_REVIEW");
    }
}
