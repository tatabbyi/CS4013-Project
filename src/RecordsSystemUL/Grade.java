package RecordsSystemUL;

public class Grade {
    //abstact class for grades, with subclasses LetterGrade and AdminGrade (will be added after)
    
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