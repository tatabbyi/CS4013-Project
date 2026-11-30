package RecordsSystemUL;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Prints a student's transcript: their details, each semester's modules and
 * totals, then the overall QCA. The numbers come from QCACalculation.
 */
public class GenerateTranscript
{
    private Students student;
    private ArrayList<ModuleResult> results;

    public GenerateTranscript(Students newStudent, ArrayList<ModuleResult> newResults)
    {
        student = newStudent;
        results = newResults;
    }
    /**
     * Prints the transcript. Semesters with no modules are skipped.
     */
    public void print()
    {
        System.out.println("University Of Limerick");
        System.out.println(LocalDate.now());
        System.out.println(student.getFirstName() + " " + student.getSurName());
        System.out.println(student.getID());
        System.out.println(student.getPhone());
        System.out.println(student.getStatus());
        System.out.println(student.getAddress());
        System.out.println(student.getProgramme().getName());

        //semester section
        if(results.isEmpty())
        {
            System.out.println("NO RESULTS");
            return;
        }

        QCACalculation qca = new QCACalculation(results);

        //find the first and last year
        int firstYear = results.get(0).getYear();
        int lastYear = firstYear;
        for(ModuleResult r : results)
        {
            if(r.getYear() < firstYear)
            {
                firstYear = r.getYear();
            }
            if(r.getYear() > lastYear)
            {
                lastYear = r.getYear();
            } 
        }
        //each year, then each semester in it
        for (int year = firstYear; year <= lastYear; year++)
        {
            for(int sem = 1; sem <= 2; sem++)
            {
                if(qca.getSemesterAH(year, sem) > 0)
                {
                System.out.println();
                System.out.println("Year: " + year + " Semester: " + sem);
                for(ModuleResult r : results)
                {
                    if(r.getYear() == year && r.getSemester() == sem)
                    {
                        System.out.println("Module code: " + r.getModule().getCode() + " Grade: " + r.getGrade().getCode() + " Module credits: " + r.getModule().getCredits());
                    }
                }
                System.out.printf("AH: %.2f Credit hours: %.2f Factor: %.2f QCS: %.2f Semester QCA: %.2f%n", qca.getSemesterAH(year, sem), qca.getSemesterCreditHrs(year, sem), qca.getFactor(), qca.getSemesterQCS(year, sem), qca.getSemesterQCA(year, sem));
            }
        }
    }
    System.out.println();
    System.out.printf("Overall QCA: %.2f%n", qca.getOverallQCA());
    } 
}

