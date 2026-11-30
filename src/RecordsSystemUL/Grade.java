package RecordsSystemUL;

public abstract class Grade {
    /**
 * This is the abstract parent class for every grade a student can receive.
 * A grade is always either a LetterGrade (A1 to NG) or an AdminGrade (EX, R, RE, X, Y, W, I),
 * so a plain Grade can never be created.
 * Each subclass must say whether it awards credits, whether it has a QPV, what its QPV is
 * and whether it is deficient.
 * Grade
 */
    
    protected String code;          // e.g. "B2" or "F"
    protected String description;   // feedback

    protected Grade(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode(){return code;}
    public String getDescription(){return description;}

    //asks if module credits are awarded for this grade
    public abstract boolean awardsCredits();

    //does it have QPV used in QCA calculation
    public abstract boolean hasQPV();

    //quality point value (0.0 if none)
    public abstract double getQPV();

    public abstract boolean isDeficient();

  @Override 
  public String toString() {
        return code;
    }
}