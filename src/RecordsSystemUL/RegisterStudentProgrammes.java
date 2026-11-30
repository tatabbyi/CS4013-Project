package RecordsSystemUL;

import java.util.ArrayList;

/**
 * This registers a student onto a programme
 * Validation is needed to check if the student meets the requirements
 * Interation for looping through student information
 * Setters also are used to update the student object
 * RegisterStudentProgrammes
 */

public class RegisterStudentProgrammes {
    
    public String registerStudent(Students student, Programme programme, ArrayList<Students> students){//registering students into a programme

        if(!programme.meetsRequirements(student)){
            student.setStatus("Registration Failed");
            return "Reigstration Failed, the requirements have not been met";
        }
        /**
         * This will Iterate through the ArrayList of Students objects
         * Encapsulation is used through getProgramme() to access each student assigned programme.
         */
        int currentStudents = 0;
        for(Students s: students){
            if (s.getProgramme() !=null && s.getProgramme().getName().equals(programme.getName())){
                currentStudents++; //making sure student has a programme assigned.
            }
        }

        if(currentStudents>=programme.getIntake()){ //checking if the programme has reached maximum intake
            return "Programme is full at the moment";
        }

        student.setProgramme(programme); //assigning student to programmme

        student.setStatus("Current");
        return "Student has successfully reigerested for this programme"; // student has successfully reigstered

    }
    
}
