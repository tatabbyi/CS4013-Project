package RecordsSystemUL;

public class AddModule {
    private String code; // e.g. "CS4013"
    private String name; // e.g. "Object Oriented Development"
    private int credits; // e.g 5
    private int length; // how many semesters it runs for (normally 1)
    private String department; //e.g Science 
    private boolean repeatOption; //can it be repeated
    private ArrayList<String> prerequisites; //codes of modules you must pass first

        public AddModule(String code, String name, int credits , int length, String department, boolean repeatOption) {
            if (credits <= 0) {
                throw new IllegalArgumentException("Credits must be greater than 0");
            }
        }
    }