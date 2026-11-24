package RecordsSystemUL;



public class Students { //creating a class that will be used for later
    
    private String firstName; //storing the information about to be given in this variable
    private String surName;
    private String dob;
    private String address;

    public Students(String firstName,String surName, String dob, String address){
        
        this.firstName = firstName;
        this.surName = surName;
        this.dob = dob;
        this.address = address;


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

    @Override 
    public String toString(){
        return firstName + "," + surName + ","+ dob + "," + address;
    }
}   