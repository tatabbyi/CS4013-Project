package RecordsSystemUL;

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
   private double qCS;
   private double aH;
   private double qPV;
   private double factor;
   private double creditHrs;
   private double nQH;
   private double credits;
   //private double rQCA; LEAVING OUT FOR NOW

   public double getQCS()
   {
    return qCS = qPV * credits * factor;
   }
   public double getAH()
   {
    for(int i = 0; i < moduleCount; i++)
    {
        credits =  credits + moduleCredits;
    }
    return aH = credits * factor;
    }
   public double getQPV(String newGrade)
   { 
    grade = newGrade;
    if(grade.equals("A1")){
        qPV = 4.00;
    }
    else if(grade.equals("A2"))
    {
        qPV = 3.60;
    }
    else if(grade.equals("B1"))
    {
        qPV = 3.20;
    }
    else if(grade.equals("B2"))
    {
        qPV = 3.00;
    }
    else if(grade.equals("B3"))
    {
        qPV = 2.80;
    }
    else if(grade.equals("C1"))
    {
        qPV = 2.60;
    }
    else if(grade.equals("C2"))
    {
        qPV = 2.40;
    }
    else if(grade.equals("C3"))
    {
        qPV = 2.00;
    }
    else if(grade.equals("D1"))
    {
        qPV = 1.60;
    }
    else if(grade.equals("D2"))
    {
        qPV = 1.20;
    }
    else
    {
        qPV = 0.00;
    }
    return qPV;
    }
    public double getFactor()
    {
        //depends on programe and semester
        return factor;
    }
    public double getCreditHrs()
    {
        creditHrs = credits * factor;
        return creditHrs;
    }
    public double getNQH()
    {
        //for each module taken + factor to overallFactor * factor
        return nQH;
    }
    public double getCredits()
    {
        return credits;//normal module credit 
    }
}
