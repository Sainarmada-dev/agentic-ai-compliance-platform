package dev.sainarmada.compliance.storage;
import dev.sainarmada.compliance.domain.*;
import dev.sainarmada.compliance.service.RiskScoringService;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;
class MemoryCaseStoreTest {
    @Test void storesAndRetrievesCase() {
        var store = new MemoryCaseStore();
        var id = UUID.randomUUID();
        var request = new OnboardingRequest("Demo", CustomerType.INDIVIDUAL, "IN", false,false,false);
        var value = new OnboardingCase(id, Instant.now(), request, new RiskScoringService().assess(id,request));
        store.save(value);
        assertThat(store.get(id)).contains(value);
        assertThat(store.list()).containsExactly(value);
    }
}
