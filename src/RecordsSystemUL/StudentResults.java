package RecordsSystemUL;

import java.util.ArrayList;
//record module results + record admin grade

//holds for one students module results 
public class StudentResults {
    private String studentId;
    private ArrayList<ModuleResult> results = new ArrayList<>();

    public StudentResults(String studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentId() {
        return studentId;
    }

    public ArrayList<ModuleResult> getAllResults() {
        return results;
    }
    
    //record module results
    public ModuleResult recordResult(Module module, double mark, int year, int semester) {
        return recordGrade(module, LetterGrade.fromMark(mark), year, semester);
    }

    //record letter grade result
    public ModuleResult recordResult(Module module, String letter, int year, int semester) {
        return recordGrade(module, new LetterGrade(letter), year, semester);
    }

    //record admin grade
    public ModuleResult recordAdminGrade(Module module, String code, int year, int semester) {
        return recordGrade(module, new AdminGrade(code), year, semester);
    }
}
