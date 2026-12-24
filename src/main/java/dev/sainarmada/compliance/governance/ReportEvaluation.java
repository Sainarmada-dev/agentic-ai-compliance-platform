package dev.sainarmada.compliance.governance;
import java.util.*;
import java.util.regex.Pattern;
public class ReportEvaluation {
    public record Result(String status,List<String> findings) {}
    public Result evaluate(String narrative,List<String> retrieved){
        var findings=new ArrayList<String>();
        if(narrative==null||narrative.isBlank()) findings.add("Missing narrative");
        else {
            var matcher=Pattern.compile("DEMO-\\d+").matcher(narrative);
            var cited=new HashSet<String>(); while(matcher.find()) cited.add(matcher.group());
            if(cited.isEmpty()) findings.add("No policy citations");
            if(!retrieved.containsAll(cited)) findings.add("Unretrieved policy citation");
        }
        return new Result(findings.isEmpty()?"BASIC_CHECK_PASSED":"REVIEW_REQUIRED",List.copyOf(findings));
    }
}
