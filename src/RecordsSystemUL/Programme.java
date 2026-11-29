package RecordsSystemUL;
import java.util.ArrayList;
/**
 * It's abstract because every programme is either an
 * Undergraduate or a Postgraduate, and they check entry requirements differently.
 */
public abstract class Programme {
    private String name;
    private int length; //years
    private ArrayList<String> modules; //codes not Module objects, programmes load before modules
    private int intake; //number of places
    private double coOp; //0 = none, 1 = 2nd year, 2 = 3rd year
    private double level; //NFQ level, 9 and up is postgrad
    private String type; //taught or research
    private String department;

    /**
     * Sets the details every programme has. Called with super() from the subclasses.
     */
    public Programme(String newName, int newLength, ArrayList<String> newModules, int newIntake, double newCoOp, double newLevel, String newType, String newDepartment)
    {
        name = newName;
        length = newLength;
        modules = newModules;
        intake = newIntake;
        coOp = newCoOp;
        level = newLevel;
        type = newType;
        department = newDepartment;
    }

    public String getName()
    {
        return name;
    }
    public int getLength()
    {
        return length;
    }
    public ArrayList<String> getModules()
    {
        return modules;
    }
    public int getIntake()
    {
        return intake;
    }
    public double getCoOp()
    {
        return coOp;
    }
    public double getLevel()
    {
        return level;
    }
    public String getType()
    {
        return type;
    }
    public String getDepartment()
    {
        return department;
    }

    public void setIntake(int newIntake)
    {
        intake = newIntake;
    }
    /**
     * Changes the entry requirement. Each subclass reads the text its own way.
     */
    public abstract void setRequirements(String newRequirements);

    /**
     * Checks if a student meets the entry requirement.
     * @param s the student applying
     * @return true if they meet it
     */
    public abstract boolean meetsRequirements(Students s);

    /**
     * Gives the programme as a line of programme.csv. Modules are joined with ;
     * so they stay in one column. The subclasses add the requirement on the end.
     */
    @Override
    public String toString()
    {
        return name + "," + length  + "," + String.join(";", modules) + "," + intake + "," + coOp + "," + level + "," + type + "," + department;
    } 

}


