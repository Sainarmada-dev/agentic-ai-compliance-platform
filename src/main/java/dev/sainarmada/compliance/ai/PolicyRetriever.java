package dev.sainarmada.compliance.ai;
import java.util.*;
import java.util.function.Function;
public class PolicyRetriever {
    private final List<PolicyDocument> documents;
    private final Function<String,float[]> embed;
    private volatile List<float[]> vectors;
    public PolicyRetriever(List<PolicyDocument> documents, Function<String,float[]> embed) {
        this.documents=List.copyOf(documents); this.embed=embed;
    }
    private synchronized List<float[]> index() {
        if(vectors==null) vectors=documents.stream().map(d -> embed.apply(d.text())).toList();
        return vectors;
    }
    public List<PolicyDocument> retrieve(String query,int limit) {
        if(limit<1) throw new IllegalArgumentException("limit must be positive");
        var indexed=index(); var q=embed.apply(query);
        return java.util.stream.IntStream.range(0,documents.size()).boxed()
            .sorted(Comparator.<Integer>comparingDouble(i -> cosine(q,indexed.get(i))).reversed())
            .limit(limit).map(documents::get).toList();
    }
    static double cosine(float[] a,float[] b) {
        if(a.length!=b.length || a.length==0) throw new IllegalArgumentException("Invalid embedding dimensions");
        double dot=0,aa=0,bb=0;
        for(int i=0;i<a.length;i++){dot+=(double)a[i]*b[i];aa+=(double)a[i]*a[i];bb+=(double)b[i]*b[i];}
        return aa==0||bb==0?0:dot/Math.sqrt(aa*bb);
    }
}
