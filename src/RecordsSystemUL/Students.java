package RecordsSystemUL;

import java.util.ArrayList;

public class Students { //creating a class that will be used for later
    
    private String firstName; //storing the information about to be given in this variable
    private String surName;
    private String dob;
    private String address;
    private String phone;
    private String id;
    private Programme programme; //attempting to use the file programmes classes
    private Module module; 
    private String status;
    private int points;
    private String previousDegree;

    private ArrayList<ModuleResult> results;




    public Students(String firstName,String surName, String dob, String address,String phone,String id,String status, int points, String previousDegree,Programme programme, Module module){
        
        this.firstName = firstName;
        this.surName = surName;
        this.dob = dob;
        this.address = address;
        this.phone = phone;
        this.id = id;
        this.status = status;
        this.points = points;
        this.previousDegree = previousDegree;

        this.programme = programme; //calling the method programme
        this.module = module;
        this.results = new ArrayList<>();
        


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
    public String getPhone(){
        return phone;
    }
    public String getID(){
        return id;
    }
     public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public int getPoints(){
        return points;
    }
    public String getPreviousDegree(){
        return previousDegree;
    }

    public Programme getProgramme(){
        return programme;
    }
    public void setProgramme(Programme programme){
        this.programme = programme;
    }
    public Module getModule(){
        return module;
    }
    public ArrayList<ModuleResult>getResults(){
        return results;
    }
   

    @Override // this replaces default version of this method with the one i have created
    public String toString(){
        return firstName + "," + surName + ","+ dob + "," + address + ","+ phone + "," +  id + "," + status + "," + points + "," + previousDegree+ "," + programme.getName() + ","+ module.getName();
    }
}   