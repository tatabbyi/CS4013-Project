package RecordsSystemUL;

public class RecordMenu
{
    private Scanner in;

    public RecordMenu()
    {
        in = new Scanner(System.in);
    }

    public void run()
    {
        boolean more = true;

        while(more)
        {
            System.out.println("S)tudent P)rogramme M)odule R)egister RR)ecordresults Q)ca A)dminGrade T)ranscript PS)tatusprogression");
            String command = in.nextLine().toUpperCase();

            if(command.equals("P"))
            {
                System.out.println("Programme (name , length, modules, intake , co-op, level, type, department, requirements");
                String line = in.nextLine();
                Programme p = new Programme(line);
                Programme.add(p);
        }
    }
}
