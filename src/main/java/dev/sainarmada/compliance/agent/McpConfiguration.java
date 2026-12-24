package dev.sainarmada.compliance.agent;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.*;
@Configuration
@Profile("mcp & !local")
public class McpConfiguration {
    @Bean ToolCallbackProvider policyToolCallbacks(){
        return MethodToolCallbackProvider.builder().toolObjects(new PolicyTools()).build();
    }
}
