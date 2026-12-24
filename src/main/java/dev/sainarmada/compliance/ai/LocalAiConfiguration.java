package dev.sainarmada.compliance.ai;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.context.annotation.*;
import java.util.List;
@Configuration
@Profile("ai")
public class LocalAiConfiguration {
    @Bean PolicyRetriever policyRetriever(EmbeddingModel model) {
        return new PolicyRetriever(List.of(
            new PolicyDocument("DEMO-01","All synthetic onboarding cases require human review. Never automatically approve or reject a case."),
            new PolicyDocument("DEMO-02","Politically exposed person indicators require enhanced review and documented evidence."),
            new PolicyDocument("DEMO-03","Adverse media indicators require source verification and analyst review."),
            new PolicyDocument("DEMO-04","High risk industry indicators require documented due diligence."),
            new PolicyDocument("DEMO-05","Use only synthetic records. Do not transmit names or real personal data to models.")
        ), model::embed);
    }
}
