package RecordsSystemUL;
import java.util.ArrayList;

public class QCACalculation {
    /*
    QCS: Quality Credit Score: Quality Point Value * credits  *  factor
    AH: Attempted Hours: Sum of all module credits attempted x factor
    QPV: Quality Point Value: Numeric value attached to each grade on a scale 0 to 4 (see table below)
    Factor: Weighting attached to a semester of study
    Credit Hours: Module credits successfully completed x semester factor
    NQH: Non-Quality Hours: Sum of all module weights with grade I(incomplete), P(pass p/f module), N(fail module that is p/f), H(couldnt find not using), EX(previous exception) * semester factor
    Credits: Nominal weight assigned to each module: ECTS credits (European Credit Transfer)
    Residual QCA: A calculation of your potential QCA following annual repeats. See Student Handbook for full details.
    **/
   private ArrayList<ModuleResult> results;
   private static final double factor = 1.0;
   //private double rQCA; LEAVING OUT FOR NOW

   public QCACalculation(ArrayList<ModuleResult> newResult)
   {
        this.results = newResult;
   }
   public double getOverallQCA()
   {
        double qCSTotal = 0;
        double hrsTotal = 0;

        for(ModuleResult r : results)
        {
            if(r.getGrade().hasQPV())
            {
                int credits = r.getModule().getCredits();
                qCSTotal = qCSTotal + r.getQPV() * credits * factor;
                hrsTotal = hrsTotal + credits * factor;
            }
        }
        if(hrsTotal == 0)
        {
            return 0.0;
        }
        return (qCSTotal/hrsTotal);

   }
   public double getSemesterQCA(int year, int semester)
   {
        double qCSTotal = 0;
        double hrsTotal = 0;

        for(ModuleResult r : results)
        {
            if(r.getYear() == year && r.getSemester() == semester && r.getGrade().hasQPV())
            {
                int credits = r.getModule().getCredits();
                qCSTotal = qCSTotal + r.getQPV() * credits * factor;
                hrsTotal = hrsTotal + credits * factor;
            }
        }
        if(hrsTotal == 0)
        {
            return 0.0;
        }
        return (qCSTotal/hrsTotal);
   }
      public double getYearQCA(int year)
   {
        double qCSTotal = 0;
        double hrsTotal = 0;

        for(ModuleResult r : results)
        {
            if(r.getYear() == year &&  r.getGrade().hasQPV())
            {
                int credits = r.getModule().getCredits();
                qCSTotal = qCSTotal + r.getQPV() * credits * factor;
                hrsTotal = hrsTotal + credits * factor;
            }
        }
        if(hrsTotal == 0)
        {
            return 0.0;
        }
        return (qCSTotal/hrsTotal);
   }
   public double getSemesterAH(int year, int semester)
   {
        double hrsTotal = 0;

        for(ModuleResult r : results)
        {
            if(r.getYear() == year && r.getSemester() == semester)
            {
                int credits = r.getModule().getCredits();
                hrsTotal = hrsTotal + credits * factor;
            }
        }
        return hrsTotal;
   }
   public double getSemesterCreditHrs(int year, int semester)
   {
        double hrsTotal = 0;

        for(ModuleResult r : results)
        {
            if(r.getYear() == year && r.getSemester() == semester)
            {
                hrsTotal = hrsTotal + r.getCreditsEarned() * factor;
            }
        }
        return hrsTotal;
   }
   public double getSemesterQCS(int year, int semester)
   {
        double qCSTotal = 0;

        for(ModuleResult r : results)
        {
            if(r.getYear() == year && r.getSemester() == semester && r.getGrade().hasQPV())
            {
                int credits = r.getModule().getCredits();
                qCSTotal = qCSTotal + r.getQPV() * credits * factor;
            }
        }
        return qCSTotal;
   }
   public double getFactor()
   {
    return factor;
   }

}
