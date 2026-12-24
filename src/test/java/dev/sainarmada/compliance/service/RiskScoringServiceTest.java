package dev.sainarmada.compliance.service;
import dev.sainarmada.compliance.domain.*;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;
class RiskScoringServiceTest {
    private final RiskScoringService service = new RiskScoringService();
    @Test void lowRisk() {
        var result = service.assess(UUID.randomUUID(), new OnboardingRequest("Sample", CustomerType.INDIVIDUAL, "IN", false, false, false));
        assertThat(result.score()).isZero();
        assertThat(result.level()).isEqualTo(RiskLevel.LOW);
        assertThat(result.decisionStatus()).isEqualTo("PENDING_HUMAN_REVIEW");
    }
    @Test void highRisk() {
        var result = service.assess(UUID.randomUUID(), new OnboardingRequest("Example", CustomerType.CORPORATE, "US", true, true, true));
        assertThat(result.score()).isEqualTo(100);
        assertThat(result.level()).isEqualTo(RiskLevel.HIGH);
        assertThat(result.reasons()).hasSize(4);
    }
    @Test void mediumRisk() {
        var result = service.assess(UUID.randomUUID(), new OnboardingRequest("Demo", CustomerType.INDIVIDUAL, "GB", false, true, false));
        assertThat(result.score()).isEqualTo(35);
        assertThat(result.level()).isEqualTo(RiskLevel.MEDIUM);
    }
}
