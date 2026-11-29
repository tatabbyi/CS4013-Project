package RecordsSystemUL;
import java.util.ArrayList;
public abstract class Programme {
    private String name;
    private int length;
    private ArrayList<String> modules; 
    private int intake;
    private double coOp; //thinking 1 = none 2 = 2nd yr 3 = 3rd tear
    private double level;
    private String type; //taught research
    private String department;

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
    public abstract void setRequirements(String newRequirements);

    public abstract boolean meetsRequirements(Students s);

    @Override
    public String toString()
    {
        return name + "," + length  + "," + String.join(";", modules) + "," + intake + "," + coOp + "," + level + "," + type + "," + department;
    } 

}


