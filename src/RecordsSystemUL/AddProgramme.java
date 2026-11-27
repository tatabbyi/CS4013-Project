package RecordsSystemUL;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
//currently this just gets programmes from csv
public class AddProgramme{
    private ArrayList<Programme> programme = new ArrayList<>(); //create arraylist to hold programmes
    private String filename = "src/Data/data.csv";
    //adding to array list , go through csv file to make programme
    public void readData(String filename) throws FileNotFoundException {
        Scanner input = new Scanner(new File(filename));
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            String[] parts =   line.split(",");
            Programme p = new Programme(parts[0], Integer.parseInt(parts[1]), parts[3], Integer.parseInt(parts[4]), double.parseDouble(parts[5]), double.parseDouble(parts[6]), parts[7], parts[8], parts[9]);
            programme.add(p);
        }
        input.close();
    }

    //finding a programme for explain student registering 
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
        PrintWriter output = new PrintWriter(new File("filename")); //open file to write to
        for(Programme n : programme) //each item
        {
            output.println(n);//written as one line
        }
        output.close(); //close so it saves
    }

}
