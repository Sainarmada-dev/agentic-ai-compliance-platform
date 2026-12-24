package dev.sainarmada.compliance.domain;
import java.time.Instant;
import java.util.UUID;
public record OnboardingCase(UUID id, Instant createdAt, OnboardingRequest customer, RiskAssessment assessment) {}
