package RecordsSystemUL;
import java.util.Scanner;
public class RecordMenu
{
    private Scanner in;

    public RecordMenu()
    {
        in = new Scanner(System.in);
        AddProgramme programme = new AddProgramme(); //create addprogramme object in menu
    }

    public void run()
    {
        boolean more = true;

        while(more)
        {
            System.out.println("S)tudent P)rogramme M)odule R)egister RR)ecordresults Q)ca A)dminGrade T)ranscript PS)tatusprogression E)xit");
            String command = in.nextLine().toUpperCase();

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
                    System.out.println(p.getName());
               }
            } 
            else if (command.equals("E"))
            {
                SaveMethod save = new SaveMethod(src/Data/data);
                more = false;
            }
        }
    }
}
