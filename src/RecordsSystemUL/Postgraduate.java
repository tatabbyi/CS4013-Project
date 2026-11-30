package RecordsSystemUL;

import java.util.ArrayList;

/**
 * A postgraduate programme. Entry is based on the level of degree the student
 * already has. UL's MSc pages ask for a level 8 degree.
 */
public class Postgraduate extends Programme{
    private String requiredDegree; //NFQ level needed, like 8
    public Postgraduate(String newName, int newLength, ArrayList<String> newModules	, int newIntake, double newCoOp, double newLevel, String newType, String newDepartment, String newRequiredDegree)
    {
        super(newName, newLength, newModules, newIntake, newCoOp, newLevel, newType, newDepartment);
        requiredDegree = newRequiredDegree;
    }
    @Override
    public void setRequirements(String newRequirements)
    {
        requiredDegree = newRequirements;
    }
    /**
     * True if the student's degree level is at least the required level.
     * The student's previous degree is stored as its level, like 8.
     */
    @Override
    public boolean meetsRequirements(Students s)
    {
    try
    {
        if(Integer.parseInt(s.getPreviousDegree()) >= Integer.parseInt(requiredDegree))
        {
            return true;
        }else
        {
            return false;
        }
        }catch (NumberFormatException e) //no degree level, like "None"
        {
            return false;
        }
    }
    @Override
    public String toString()
    {
        return super.toString() + "," + requiredDegree;
    }
}
