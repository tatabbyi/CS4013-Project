package RecordsSystemUL;

import java.util.ArrayList;
/**
 * This holds all of one student's module results and is used to record
 * new letter grades and admin grades.
 * It finds the attempt that counts for each module, checks prerequisites
 * and works out the student's total credits.
 * StudentResults
 *///record module results + record admin grade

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

    //both end up here it makes the result and then adds it to the list
    private ModuleResult recordGrade(Module module, Grade grade, int year, int semester) {
        ModuleResult result = new ModuleResult(module, grade, year, semester);
        results.add(result);
        return result;
    }

    //looking things up evert attempt this student has made at one module
    public ArrayList<ModuleResult> getAttempts(String moduleCode) {
        ArrayList<ModuleResult> attempts = new ArrayList<>();
        for (ModuleResult r : results) {
            if (r.getModule().getCode().equalsIgnoreCase(moduleCode)) {
                attempts.add(r);
            }
        }
        return attempts;
    }
     //all results ina semster 
     public ArrayList<ModuleResult> getResultsForSemester(int year, int semester) {
        ArrayList<ModuleResult> semesterResults = new ArrayList<>();
        for (ModuleResult r : results) {
            if (r.getYear() == year && r.getSemester() == semester) {
                semesterResults.add(r);
            }
        }
        return semesterResults;
    }
    //attempts for a specific module in a specific semester
    public ModuleResult getBestResult (String moduleCode){
        ModuleResult best = null;
        for (ModuleResult r : getAttempts(moduleCode)){
            Grade g = r.getGrade();
            if (g.getCode().equals("EX")) {
                return r; // EX is the best possible grade
            }
            if (g.hasQPV() && (best == null || g.getQPV() > best.getGrade().getQPV())) {
            best = r;  //high qpv
        }
        }
        return best;
    }

//passed prreqs
public boolean meetsprereqs(Module module){
    for (String prereq : module.getPrerequisites()){
        ModuleResult best = getBestResult(prereq);
        if (best == null || !best.getGrade().awardsCredits()) {
            return false; // either no attempt or no credits earned
        }
    }
    return true; // all prereqs met
}

//got credits for this module
public boolean hasPassed(String moduleCode){
    ModuleResult best = getBestResult(moduleCode);
    return best != null && best.getGrade().awardsCredits();
}



//total credits 
public int getTotalCredits(){
    int total = 0;
    ArrayList<String> counted = new ArrayList<>();
    for (ModuleResult r : results) {
        String moduleCode = r.getModule().getCode();
        if (!counted.contains(moduleCode)){
            counted.add(moduleCode);
            ModuleResult best = getBestResult(moduleCode);
            if (best != null){
                total += best.getCreditsEarned();
            }
        }
    }
    return total;
}

 }

