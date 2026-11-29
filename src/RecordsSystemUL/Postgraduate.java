package RecordsSystemUL;

import java.util.ArrayList;

public class Postgraduate extends Programme{
    //get requirement from student previousDegree
    private String requiredDegree;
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
    @Override
    public boolean meetsRequirements(Students s)
    {
        if(s.getPreviousDegree().equals(requiredDegree))
        {
            return true;
        }else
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
