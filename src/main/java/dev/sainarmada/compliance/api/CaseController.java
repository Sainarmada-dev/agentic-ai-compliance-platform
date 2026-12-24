package dev.sainarmada.compliance.api;
import dev.sainarmada.compliance.domain.*;
import dev.sainarmada.compliance.service.CaseService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/v1/cases")
public class CaseController {
    private final CaseService service;
    public CaseController(CaseService service) { this.service = service; }
    @PostMapping
    public ResponseEntity<OnboardingCase> create(@Valid @RequestBody OnboardingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }
    @GetMapping public List<OnboardingCase> list() { return service.list(); }
    @GetMapping("/{id}") public ResponseEntity<OnboardingCase> get(@PathVariable UUID id) {
        return service.get(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
