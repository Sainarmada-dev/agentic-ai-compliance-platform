package dev.sainarmada.compliance.ai;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;
class PolicyRetrieverTest {
    @Test void ranksByCosineSimilarity() {
        var retriever=new PolicyRetriever(List.of(new PolicyDocument("A","risk"),new PolicyDocument("B","privacy")),
            s->s.equals("privacy")?new float[]{0,1}:new float[]{1,0});
        assertThat(retriever.retrieve("risk",1)).extracting(PolicyDocument::id).containsExactly("A");
    }
    @Test void rejectsDimensionMismatch(){
        assertThatThrownBy(()->PolicyRetriever.cosine(new float[]{1},new float[]{1,2})).isInstanceOf(IllegalArgumentException.class);
    }
}
