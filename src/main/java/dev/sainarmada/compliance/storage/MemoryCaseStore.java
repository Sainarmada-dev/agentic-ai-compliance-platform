package dev.sainarmada.compliance.storage;
import dev.sainarmada.compliance.domain.OnboardingCase;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Repository
@Profile("!local")
public class MemoryCaseStore implements CaseStore {
    private final Map<UUID,OnboardingCase> cases = new ConcurrentHashMap<>();
    public void save(OnboardingCase value) { cases.put(value.id(), value); }
    public Optional<OnboardingCase> get(UUID id) { return Optional.ofNullable(cases.get(id)); }
    public List<OnboardingCase> list() { return List.copyOf(cases.values()); }
}
