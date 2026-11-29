package RecordsSystemUL;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class RecordMenu
{
    private Scanner in;
    private AddProgramme programme;

    public RecordMenu() throws FileNotFoundException //main creates menu , filenotfound for readData
    {
        in = new Scanner(System.in); //read keyboard
        programme = new AddProgramme(); //create addprogramme object in menu
        programme.readData();
    }

    public void run() throws FileNotFoundException // menu then calls run, fileNOutfound.. for saveMethod currently , passes up the warning to main since main throws IOException
    {
        boolean more = true; 

        while(more)
        {
            System.out.println("S)tudent P)rogramme M)odule R)egister RR)ecordresults Q)ca A)dminGrade T)ranscript PS)tatusprogression E)xit");
            String command = in.nextLine().toUpperCase(); //read user input and turns into capitals

            if(command.equals("P"))
            {
                programmeMenu();
            }
            else if(command.equals("E"))
            {
                programme.saveMethod();
                more = false;
            }
        }
    }

    private void programmeMenu()
    {
        System.out.println("V)iew all S)earch");
        String command = in.nextLine().toUpperCase();

        if(command.equals("V"))
        {
            programme.viewAll();
        }
        else if(command.equals("S"))
        {
            System.out.println("Programme name; ");
            String name = in.nextLine();// this everytime you want user input
                
            Programme p = programme.findProgramme(name); //pass name into method
            if ( p == null)
            {
                System.out.println("No programme with that name");
            } else
            {
                System.out.println(p); //prints programme only if name found
                System.out.println("E)dit");
                command = in.nextLine().toUpperCase();
                    if(command.equals("E"))
                    {
                        System.out.println("I)ntake, R)equirements");
                        command = in.nextLine().toUpperCase();
                    if(command.equals("I"))
                    {
                        System.out.println("Enter: ");
                        int newIntake = Integer.parseInt(in.nextLine());
                        p.setIntake(newIntake);
                    } else if(command.equals("R"))
                    {
                        System.out.println("Enter: ");
                        String newRequirement = in.nextLine();
                        p.setRequirements(newRequirement);
                    }
                }
            }
        }
    }
}
