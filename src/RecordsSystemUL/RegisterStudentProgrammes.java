package RecordsSystemUL;

import java.util.ArrayList;



public class RegisterStudentProgrammes {
    
    public String registerStudent(Students student, Programme programme, ArrayList<Students> students){//registering students into a programme

        if(!programme.meetsRequirements(student)){
            student.setStatus("Registration Failed");
            return "Reigstration Failed, the requirements have not been met";
        }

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
