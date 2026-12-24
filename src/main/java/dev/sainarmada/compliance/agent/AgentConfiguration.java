package dev.sainarmada.compliance.agent;
import dev.sainarmada.compliance.ai.ComplianceAiService;
import org.springframework.context.annotation.*;
@Configuration
@Profile("ai")
public class AgentConfiguration {
    @Bean WorkflowSupervisor workflowSupervisor(ComplianceAiService ai){return new WorkflowSupervisor(ai::analyze);}
}
