package RecordsSystemUL;

public class Programme {
    private String name;
    private int length;
    private String modules; //compliacted needs to come from Modules getModules(), not sure how this will store
    private int intake;
    private double coOp; //thinking 1 = none 2 = 2nd yr 3 = 3rd tear
    private double level;
    private String type; //full time part time?
    private String department;
    private String  requirements; //just prerequisites,  module have to figure out how to make like multiple requirements

    public Programme(String newName, int newLength, String newModules, int newIntake, double newCoOp, double newLevel, String newType, String newDepartment, String newRequirements)
    {
        name = newName;
        length = newLength;
        modules = newModules;
        intake = newIntake;
        coOp = newCoOp;
        level = newLevel;
        type = newType;
        department = newDepartment;
        requirements = newRequirements; 
    }

    public String getName()
    {
        return name;
    }
    public int getLength()
    {
        return length;
    }
    public String getModules()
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
    public String getRequirements()
    {
        return  requirements;
    }

    public void setIntake(int newIntake)
    {
        intake = newIntake;
    }
    public void setRequirements(String newRequirements)
    {
        requirements = newRequirements;
    }
    @Override
    public String toString()
    {
        return name + "," + length  + "," + modules + "," + intake + "," + coOp + "," + level + "," + type + "," + department + "," +  requirements ;
    } 
    //edit function view ect methods
}
