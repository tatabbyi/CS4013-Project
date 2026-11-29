package RecordsSystemUL;
import java.util.ArrayList;

/**
 * Additional feature: works out which failed modules a student has to repeat in a year.
 * A fail is F or NG. D1 isn't counted because it still gets credits. Modules that
 * can't be repeated (UL handbook 4.2.1) are listed as "cannot be repeated".
 */
public class RepeatDecisions {
    private ArrayList<ModuleResult> results;
    public RepeatDecisions(ArrayList<ModuleResult> newResults)
    {
        results = newResults;
    }
    /**
     * The F and NG results for one year.
     */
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
    /**
     * One line per failed module, or "No repeats needed".
     */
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
