package dev.sainarmada.compliance.api;
import dev.sainarmada.compliance.ai.ComplianceAiService;
import dev.sainarmada.compliance.service.CaseService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController
@Profile("ai")
@RequestMapping("/api/v1/ai")
public class AiController {
    private final CaseService cases;
    private final ComplianceAiService ai;
    public AiController(CaseService cases,ComplianceAiService ai){this.cases=cases;this.ai=ai;}
    @PostMapping("/cases/{id}/analysis")
    public ResponseEntity<ComplianceAiService.Analysis> analyze(@PathVariable UUID id){
        return cases.get(id).map(ai::analyze).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }
}
