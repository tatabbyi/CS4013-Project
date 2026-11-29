package RecordsSystemUL;
import java.util.ArrayList;

/**
 * Works out QCA from a student's results, following the UL Handbook of Academic
 * Regulations 2026/27 (3.3.1): QCA = total QCS / (attempted hours - non-quality hours),
 * and QCS = QPV x credits. Grades with no QPV (P, N, EX, I and so on) are left out.
 * We use a factor of 1.0 for every semester and leave out residual QCA.
 */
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
   private static final double factor = 1.0; //same for every semester
   //private double rQCA; LEAVING OUT FOR NOW

   public QCACalculation(ArrayList<ModuleResult> newResult)
   {
        this.results = newResult;
   }
   /**
    * Cumulative QCA over every module. Returns 0.0 if nothing is graded yet.
    */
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
   /**
    * QCA for one semester (1 = autumn, 2 = spring).
    */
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
   /**
    * QCA for a whole year. Not in the handbook, added because the spec asks for it.
    * Adds up both semesters instead of averaging the two semester QCAs.
    */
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
   /**
    * Attempted hours for a semester, including modules with admin grades.
    */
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
   /**
    * Credits actually earned in a semester.
    */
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
   /**
    * Total QCS for a semester, for the transcript.
    */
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
