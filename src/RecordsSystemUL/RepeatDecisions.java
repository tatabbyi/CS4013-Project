package RecordsSystemUL;
import java.util.ArrayList;

public class RepeatDecisions {
    private ArrayList<ModuleResult> results;
    public RepeatDecisions(ArrayList<ModuleResult> newResults)
    {
        results = newResults;
    }
    public ArrayList<ModuleResult> getFailedModules(int year)
    {
        ArrayList<ModuleResult> failed = new ArrayList<>();
        for(ModuleResult result : results)
        {
            if(result.getYear() == year && result.getGrade().hasQPV() && !result.getGrade().awardsCredits())
            {
                failed.add(result);
            }
        }
        return failed;
    }
    public String getDecision(int year)
    {
        ArrayList<ModuleResult> g = getFailedModules(year);
        if(g.isEmpty())
        {
            return "No repeats needed for " + year;
        }
        String decision = "";
        for (ModuleResult result : g)
        {
            if(result.getModule().getRepeatOption())
            {
                decision = decision + "Repeat: " + result.getModule().getCode() + "\n";
            }else
            {
                decision = decision + result.getModule().getCode() + " cannot be repeated\n";
            }
        }
        return decision;
    }

}
