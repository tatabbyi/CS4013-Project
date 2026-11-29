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

            //PROGRAMME MENU
            if(command.equals("P"))
            { //later add functionality, like view edit delete back this is just for learning how to respond and call
               System.out.println("Programme name; ");
               String name = in.nextLine();// this everytime you want user input

               Programme p = programme.findProgramme(name); //pass name into method
               if ( p == null)
               {
                    System.out.println("No programme with that name");
               } else
               {
                    System.out.println(p); //prints programme only if name found
                    System.out.println("E)dit V)iew");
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
                    } if(command.equals("V"))
                    {
                        programme.viewAll();
                    }
               }
            } 
            else if (command.equals("E")) // when more is false run() ends , program closes            
            {
                programme.saveMethod(); // trying to call a method on an object , variable that holds addProgramme object then method, then argument
                more = false;
            }
        }
    }
}
