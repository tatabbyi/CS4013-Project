package RecordsSystemUL;

public class RegisterStudentProgrammes {
    
    public boolean registerStudent(Students student, Programme programme){//registering students into a programme

        if(!programme.meetsRequirement(student)){
            System.out.println("Student doesn't meet programme requirements");
            return false;
        }

        if(programme.getIntake()<=0){ //checking if the programme has remaining places
            System.out.println("Programme is full.");
            return false;
        }
        System.out.println("Student is sucessfully registered to " +programme.getName());
        return true;

    }

}
