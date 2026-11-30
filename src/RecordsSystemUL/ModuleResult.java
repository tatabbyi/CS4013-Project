package RecordsSystemUL;

/**
 * This records one attempt by a student at a module in a given year and semester.
 * It has a module and a grade (aggregation), and the grade can be either
 * a LetterGrade or an AdminGrade (polymorphism).
 * It works out the credits earned and the QPV for that attempt.
 * ModuleResult
 */
public class ModuleResult {
    private Module module;
    private Grade grade; //can be a LetterGrade or an AdminGrade (polymorphism)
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
         }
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
        //this will get QPV from lettergrade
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
        return module.getCode() + "  " + term + " " + year + "  " + grade.getCode() + " (QPV " + String.format("%.2f", getQPV()) + ")" + " " + result + " credits earned: " + getCreditsEarned();
    }

}

