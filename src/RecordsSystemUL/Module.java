package RecordsSystemUL;

public class Module {
    private String code; // e.g. "CS4013"
    private String name; // e.g. "Object Oriented Development"
    private int credits; // e.g 5
    private int length; // how many semesters it runs for (normally 1)
    private String department; //e.g Science 
    private boolean repeatOption; //can it be repeated
    private ArrayList<String> prerequisites; //codes of modules you must pass first

        public Module(String code, String name, int credits , int length, String department, boolean repeatOption) {
            if (credits <= 0) {
                throw new IllegalArgumentException("Credits must be greater than 0"); //must have credits greater than 0
            }
            if (length <= 0) {
                throw new IllegalArgumentException("Length must be at least 1 semester"); //semester 
            }
        }
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.length = length;
        this.department = department;
        this.repeatOption = repeatOption;
        this.prerequisites = new ArrayList<>();   // starts empty

        //getters 
        public String getCode() { return code; }
        public String getName() { return name; }
        public int getCredits() { return credits; }
        public int getLength() { return length; }
        public String getDepartment() { return department; }
        public boolean getRepeatOption() { return repeatOption; }

        //prerequisites
        public void addPrerequisite(String moduleCode) {
            if (!prerequisites.contains(moduleCode)) { //only add if not already on the list
                prerequisites.add(moduleCode);
            }
        }

        public ArrayList<String> getPrerequisites() { //a normal getter for the prerequisites list
            return prerequisites;
        }

        public boolean hasPrerequisites() {
            return !prerequisites.isEmpty(); //returns true when theres nothing in the list
        }

        //toString method (overrides the one in Object)
        @Override
        public String toString() {
            return code + "," + name + "," + credits + "," + length + "," + department + "," + repeatOption;
        }
    } 