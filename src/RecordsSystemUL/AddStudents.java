package RecordsSystemUL;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException; //input output execution
import java.util.ArrayList;
import java.util.Scanner;

/** This is going to manage the student records within the system.
 * This class is used for reading student data from a CSV file, adding new students and storing student objects in an ArrayList.
 */
public class AddStudents {

        
        private ArrayList<Students> students = new ArrayList<>(); // creating an arraylist to store students
        
        String filename = "src/Data/studentfiles.csv"; //location of the file

        public void readData(String filename) throws FileNotFoundException{// this is reading student data from csv and adding it to the array list

        Scanner input = new Scanner(new File(filename));

        AddProgramme programme = new AddProgramme(); //loading programme information
        programme.readData();

        AddModule module = new AddModule();
        module.readData("src/Data/studentfiles.csv");

        

     
        while(input.hasNextLine()){ //these lines of code will read one csv file one row at a time
            String line = input.nextLine();
            String[] parts = line.split("[,\t]");

            if(parts.length <11){
                continue; //validation check
            }

            Programme programme2 = programme.findProgramme(parts[9]);
            Module module2 = module.findModule(parts[10]);

            Students s = new Students(parts[0],parts[1],parts[2],parts[3],parts [4],parts[5],parts[6],Integer.parseInt(parts[7]),parts[8],programme2,module2); //integer parse is for the points 
            

            students.add(s);
        }

        input.close();
    }
    public Students findStudent(String id){ //searching for student ID
        for(Students s: students){ //loop
            if(s.getID().equals(id)){ //checking if ID matches the ID entered
                return s;
            }
        } return null;
    }

    public ArrayList<Students> getAllStudents(){
        return students;
    }


    public void addStudents(Scanner input, AddProgramme programmes, AddModule modules) throws IOException { 
        
        
        //collecting student information

        System.out.println("Enter your First Name:"); 
        String firstName = input.nextLine(); 

        System.out.println("Enter your Surname:"); 
        String surName = input.nextLine();

        System.out.println("Enter your Date of Birth");
        String dob = input.nextLine();

        System.out.println("Enter your Address:");
        String address = input.nextLine();

        System.out.println("Enter your phone number:");
        String phone = input.nextLine();

        System.out.println("Enter your student ID:");
        String id = input.nextLine();

        String status = "Current";

        System.out.println("Enter CAO points:");
        int points = Integer.parseInt(input.nextLine());

        System.out.println("Enter your programme choices");
        String programmeNames = input.nextLine();

        System.out.println("Enter your Module:");
        String moduleName = input.nextLine();

        System.out.println("Any previous degrees?:");
        String previousDegree = input.nextLine();

        

        
        Programme programme = programmes.findProgramme(programmeNames); //programme exists?

        if (programme == null){
            System.out.println("Programme not found");
            return;  //error msg if programme isnt found
        }

        Module module = modules.findModule(moduleName);

        if(module == null){
            System.out.println("Module not found");
            return;
        }

        Students student = new Students(firstName, surName, dob, address,phone,id ,status,points,previousDegree,programme,module); //creating new student object
        students.add(student); //Creating Objects + storing them

        FileWriter writer = new FileWriter(filename,true); //opening the csv file for appending

        writer.write(firstName + "," + surName + ","+ dob + "," + address + "," + phone + "," + id + "," + status + ","+ points + ","+ previousDegree + "," + programme.getName() + "," + module.getName() + "\n");

        writer.close(); 

        System.out.println("Student added successfully");
    

        }
    }
    

