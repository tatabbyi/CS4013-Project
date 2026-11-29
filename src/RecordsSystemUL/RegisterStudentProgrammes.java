package RecordsSystemUL;

import java.io.FileWriter;
import java.io.IOException;

public class RegisterStudentProgrammes {
    
    public String registerStudent(Students student, Programme programme){//registering students into a programme

        if(!programme.meetsRequirements(student)){
            return "Reigstration Failed, the requirements have not been met";
        }

        if(programme.getIntake()<=0){ //checking if the programme has remaining places
            return "Programme is full at the moment";
        }
        programme.setIntake(programme.getIntake()-1); //accepted?
        return "Student has successfully reigerested for this programme"; // student has successfully reigstered

    }
    
}
