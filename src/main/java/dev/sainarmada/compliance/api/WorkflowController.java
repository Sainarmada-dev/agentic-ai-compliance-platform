package dev.sainarmada.compliance.api;
import dev.sainarmada.compliance.agent.WorkflowSupervisor;
import dev.sainarmada.compliance.service.CaseService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController
@Profile("ai")
@RequestMapping("/api/v1/ai/workflows")
public class WorkflowController {
    private final CaseService cases; private final WorkflowSupervisor supervisor;
    public WorkflowController(CaseService cases,WorkflowSupervisor supervisor){this.cases=cases;this.supervisor=supervisor;}
    @PostMapping("/{id}")
    public ResponseEntity<WorkflowSupervisor.Report> run(@PathVariable UUID id){
        return cases.get(id).map(supervisor::run).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }
}
