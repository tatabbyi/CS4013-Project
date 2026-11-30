package RecordsSystemUL;

import java.util.ArrayList;
/**
 * This stores a single module, including its code, name, credits, length,
 * department, whether it can be repeated and its prerequisite modules.
 * Credits and length must be greater than 0, and a module can be written
 * as one line for modules.csv.
 * Module
 */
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
        
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.length = length;
        this.department = department;
        this.repeatOption = repeatOption;
        this.prerequisites = new ArrayList<>();   // starts empty4
     }

        //getters 
        public String getCode() { return code; }
        public String getName() { return name; }
        public int getCredits() { return credits; }
        public int getLength() { return length; }
        public String getDepartment() { return department; }
        public boolean getRepeatOption() { return repeatOption; }

        //setters for menu
        public void setName(String name) { this.name = name; }
        public void setDepartment(String department) { this.department = department; }
        public void setCredits(int credits) {
            if (credits <= 0) {
                throw new IllegalArgumentException("Credits must be greater than 0");
            }
            this.credits = credits;
        }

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
            return !prerequisites.isEmpty(); //returns true when at least one prerq
        }

        //csv
        public String toCsv() {
            String line = code + "," + name + "," + credits + "," + length + "," + department + "," + repeatOption;
            if (hasPrerequisites()) {
                line += "," + String.join(";", prerequisites); //join the prereqs with semicolons
            }
            return line;
        }

        //toString method (overrides the one in Object)
        @Override
        public String toString() {
            return code + "," + name + "," + credits + "," + length + "," + department + "," + repeatOption;
        }
}