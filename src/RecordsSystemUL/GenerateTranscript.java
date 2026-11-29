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
        System.out.println(student.getID());
        System.out.println(student.getPhone());
        System.out.println(student.getStatus());
        System.out.println(student.getAddress());
        System.out.println(student.getProgramme().getName());

        //sem
        if(results.isEmpty())
        {
            System.out.println("NO RESULTS");
            return;
        }

        QCACalculation qca = new QCACalculation(results);

        //first finding 1st yr and last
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
        //go through year by year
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
                System.out.println("AH: " + qca.getSemesterAH(year, sem) + " Credit hours: " + qca.getSemesterCreditHrs(year, sem) + " Factor: " + qca.getFactor() + " QCS: " + qca.getSemesterQCS(year, sem) + " Semester QCA: " + qca.getSemesterQCA(year, sem));
            }
        }
    }
    System.out.println();
    System.out.println("Overall QCA: " + qca.getOverallQCA());
    } 
}

