package dev.sainarmada.compliance.storage;
import dev.sainarmada.compliance.domain.OnboardingCase;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.*;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
@Profile("local")
public class MongoCaseStore implements CaseStore {
    private final MongoTemplate mongo;
    public MongoCaseStore(MongoTemplate mongo) { this.mongo = mongo; }
    public void save(OnboardingCase value) { mongo.save(value, "onboarding_cases"); }
    public Optional<OnboardingCase> get(UUID id) {
        return Optional.ofNullable(mongo.findOne(Query.query(Criteria.where("_id").is(id)), OnboardingCase.class, "onboarding_cases"));
    }
    public List<OnboardingCase> list() { return mongo.findAll(OnboardingCase.class, "onboarding_cases"); }
}
