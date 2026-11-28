package RecordsSystemUL;
//records module results, with qpv that ive taken from UL handbook
public class LetterGrade extends Grade {
    //parallel arrays LETTERS goes with QPVS and NAMES
    private static final String[] LETTERS = {"A1", "A2", "B1", "B2", "B3", "C1", "C2", "C3", "D1", "F", "NG"};
    private static final double[] QPVS = {4.00, 3.70, 3.30, 3.00, 2.70, 2.30, 2.00, 1.70, 1.60, 0.00, 0.00};
    private static final String[] NAMES = {"Outstanding", "Excellent", "Very Good", "Good", "Competent", "Satisfactory", "Acceptable", "Minimally Acceptable", "Weak (compensating fail)", "Fail", "No Grade"};
    //lowest % needed for each letter
    private static final double[] MIN_MARK = {80, 72, 64, 60, 56, 52, 48, 40, 35, 0};
    private static final String[] MARK_LETTERS = {"A1", "A2", "B1", "B2", "B3", "C1", "C2", "C3", "D1", "F"};

    private double qpv;

    //make a grade from its letter
    public LetterGrade(String letter) {
        super(letter.toUpperCase(), ""); //call Grade's constructor first
        int index = findIndex(letter);
        if (index == -1) {
            throw new IllegalArgumentException(letter + " is not a valid UL grade");
        }
        this.qpv = QPVS[index];
        this.description = NAMES[index];}

    //make a grade from a percentage (grade 67% gives B1)
    public static LetterGrade fromMark(double mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Mark must be between 0 and 100");
        }
        for (int i = 0; i < MIN_MARK.length; i++) {
            if (mark >= MIN_MARK[i]) {
                return new LetterGrade(MARK_LETTERS[i]);
            }
        }
        return new LetterGrade("F"); //never reached keeps compiler happy
    }

    public static double findQpv(String letter) {
        double Qpv;

        if(letter.equals("A1")){
        Qpv = 4.00;
    }
    else if(letter.equals("A2"))
    {
        Qpv = 3.60;
    }
    else if(letter.equals("B1"))
    {
        Qpv = 3.20;
    }
    else if(letter.equals("B2"))
    {
        Qpv = 3.00;
    }
    else if(letter.equals("B3"))
    {
        Qpv = 2.80;
    }
    else if(letter.equals("C1"))
    {
        Qpv = 2.60;
    }
    else if(letter.equals("C2"))
    {
        Qpv = 2.40;
    }
    else if(letter.equals("C3"))
    {
        Qpv = 2.00;
    }
    else if(letter.equals("D1"))
    {
        Qpv = 1.60;
    }
    else
    {
        Qpv = 0.00;
    }
        return Qpv;
    }

    //zero based index of the letter in the LETTERS array, -1 if not found
    private static int findIndex(String letter) {
        for (int i = 0; i < LETTERS.length; i++) {
            if (LETTERS[i].equals(letter)) {
                return i;
            }
        }
        return -1; //not found
    }

    //get the qpv for this grade
    public double getQpv() {
        return qpv;
    }

    public boolean hasQpv() {
        return true; //all letter grades have a qpv
    }

    @Override 
    public boolean awardsCredits() {
        return qpv >= 1.60; //A1 down to D1
    }

    @Override
    public boolean hasQPV() {
        return true; //all letter grades have a qpv
    }

    @Override
    public boolean isDeficient() {
        return code.equals("F") || code.equals("NG"); 
    }

    //extra helper
    public boolean isPass() {
        return qpv >= 2.00; //2.00 and above are passing
    
    }

    public boolean iscompensatingFail() {
        return code.equals("D1");
    }

    @Override
    public String toString() {
        return code + "( QPV" + qpv + ")";
    }
}

