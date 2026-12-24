package dev.sainarmada.compliance.service;
import dev.sainarmada.compliance.domain.*;
import org.springframework.stereotype.Service;
import java.util.*;
/** Invented educational weights; not a regulatory screening engine. */
@Service
public class RiskScoringService {
    public RiskAssessment assess(UUID caseId, OnboardingRequest request) {
        int score = 0;
        List<String> reasons = new ArrayList<>();
        if (request.politicallyExposed()) { score += 45; reasons.add("PEP indicator (+45)"); }
        if (request.adverseMedia()) { score += 35; reasons.add("Adverse media indicator (+35)"); }
        if (request.highRiskIndustry()) { score += 25; reasons.add("Industry risk indicator (+25)"); }
        if (request.customerType() == CustomerType.CORPORATE) { score += 10; reasons.add("Corporate complexity (+10)"); }
        score = Math.min(score, 100);
        RiskLevel level = score >= 65 ? RiskLevel.HIGH : score >= 30 ? RiskLevel.MEDIUM : RiskLevel.LOW;
        if (reasons.isEmpty()) reasons.add("No configured indicators triggered");
        return new RiskAssessment(UUID.randomUUID(), caseId, score, level, List.copyOf(reasons),
            "PENDING_HUMAN_REVIEW", "synthetic-rules-v1");
    }
}
