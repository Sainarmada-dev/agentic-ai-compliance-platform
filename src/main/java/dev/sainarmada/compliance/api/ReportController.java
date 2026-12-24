package dev.sainarmada.compliance.api;
import dev.sainarmada.compliance.agent.WorkflowSupervisor;
import dev.sainarmada.compliance.governance.ReviewService;
import dev.sainarmada.compliance.service.CaseService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.UUID;
@RestController
@Profile("ai")
@RequestMapping("/api/v1/reports")
public class ReportController {
    private final CaseService cases;private final WorkflowSupervisor supervisor;private final ReviewService reports;
    public ReportController(CaseService cases,WorkflowSupervisor supervisor,ReviewService reports){this.cases=cases;this.supervisor=supervisor;this.reports=reports;}
    private String actor(Principal p){return p==null?"local-demo":p.getName();}
    @PostMapping("/cases/{id}")
    public ResponseEntity<ReviewService.Report> create(@PathVariable UUID id,Principal p){return cases.get(id).map(supervisor::run).map(w->reports.create(w,actor(p))).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
    @GetMapping("/{id}")
    public ResponseEntity<ReviewService.Report> get(@PathVariable UUID id){return reports.get(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
    @PostMapping("/{id}/acknowledge")
    public ResponseEntity<ReviewService.Report> review(@PathVariable UUID id,Principal p){return reports.review(id,actor(p)).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
}
