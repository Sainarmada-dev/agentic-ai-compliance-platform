package dev.sainarmada.compliance.agent;
import org.springframework.ai.tool.annotation.Tool;
public class PolicyTools {
    @Tool(description="Return the synthetic demonstration policy for mandatory human review. No customer data or real regulatory advice.")
    public String humanReviewPolicy(){return "DEMO-01: All synthetic cases require human review. Never automatically approve or reject.";}
    @Tool(description="Return the synthetic demonstration privacy policy.")
    public String privacyPolicy(){return "DEMO-05: Use synthetic records only. Do not transmit names or real personal data to models.";}
}
