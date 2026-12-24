package dev.sainarmada.compliance.events;
import dev.sainarmada.compliance.domain.OnboardingCase;
public interface CaseCreatedPublisher { void publish(OnboardingCase value); }
