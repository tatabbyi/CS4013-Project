package RecordsSystemUL;
//admin grades
//No QPV, so they are never counted in the QCA

public class AdminGrade extends Grade{
    private static final String[] CODES = {"EX", "R", "RE", "X", "Y", "W", "I"};
    private static final String[] MEANINGS = {"Exempt - credits awarded","Repeating module","Enrolment terminated - repeats in new enrolment", "Due to clear an I grade", "Due to clear a deficient grade","Withdrew formally","Incomplete"};
    

    public AdminGrade(String code) {
    super,(code.toUpperCase(), "");
    int index = -1;
    for (int i = 0; i < CODES.length; i++) {
        if (CODES[i].equals(this.code)) {
            index = i;
        }
    }
    if (index == -1) {
        throw new IllegalArgumentException(code + " is not a valid admin grade");
    }
    this.description = MEANINGS[index];
    }

    //answering Grade's abstract questions
    @Override
    public boolean awardsCredits() {
        return code.equals("EX"); // only an exemption gives credits
    }

    @Override
    public boolean getQPV() {
        return 0.0; // admin grades are never in the QCA
    }

    @Override
    public boolean hasQpv() {
        return false; // admin grades are never in the QCA
    }

    @Override
    public boolean isDeficient() {
        return code.equals("I"); // an incomplete still has to be cleared
    }

    @Override
    public String toString() {
        return code + " (" + description + ")";
    }
}
