package RecordsSystemUL;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class RecordMenu
{
    private Scanner in;
    private AddProgramme programme;
    private AddModule modules;
    private HashMap<String, StudentResults> results;
    private AddStudents students;

    public RecordMenu() throws FileNotFoundException //main creates menu , filenotfound for readData
    {
        in = new Scanner(System.in); //read keyboard
        programme = new AddProgramme(); //create addprogramme object in menu
        programme.readData();
        modules = new AddModule();
        modules.readData();
        results = ResultsLoader.load("src/Data/result.csv", modules);
        students = new AddStudents();
        students.readData("src/Data/studentfiles.csv");
    }

    /**
     * Main menu. Asks if you're a student, faculty or department first. Students only
     * see their own transcript, QCA and repeat decisions. Saves everything on exit.
     */
    public void run() throws FileNotFoundException
    {
        System.out.println("Are you S)tudent F)aculty D)epartment");
        String role = in.nextLine().toUpperCase();

        String studentID = ""; //here so loop can use it
        if(role.equals("S"))
        {
            System.out.println("Student ID: ");
            studentID = in.nextLine();
        }
        boolean more = true; 

        while(more)
        {
            if(role.equals("S"))
            {
                System.out.println("T)ranscript Q)ca E)xit RD)epeatDecisions");
            }else if(role.equals("D"))
            {
                System.out.println("S)tudent P)rogramme M)odule R)egister RD)epeatDecisions B)oard RR)ecordresults Q)ca A)dminGrade T)ranscript PS)tatusprogression E)xit");
            }else
            {
                System.out.println("S)tudent P)rogramme M)odule R)egister RD)epeatDecisions RR)ecordresults Q)ca A)dminGrade T)ranscript PS)tatusprogression E)xit");
            }
            String command = in.nextLine().toUpperCase(); //read user input and turns into capitals
            if(command.equals("B") && role.equals("D"))
            {
                examBoardMenu();
            }else if(command.equals("RD"))
            {
                if(role.equals("S"))
                {
                    showRepeatDecisions(studentID);
                }else
                {
                    repeatMenu();
                }
            }
            else if(command.equals("P") && !role.equals("S"))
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
                if(role.equals("S"))
                {
                    showTranscript(studentID);
                }else
                {
                    transcriptMenu();
                }
                }else if(command.equals("Q"))
                {
                    if(role.equals("S"))
                    {
                        showQCA(studentID);
                    }else
                    {
                        qcaMenu();
                    }
                        }else if(command.equals("S") && !role.equals("S"))
            {
                try
                {
                    students.addStudents(in, programme, modules);
                }
                catch (IOException e)
                {
                    System.out.println("Could not save the student: " + e.getMessage());
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Points must be a number - student not added");
                }
            }else if(command.equals("R") && !role.equals("S"))
            {
                System.out.println("Student ID: ");
                Students s = students.findStudent(in.nextLine());
                System.out.println("Programme name: ");
                Programme p = programme.findProgramme(in.nextLine());
                if(s == null || p == null)
                {
                    System.out.println("Student or programme not found");
                }else
                {
                    RegisterStudentProgrammes register = new RegisterStudentProgrammes();
                    System.out.println(register.registerStudent(s, p, students.getAllStudents()));
                }
            }else if(command.equals("PS") && !role.equals("S"))
            {
                System.out.println("Student ID: ");
                String id = in.nextLine();
                System.out.println("Year: ");
                try
                {
                    int year = Integer.parseInt(in.nextLine());
                    IdentifyProgressStats progress = new IdentifyProgressStats();
                    System.out.println(progress.identifyStatus(getResults(id).getAllResults(), year));
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Please enter a year like 2025");
                }
            }else if(command.equals("E"))
            {
                programme.saveMethod();
                modules.saveMethod();
                ResultsLoader.save("src/Data/result.csv", results);
                more = false;
            }else
            {
                System.out.println("Not an option");
            }
        }
    }

    /**
     * View all programmes, search for one and edit it, or add a new one.
     */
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
            String name = in.nextLine();
           
            Programme p = programme.findProgramme(name); //null if there's no match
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
                                                try
                        {
                            int newIntake = Integer.parseInt(in.nextLine());
                            p.setIntake(newIntake);
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Please enter a whole number");
                        }
                    } else if(command.equals("R"))
                    {
                        System.out.println("Enter: ");
                        String newRequirement = in.nextLine();
                                                try
                        {
                            p.setRequirements(newRequirement);
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Undergraduate requirements must be a number of points");
                        }
                    }
                }
            }
            }else if(command.equals("A"))
            {
            try
            {
            System.out.println("Name");
            String name = in.nextLine();
            System.out.println("Length");
            int length = Integer.parseInt(in.nextLine());
            System.out.println("Module codes (separated by ;)");
            String moduleText = in.nextLine();
            ArrayList<String> moduleCodes = new ArrayList<>(Arrays.asList(moduleText.split(";")));
            System.out.println("Intake");
            int intake = Integer.parseInt(in.nextLine());
            System.out.println("Co-Op 0, 1 or 2 (none ,2nd yr or 3rd yr)");
            double coOp = Double.parseDouble(in.nextLine());
            System.out.println("Level");
            double level = Double.parseDouble(in.nextLine());
            System.out.println("Type (taught or research)");
            String type = in.nextLine();
            System.out.println("Department");
            String department = in.nextLine();
            Programme p;
            if(level >= 9)
            {
                System.out.println("Required Degree");
                String requiredDegree = in.nextLine();
                p = new Postgraduate(name, length, moduleCodes, intake, coOp, level, type, department, requiredDegree);
            }else
            {
                System.out.println("Required Points");
                int minPoints = Integer.parseInt(in.nextLine());
                p = new Undergraduate(name, length, moduleCodes, intake, coOp, level, type, department, minPoints);
            }
            programme.addProgramme(p);
            }
            catch (NumberFormatException e)
            {
                System.out.println("That needed a number - programme not added");
            }
        }
    }
    /**
     * Prints one student's transcript.
     */
    private void showTranscript(String id)
    {
        Students s = students.findStudent(id);

        if(s == null)
        {
            System.out.println("No student with that ID");
        }else
        {
            GenerateTranscript t = new GenerateTranscript(s, getResults(id).getAllResults());
            t.print();
        }
    }
    /**
     * Staff version, asks for any student ID.
     */
    private void transcriptMenu()
    {
        System.out.println("Student ID: ");
        String id = in.nextLine();
        showTranscript(id);
    }
    /**
     * Shows a student's overall QCA, then the year and semester QCAs for a year.
     */
    private void showQCA(String id)
    {
        Students s = students.findStudent(id);

        if(s == null)
        {
            System.out.println("No student with that ID");
        }else
        {
            QCACalculation qca = new QCACalculation(getResults(id).getAllResults());
            System.out.printf("Overall QCA: %.2f%n", qca.getOverallQCA());
            System.out.println("Year: ");
            int year;
            try
            {
                year = Integer.parseInt(in.nextLine());
            }
            catch (NumberFormatException e)
            {
                System.out.println("Please enter a year like 2025");
                return;
            }
            System.out.printf("Year %d QCA: %.2f%n", year, qca.getYearQCA(year));
            System.out.printf("Sem 1 %d QCA: %.2f%n", year, qca.getSemesterQCA(year, 1));
            System.out.printf("Sem 2 %d QCA: %.2f%n", year, qca.getSemesterQCA(year, 2));
        }

    }  
    //module, record results, Admin Grade
    //M = view, add or edit modules
    private void moduleMenu() {
        System.out.println("V)iew A)dd E)dit");
        String command = in.nextLine().toUpperCase();

        if (command.equals("V")) //see all modules
        {
            for (Module m : modules.getAllModules())
            {
                System.out.println(m + "  prerequisites: " + m.getPrerequisites());
            }
        }
        else if (command.equals("A")) //add a new module
        {
            try
            {
                System.out.println("Module code: ");
                String code = in.nextLine().toUpperCase();
                System.out.println("Module name: ");
                String name = in.nextLine();
                System.out.println("Credits: ");
                int credits = Integer.parseInt(in.nextLine());
                System.out.println("Length (semesters): ");
                int length = Integer.parseInt(in.nextLine());
                System.out.println("Department: ");
                String department = in.nextLine();
                System.out.println("Can it be repeated? (true/false): ");
                boolean repeat = Boolean.parseBoolean(in.nextLine());

                Module m = new Module(code, name, credits, length, department, repeat);

                System.out.println("Prerequisites split with ; (leave blank if none): ");
                String prereqs = in.nextLine();
                if (!prereqs.isBlank())
                {
                    for (String p : prereqs.split(";"))
                    {
                        m.addPrerequisite(p.trim().toUpperCase());
                    }
                }
                modules.addModule(m);
                System.out.println("Added: " + m);
            }
            catch (Exception e)
            {
                System.out.println("Error adding module: " + e.getMessage());
            }
        }
        else if (command.equals("E"))
        {
            System.out.println("Module code: ");
            Module m = modules.findModule(in.nextLine());
            if (m == null)
            {
                System.out.println("No module with that code");
            }
            else
            {
                System.out.println(m); //show it before editing
                System.out.println("N)ame C)redits D)epartment");
                command = in.nextLine().toUpperCase();
                try
                {
                    if (command.equals("N"))
                    {
                        System.out.println("Enter: ");
                        m.setName(in.nextLine());
                    }
                    else if (command.equals("C"))
                    {
                        System.out.println("Enter: ");
                        m.setCredits(Integer.parseInt(in.nextLine()));
                    }
                    else if (command.equals("D"))
                    {
                        System.out.println("Enter: ");
                        m.setDepartment(in.nextLine());
                    }
                    System.out.println("Now: " + m);
                }
                catch (IllegalArgumentException e)
                {
                    System.out.println("Not changed: " + e.getMessage());
                }
            }
        }
    }

    //RR = view all results, or record a new letter grade
    private void recordResultsMenu() {
        System.out.println("V)iew R)ecord");
        String command = in.nextLine().toUpperCase();

        if (command.equals("V")) //see every student's results
        {
            if (results.isEmpty())
            {
                System.out.println("No results recorded");
            }
            for (StudentResults sr : results.values())
            {
                System.out.println("Student " + sr.getStudentId());
                for (ModuleResult r : sr.getAllResults())
                {
                    System.out.println("   " + r);
                }
                System.out.println("   Total credits: " + sr.getTotalCredits());
            }
        }
        else if (command.equals("R")) //record a grade for one student
        {
            try
            {
                System.out.println("Student ID: ");
                String id = in.nextLine().trim();
                System.out.println("Module code: ");
                Module m = modules.findModule(in.nextLine());
                if (m == null)
                {
                    System.out.println("No module with that code");
                }
                else
                {
                    System.out.println("Grade (A1 A2 B1 B2 B3 C1 C2 C3 D1 F NG): ");
                    String letter = in.nextLine();
                    System.out.println("Year (e.g. 2025): ");
                    int year = Integer.parseInt(in.nextLine());
                    System.out.println("Semester (1 = Autumn, 2 = Spring): ");
                    int semester = Integer.parseInt(in.nextLine());

                    ModuleResult r = getResults(id).recordResult(m, letter, year, semester);
                    System.out.println("Recorded: " + r);
                }
            }
            catch (IllegalArgumentException e) //not a number, bad grade or bad semester
            {
                System.out.println("Not recorded: " + e.getMessage());
            }
        }
    }

        // A = view admin grades or record new ones
    private void adminGradeMenu() {
        System.out.println("V)iew R)ecord");
        String command = in.nextLine().toUpperCase();

        if (command.equals("V")) //view admin grades
        {
            boolean found = false;
            for (StudentResults sr : results.values()) {
                for (ModuleResult mr : sr.getAllResults()) {
                    if (mr.getGrade() instanceof AdminGrade) {
                        System.out.println(mr);
                        found = true;
                    }
                }
            }
            if (!found) {
                System.out.println("No admin grades recorded.");
            }
        }
        else if (command.equals("R")) //record admin grade
        {
            try
            {
                System.out.println("Student ID: ");
                String ID = in.nextLine();
                System.out.println("Module code: ");
                Module module = modules.findModule(in.nextLine());
                if (module == null) {
                    System.out.println("No module with that code");
                }
                else {
                    System.out.println("Admin grade code (EX, R, RE, X, Y, W, I): ");
                    String code = in.nextLine();
                    System.out.println("Year (e.g. 2025): ");
                    int year = Integer.parseInt(in.nextLine());
                    System.out.println("Semester (1 = Autumn, 2 = Spring): ");
                    int semester = Integer.parseInt(in.nextLine());

                    ModuleResult result = getResults(ID).recordAdminGrade(module, code, year, semester);
                    System.out.println("Recorded: " + result);
                }
            }
            catch (IllegalArgumentException e) {
                System.out.println("Not recorded: " + e.getMessage());
            }
        }
    
    }

    //gets a student's results, or makes an empty set if they have none yet
    private StudentResults getResults(String id) {
        StudentResults sr = results.get(id);
        if (sr == null) {
            sr = new StudentResults(id);
            results.put(id, sr);
        }
        return sr;
    }
    /**
     * Staff version, asks for any student ID.
     */
    private void qcaMenu()
    {
        System.out.println("Student ID: ");
        String id = in.nextLine();
        showQCA(id);
    }
    /**
     * Department exam board. Lists the students on a programme and flags anyone with
     * a year QCA under 2.00. The UL handbook (1.5.3) uses the cumulative QCA and full
     * credits, we simplified it to the year QCA.
     */
    private void examBoardMenu()
    {
        System.out.println("Programme name: ");
        String programmeName = in.nextLine();
        System.out.println("Year: ");
        int year;
        try
        {
            year = Integer.parseInt(in.nextLine());
        }
        catch (NumberFormatException e)
        {
            System.out.println("Please enter a year like 2025");
            return;
        }
        int belowStandard = 0;                                  
        System.out.println("Exam board: " + programmeName + " " + year);

        for(Students s : students.getAllStudents()) //getAllStudents() still to be added to AddStudents
        {
            if(s.getProgramme() != null && s.getProgramme().getName().equals(programmeName))
            {
                QCACalculation qca = new QCACalculation(getResults(s.getID()).getAllResults());

                if(qca.getSemesterAH(year, 1) + qca.getSemesterAH(year, 2) == 0)
                {
                    System.out.println(s.getID() + "  " + s.getFirstName() + " " + s.getSurName() + "  no results for " + year);
                }
                else
                {
                    double yearQCA = qca.getYearQCA(year);
                    System.out.printf("%s  %s %s  QCA: %.2f%n", s.getID(), s.getFirstName(), s.getSurName(), yearQCA);
                    if(yearQCA < 2.0)
                    {
                        System.out.println("Below minimum");
                        belowStandard++; 
                    }
                }
            }
        }
        System.out.println(belowStandard + " student(s) below the minimum standard");
    }
    /**
     * Shows a student's repeat decisions for a year.
     */
        private void showRepeatDecisions(String id)
    {
        Students s = students.findStudent(id);

        if(s == null)
        {
            System.out.println("No student with that ID");
        }else
        {
            System.out.println("Year: ");
            int year;
            try
            {
                year = Integer.parseInt(in.nextLine());
            }
            catch (NumberFormatException e)
            {
                System.out.println("Please enter a year like 2025");
                return;
            }
            RepeatDecisions rd = new RepeatDecisions(getResults(id).getAllResults());
            System.out.print(rd.getDecision(year));
        }
    }
    /**
     * Staff version, asks for any student ID.
     */
    private void repeatMenu()
    {
        System.out.println("Student ID: ");
        String id = in.nextLine();
        showRepeatDecisions(id);
    }       
}
