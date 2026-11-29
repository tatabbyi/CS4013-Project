package RecordsSystemUL;

import java.io.FileWriter;
import java.io.IOException;

public class RegisterStudentProgrammes {
    
    public String registerStudent(Students student, Programme programme){//registering students into a programme

        if(!programme.meetsRequirement(student)){
            return "Reigstration Failed";
        }

        if(programme.getIntake()<=0){ //checking if the programme has remaining places
            return "Programme is full at the moment";
        }

        return "Current Student"; // student has successfully reigstered

    }
    public String leaverStudent(Students student){
        return "Student is withdrawn from this programme";
    }
}
