package dev.sainarmada.compliance.storage;
import dev.sainarmada.compliance.domain.OnboardingCase;
import java.util.*;
public interface CaseStore {
    void save(OnboardingCase value);
    Optional<OnboardingCase> get(UUID id);
    List<OnboardingCase> list();
}
