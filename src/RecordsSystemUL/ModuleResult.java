package RecordsSystemUL;

//this will record the results of a module (AGGREGATION/CONPOSITION) and will have a module and a grade (polymorphism)
public class ModuleResult {
    private Module module;
    private Grade grade; //can be a LetterGrade or an AdminGrade (polymorphism) (both need to beadded later)
    private int year; //academic year e.g. 2025
    private int semester; //1 = Autumn, 2 = Spring
    
    public ModuleResult(Module module, Grade grade, int year, int semester) {
        if (semester != 1 && semester != 2) {
            throw new IllegalArgumentException("Semester must be 1 (Autumn) or 2 (Spring)");
        }
        this.module = module;
        this.grade = grade;
        this.year = year;
        this.semester = semester;

        //getters
        public Module getModule() { return module; }
        public Grade getGrade() { return grade; }
        public int getYear() { return year; }
        public int getSemester() { return semester; }

        //used to swap placeholder grade like E for the real one later
        public void setGrade(Grade grade) {
            this.grade = grade;
        }

        //the QCA
        //credits the student earns, the module's credits, or 0 if the grade gives none
        public int getCreditsEarned() {
            if (grade.awardsCredits()) {
                return module.getCredits();
            }
            return 0;
        }
        //this will get QPV when added into lettergrade (not added yet will change once i add it)
         public double getQPV() {
        if (grade.hasQPV()) {
            return grade.getQPV();
        }
        return 0.0;
    }

    @Override
    public String toString() {
        String term = (semester == 1) ? "Autumn" : "Spring";
        String result = grade.awardsCredits() ? "PASS" : "FAIL";
        return module.getCode() + "  " + term + " " + year + "  " + grade + " (QPV " + String.format("%.2f", getQPV()) + ")" + "  " + result + "  credits earned: " + getCreditsEarned();
    }

    }
}
