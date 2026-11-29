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
    
}
