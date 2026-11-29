package RecordsSystemUL;
//admin grades
//No QPV, so they are never counted in the QCA

public class AdminGrade extends Grade{
    private static final String[] CODES = {"EX", "R", "RE", "X", "Y", "W", "I"};
    private static final String[] MEANINGS = {"Exempt - credits awarded","Repeating module","Enrolment terminated - repeats in new enrolment", "Due to clear an I grade", "Due to clear a deficient grade","Withdrew formally","Incomplete"};
    
}
public AdminGrade(String code) [
    super,(code.toUpperCase(), "");
    int index = -1;
    for (int i = 0; i < CODES.length; i++) [
        if (CODES[i].equals(this.code)) [
            index = i;
        ]
    ]
]