package RecordsSystemUL;
import java.io.FileNotFoundException;
import java.util.Scanner;
import.java.util.HashMap;

public class RecordMenu
{
    private Scanner in;
    private AddProgramme programme;
    private AddModule modules;
    private HashMap<String, StudentResults> results;

    public RecordMenu() throws FileNotFoundException //main creates menu , filenotfound for readData
    {
        in = new Scanner(System.in); //read keyboard
        programme = new AddProgramme(); //create addprogramme object in menu
        programme.readData();
        modules = new AddModule();
        modules.readData();
        reasults = ResultsLoader.load ("src/Data/results.csv",modules);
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
            else if (command.equals ("M")){
                moduleMenu();

            }else if(command.equals ("RR")){
                recordResultsMenu();

            }else if (command.equals ("A")){
                adminGradeMenu();
            }
            else if(command.equals("T"))
            {
                transcriptMenu();
            }else if(command.equals("Q"))
            {
                qcaMenu();
            }else if(command.equals("E"))
            {
                programme.saveMethod();
                modules.saveMethod();
                more = false;
            }
        }
    }

    private void programmeMenu()
    {
        System.out.println("V)iew all S)earch A)dd");
        String command = in.nextLine().toUpperCase();
        if(command.equals("V"))
        {
            programme.viewAll();
        }
        else if(command.equals("S"))
        {
            System.out.println("Programme name; ");
            String name = in.nextLine();// this everytime you want user input(change name & type)
           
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
        }else if(command.equals("A"))
        {
            System.out.println("Name");
            String name = in.nextLine();
            System.out.println("Length");
            int length = Integer.parseInt(in.nextLine());
            System.out.println("Modules");
            String modules = in.nextLine();
            System.out.println("Intake");
            int intake = Integer.parseInt(in.nextLine());
            System.out.println("Co-Op 0, 1 or 2 (none ,2nd yr or 3rd yr)");
            double coOp = Double.parseDouble(in.nextLine());
            System.out.println("Level");
            double level = Double.parseDouble(in.nextLine());
            System.out.println("Type");
            String type = in.nextLine();
            System.out.println("Department");
            String department = in.nextLine();
            Programme p;
            if(level >= 9)
            {
                System.out.println("Required Degree");
                String requiredDegree = in.nextLine();
                p = new Postgraduate(name, length, modules, intake, coOp, level, type, department, requiredDegree);
            }else
            {
                System.out.println("Required Points");
                int minPoints = Integer.parseInt(in.nextLine());
                p = new Undergraduate(name, length, modules, intake, coOp, level, type, department, minPoints);
            }
            programme.addProgramme(p);
        }
    }
    private void transcriptMenu()
    {
        System.out.println("Student ID: ");
        String id = in.nextLine();
        Students s = students.findStudent(id);

        if(s == null)
        {
            System.out.println("No student with that ID");
        }else
        {
            GenerateTranscript t = new GenerateTranscript(s, s.getResults());
            t.print();
        }
    }
    private void qcaMenu()
    {
        System.out.println("Student ID: ");
        String id = in.nextLine();
        Students s = students.findStudent(id);

        if(s == null)
        {
            System.out.println("No student with that ID");
        }else
        {
            QCACalculation qca = new QCACalculation(s.getResults());
            System.out.println("Overall QCA: " + qca.getOverallQCA());
        }
    }       
}
