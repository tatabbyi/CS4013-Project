package RecordsSystemUL;



public class Students { //creating a class that will be used for later
    
    private String firstName; //storing the information about to be given in this variable
    private String surName;
    private String dob;
    private String address;
    private Programme programme; //attempting to use the file programmes classes

    public Students(String firstName,String surName, String dob, String address,Programme programme){
        
        this.firstName = firstName;
        this.surName = surName;
        this.dob = dob;
        this.address = address;
        this.programme = programme; //calling the method programme


    }

    public String getFirstName(){ //getting the values of the private variables
        return firstName;
    }
    public String getSurName(){
        return surName;
    }
    public String getDob(){
        return dob;
    }
    public String getAddress(){
        return address;
    }
    public Programme getProgramme(){
        return programme;
    }

    @Override // this replaces default version of this method with the one i have created
    public String toString(){
        return firstName + "," + surName + ","+ dob + "," + address + "," + programme.getName();
    }
}   