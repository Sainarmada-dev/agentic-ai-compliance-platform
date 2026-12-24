package dev.sainarmada.compliance.governance;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
class ReportEvaluationTest {
    @Test void rejectsUnknownCitation(){assertThat(new ReportEvaluation().evaluate("Review DEMO-99",List.of("DEMO-01")).status()).isEqualTo("REVIEW_REQUIRED");}
    @Test void acceptsKnownCitation(){assertThat(new ReportEvaluation().evaluate("Review DEMO-01",List.of("DEMO-01")).status()).isEqualTo("BASIC_CHECK_PASSED");}
    @Test void rejectsEmpty(){assertThat(new ReportEvaluation().evaluate("",List.of()).status()).isEqualTo("REVIEW_REQUIRED");}
}
