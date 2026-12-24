package dev.sainarmada.compliance.events;
import org.springframework.context.annotation.*;
import org.springframework.kafka.core.KafkaTemplate;
import org.slf4j.LoggerFactory;
@Configuration
public class EventConfiguration {
    @Bean @Profile("!local")
    CaseCreatedPublisher noOpPublisher() { return value -> {}; }
    @Bean @Profile("local")
    CaseCreatedPublisher kafkaPublisher(KafkaTemplate<String,String> kafka) {
        var log = LoggerFactory.getLogger(EventConfiguration.class);
        return value -> kafka.send("compliance.case.created", value.id().toString(), value.id().toString())
            .whenComplete((result,error) -> { if(error != null) log.error("Case event publication failed for {}", value.id(), error); });
    }
}
