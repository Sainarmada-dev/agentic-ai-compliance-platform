package dev.sainarmada.compliance.agent;
import dev.sainarmada.compliance.ai.ComplianceAiService;
import dev.sainarmada.compliance.domain.*;
import dev.sainarmada.compliance.service.RiskScoringService;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;
class WorkflowSupervisorTest {
    private OnboardingCase sample(){
        var id=UUID.randomUUID();var request=new OnboardingRequest("Demo",CustomerType.INDIVIDUAL,"IN",true,false,false);
        return new OnboardingCase(id,Instant.now(),request,new RiskScoringService().assess(id,request));
    }
    @Test void preservesRiskAndHumanReview(){
        var report=new WorkflowSupervisor(c->new ComplianceAiService.Analysis("Review DEMO-01",List.of("DEMO-01"),"APPROVED")).run(sample());
        assertThat(report.riskScore()).isEqualTo(45);
        assertThat(report.decisionStatus()).isEqualTo("PENDING_HUMAN_REVIEW");
        assertThat(report.steps()).hasSize(5);
    }
    @Test void handlesModelFailure(){
        var report=new WorkflowSupervisor(c->{throw new IllegalStateException("offline");}).run(sample());
        assertThat(report.steps()).anyMatch(s->s.status().equals("FAILED"));
        assertThat(report.decisionStatus()).isEqualTo("PENDING_HUMAN_REVIEW");
    }
}
