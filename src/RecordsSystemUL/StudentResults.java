package RecordsSystemUL;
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
    
}
