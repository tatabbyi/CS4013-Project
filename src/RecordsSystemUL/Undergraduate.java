package RecordsSystemUL;

import java.util.ArrayList;

public class Undergraduate extends Programme{
    private int minPoints;
    public Undergraduate(String newName, int newLength, ArrayList<String> newModules, int newIntake, double newCoOp, double newLevel, String newType, String newDepartment, int newMinPoints)
    {
        super(newName, newLength, newModules, newIntake, newCoOp, newLevel, newType, newDepartment);
        minPoints = newMinPoints;
    }
    @Override
    public void setRequirements(String newRequirements)
    {
        minPoints = Integer.parseInt(newRequirements);
    }
    @Override
    public boolean meetsRequirements(Students s)
    {
        if(s.getPoints() >= minPoints)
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
        return super.toString() + "," + minPoints;
    }
    

}
