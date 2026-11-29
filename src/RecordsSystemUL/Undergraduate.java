package RecordsSystemUL;

import java.util.ArrayList;

/**
 * An undergraduate programme. Entry is based on CAO points.
 */
public class Undergraduate extends Programme{
    private int minPoints; //CAO points needed
    public Undergraduate(String newName, int newLength, ArrayList<String> newModules, int newIntake, double newCoOp, double newLevel, String newType, String newDepartment, int newMinPoints)
    {
        super(newName, newLength, newModules, newIntake, newCoOp, newLevel, newType, newDepartment);
        minPoints = newMinPoints;
    }
    /**
     * Turns the typed points into a number. Throws NumberFormatException if it isn't one.
     */
    @Override
    public void setRequirements(String newRequirements)
    {
        minPoints = Integer.parseInt(newRequirements);
    }
    /**
     * True if the student's points are at least the minimum.
     */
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
