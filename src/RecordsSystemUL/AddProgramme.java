package RecordsSystemUL;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
/**
 * Keeps the list of programmes and reads/saves programme.csv.
 * Columns: name, length, modules (split by ;), intake, co-op, level, type, department, requirement.
 */
public class AddProgramme{
    private ArrayList<Programme> programme = new ArrayList<>(); //every programme from the file
    private String filename = "src/Data/programme.csv";
    /**
     * Reads programme.csv. Level 9 and up makes a Postgraduate, anything else an Undergraduate.
     */
    public void readData() throws FileNotFoundException {
        Scanner input = new Scanner(new File(filename));
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            String[] parts =   line.split(",");
            Programme p ;
            ArrayList<String> moduleCodes = new ArrayList<>(Arrays.asList(parts[2].split(";")));
            if(Double.parseDouble(parts[5]) >= 9)
            {
                p = new Postgraduate(parts[0], Integer.parseInt(parts[1]), moduleCodes, Integer.parseInt(parts[3]), Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), parts[6], parts[7], parts[8]);
            }else
            {
                p = new Undergraduate(parts[0], Integer.parseInt(parts[1]), moduleCodes, Integer.parseInt(parts[3]), Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), parts[6], parts[7], Integer.parseInt(parts[8]));
            }
            programme.add(p);
        }
        input.close();
    }

    /**
     * Finds a programme by name, or null if there isn't one. Written by Megan.
     */
    public Programme findProgramme(String programmeNames) {
        for(Programme p: programme)
        {
            if(p.getName().equals(programmeNames))
            {
                return p;
            }
        }
        return null;
    }

    /**
     * Writes every programme back to programme.csv. Called on exit.
     */
    public void saveMethod() throws FileNotFoundException
    {
        PrintWriter output = new PrintWriter(new File(filename)); //open file to write to
        for(Programme n : programme) //each programme
        {
            output.println(n);//written as one line
        }
        output.close(); //close so it saves
    }
    public void viewAll()
    {
        for(Programme n : programme)
        {
            System.out.println(n);
        }
    }
    /**
     * Adds a programme to the list. It gets saved to the file on exit.
     */
    public void addProgramme(Programme p)
    {
        programme.add(p);
    }
}
