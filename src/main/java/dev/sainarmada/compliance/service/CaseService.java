package dev.sainarmada.compliance.service;
import dev.sainarmada.compliance.domain.*;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class CaseService {
    private final Map<UUID, OnboardingCase> cases = new ConcurrentHashMap<>();
    private final RiskScoringService scorer;
    public CaseService(RiskScoringService scorer) { this.scorer = scorer; }
    public OnboardingCase create(OnboardingRequest request) {
        UUID id = UUID.randomUUID();
        var result = new OnboardingCase(id, Instant.now(), request, scorer.assess(id, request));
        cases.put(id, result);
        return result;
    }
    public Optional<OnboardingCase> get(UUID id) { return Optional.ofNullable(cases.get(id)); }
    public List<OnboardingCase> list() {
        return cases.values().stream().sorted(Comparator.comparing(OnboardingCase::createdAt)).toList();
    }
}
