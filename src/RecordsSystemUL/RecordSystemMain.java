package RecordsSystemUL;
import java.io.IOException;
/**
 * Starts the records system.
 */
public class RecordSystemMain
{
    public static void main(String[] args)
        throws IOException
    {
        RecordMenu menu = new RecordMenu(); //main creates menu
        menu.run(); //starts the menu running
    }
}
