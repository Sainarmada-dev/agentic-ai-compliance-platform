package dev.sainarmada.compliance.service;
import dev.sainarmada.compliance.domain.*;
import dev.sainarmada.compliance.storage.CaseStore;
import dev.sainarmada.compliance.events.CaseCreatedPublisher;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;
@Service
public class CaseService {
    private final CaseStore cases;
    private final RiskScoringService scorer;
    private final CaseCreatedPublisher publisher;
    public CaseService(RiskScoringService scorer, CaseStore cases, CaseCreatedPublisher publisher) {
        this.scorer = scorer; this.cases = cases; this.publisher = publisher;
    }
    public OnboardingCase create(OnboardingRequest request) {
        UUID id = UUID.randomUUID();
        var result = new OnboardingCase(id, Instant.now(), request, scorer.assess(id, request));
        cases.save(result);
        publisher.publish(result);
        return result;
    }
    public Optional<OnboardingCase> get(UUID id) { return cases.get(id); }
    public List<OnboardingCase> list() {
        return cases.list().stream().sorted(Comparator.comparing(OnboardingCase::createdAt)).toList();
    }
}
