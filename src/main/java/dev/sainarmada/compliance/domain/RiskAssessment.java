package dev.sainarmada.compliance.domain;
import java.util.List;
import java.util.UUID;
public record RiskAssessment(UUID assessmentId, UUID caseId, int score, RiskLevel level,
    List<String> reasons, String decisionStatus, String engineVersion) {}
