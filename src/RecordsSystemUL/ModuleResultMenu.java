package RecordsSystemUL;

improt java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

import java.io.FileNotFoundException;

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
    }

    // A) view admin grades or record new ones
        puclic void adminGradeMenu() {
        System.out.println("V)iew R)ecord");
        String command = in.nextLine().toUpperCase();

        if (command.equals("V")) //view admin grades
        {
            boolean found = false;
            for (StudentResults sr : results.values()) {
                for (ModuleResult mr : sr.getAllResults()) {
                    if (mr.getGrade() instanceof AdminGrade) {
                        System.out.println(mr);
                        found = true;
                    }
                }
            }
            if (!found) {
                System.out.println("No admin grades recorded.");
            }
        }
        elsee if (command.equals("R")) //record admin grade
        {
            System.out.println("Student ID: ");
            String ID = in.nextLine();
            System.out.println("Module code: ");
            Module module = modules.findModule(in.nextLine());
            if (module == null) {
                System.out.println("No module with that code");
            }
           else{
            System.out.println("Admin grade code (EX, R, RE, X, Y, W, I): ");
            String code = in.nextLine();
            System.out.println("Year (e.g. 2025): ");
            int year = Integer.parseInt(in.nextLine());
            System.out.println("Semester (1 = Autumn, 2 = Spring): ");
            int semester = Integer.parseInt(in.nextLine());
            
            MdoduleResult result = getResults(ID).recordAdminGrade(module, code, year, semester);
            System.out.println("Recorded: " + result);
            }
            catch (IllegalArgumentException e) {
                System.out.println("Not recorded: " + e.getMessage());
            }
           }
       }

       //called when user exists and writes modules back to csv
       public void save() throws FileNotFoundException{
        module.saveMethod();
       }
       StudentResults sr = results.get(id);
       if (sr == null){
        sr = new StudentResults(id);
        results.put (id, sr);
       }
       return sr;
}

