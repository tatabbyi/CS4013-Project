package RecordsSystemUL;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
/**
 * This holds every module in the system and loads them from modules.csv.
 * It can find a module by its code, list all modules, add new modules
 * (skipping any code that already exists) and save them back to the csv.
 * AddModule
 */
public class AddModule {
    private ArrayList<Module> modules = new ArrayList<>(); //create arraylist to hold modules
    private String filename = "src/Data/modules.csv";
    //code,name,credits,length,department,repeatOption,prerequisites
    //prerequisites are split with ;  e.g. CS4013:CS4141

    //adding to array list , go through csv file to make each module
    public void readData(String filename) throws FileNotFoundException {
        Scanner input = new Scanner(new File(filename));
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            if (line.trim().isEmpty()) //skip blank lines
            {
                continue;
            }
            String[] parts = line.split(",");
            Module m = new Module(parts[0], parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]),
                    parts[4], Boolean.parseBoolean(parts[5]));
            if (parts.length > 6) //prereqs
            {
                String[] prereqs = parts[6].split(";");
                for (String p : prereqs)
                {
                    m.addPrerequisite(p.trim());
                }
            }
            addModule(m);
        }
        input.close();
    }
    //finding a module by its code e.g. "CS4013" (null if not found)
    public Module findModule(String code) {
        for (Module m : modules)
        {
            if (m.getCode().equalsIgnoreCase(code))
            {
                return m;
            }
        }
        return null;
    }
    public ArrayList <Module> getAllModules(){ // adding for menu //every module, listing them
        return modules;
    }
    //write every module back to the csv, one line each
    public void saveMethod(String filename) throws FileNotFoundException
    {
        PrintWriter output = new PrintWriter(new File(filename)); //open file to write to
        for (Module m : modules) //each item
        {
            output.println(m.toCsv()); //written as one line, in the same format readData reads
        }
        output.close(); //close so it saves
    }
    public void saveMethod() throws FileNotFoundException{ //added menu E (exit) 
        saveMethod(filename);
    }
    //same as above but uses the default file
    public void readData() throws FileNotFoundException {
        readData(filename);
    }
    //add one module, but not if that code is already there
    public void addModule(Module m) {
        for (Module existing : modules) {
            if (existing.getCode().equals(m.getCode())) {
                return; // Module with this code already exists
            }
        }
        modules.add(m);
    }
}
