package RecordsSystemUL;
import java.time.LocalDate;
import java.util.ArrayList;

public class GenerateTranscript
{
    private Students student;
    private ArrayList<ModuleResult> results;

    public GenerateTranscript(Students newStudent, ArrayList<ModuleResult> newResults)
    {
        student = newStudent;
        results = newResults;
    }
    public void print()
    {
        System.out.println("University Of Limerick");
        System.out.println(LocalDate.now());
        System.out.println(student.getFirstName() + " " + student.getSurName());
        System.out.println(student.getAddress());
        System.out.println(student.getProgramme().getName());
        //ID, TEL STATUS not done in students yet
        //sem
    }
}
