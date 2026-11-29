package RecordsSystemUL;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
//currently this just gets programmes from csv and saves back
public class AddProgramme{
    private ArrayList<Programme> programme = new ArrayList<>(); //create arraylist to hold programmes
    private String filename = "src/Data/programme.csv";
    //adding to array list , go through csv file to make programme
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

    //megan 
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

    public void saveMethod() throws FileNotFoundException
    {
        PrintWriter output = new PrintWriter(new File(filename)); //open file to write to
        for(Programme n : programme) //each item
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
    public void addProgramme(Programme p)
    {
        programme.add(p);
    }
}
