package RecordsSystemUL;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

/**
 * Loads result.csv into a map of student ID to that student's results.
 * Each line is: student ID, module code, grade, year, semester.
 */
public class ResultsLoader
{
    public static HashMap<String, StudentResults> load(String filename, AddModule modules) throws FileNotFoundException
    {
        HashMap<String, StudentResults> results = new HashMap<>(); //student ID -> their results
        Scanner input = new Scanner(new File(filename));

        while (input.hasNextLine())
        {
            String[] parts = input.nextLine().split(",");
            if (parts.length < 5) //blank or broken line
            {
                continue;
            }

            String id = parts[0].trim();
            Module module = modules.findModule(parts[1].trim());
            if (module == null) //module code not in modules.csv
            {
                continue;
            }
            String grade = parts[2].trim();

            int year;
            int semester;
            try
            {
                year = Integer.parseInt(parts[3].trim());
                semester = Integer.parseInt(parts[4].trim());
            }
            catch (NumberFormatException e) //year or semester isn't a number
            {
                continue;
            }

            //get this student's results, or make an empty set the first time
            StudentResults sr = results.get(id);
            if (sr == null)
            {
                sr = new StudentResults(id);
                results.put(id, sr);
            }

            try
            {
                sr.recordResult(module, grade, year, semester); //letter grade
            }
            catch (IllegalArgumentException e)
            {
                try
                {
                    sr.recordAdminGrade(module, grade, year, semester); //admin grade like EX or I
                }
                catch (IllegalArgumentException e2)
                {
                    //not a valid grade, skip it
                }
            }
        }
        input.close();
        return results;
    }
        /**
     * Writes every result back to result.csv, one per line, in the same order load() reads them.
     */
    public static void save(String filename, HashMap<String, StudentResults> results) throws FileNotFoundException
    {
        PrintWriter output = new PrintWriter(new File(filename));
        for (StudentResults sr : results.values())
        {
            for (ModuleResult r : sr.getAllResults())
            {
                output.println(sr.getStudentId() + "," + r.getModule().getCode() + "," + r.getGrade().getCode() + "," + r.getYear() + "," + r.getSemester());
            }
        }
        output.close();
    }
}
