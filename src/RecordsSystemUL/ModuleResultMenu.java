package RecordsSystemUL;

improt java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class ModuleResultMenu {
    //menu options for module, record results and admin grade. 
    
    private Scanner in;
    private AddModule modules = new AddModule();
    private HashMap<String, StudentResults> results = new HashMap<>();

    //same scanner as recordmenu 
    public ModuleResultMenu(Scanner in) throws FileNotFoundException
    {
        this.in = in;
        modules.readData();
        results = ResultsLoader.load("src/Data/results.csv", modules);
    }
    //M input 
    //M = view, add or edit modules
    public void moduleMenu() {
        system.out.println("V)iew A)dd E)dit");
        String command = in.nextLine().toUpperCase();

        if (command.equals("V")) //see all modules
        {
            for (Module m : modules.getAllModules())
            {
                System.out.println(m + "  prerequisites: " + m.getPrerequisites());
            }
        }
        else if (command.equals("A")) //add a new module
        {
            try
            {
                System.out.println("Module code: ");
                String code = in.nextLine().toUpperCase();
                System.out.println("Module name: ");
                String name = in.nextLine();
                System.out.println("Credits: ");
                int credits = Integer.parseInt(in.nextLine());
                System.out.println("Length (semesters): ");
                int length = Integer.parseInt(in.nextLine());
                System.out.println("Department: ");
                String department = in.nextLine();
                System.out.println("Can it be repeated? (true/false): ");
                boolean repeat = Boolean.parseBoolean(in.nextLine());

                Module m = new Module(code, name, credits, length, department, repeat);

                System.out.println("Prerequisites split with ; (leave blank if none): ");
                String prereqs = in.nextLine();
                if (!prereqs.isBlank())
                {
                    for (String p : prereqs.split(";"))
                    {
                        m.addPrerequisite(p.trim().toUpperCase());
                    }
                }
                modules.addModule(m);
                System.out.println("Added: " + m);
            }
            catch (Exception e)
            {
                System.out.println("Error adding module: " + e.getMessage());
            }
    }
