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
            { //later add functionality, like view edit delete back this is just for learning how to respond and call
               System.out.println("Programme name; ");
               String name = in.nextLine();

               Programme p = programme.findProgramme(name); //pass name into method
               if ( p == null)
               {
                    System.out.println("No programme with that name");
               } else
               {
                    System.out.println(p.getName()); //prints programme name only if found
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
