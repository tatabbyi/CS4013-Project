package RecordsSystemUL;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException; //input output execution
import java.util.ArrayList;
import java.util.Scanner;

public class AddStudents {

        
        ArrayList<Students> students = new ArrayList<>(); // creating an arraylist to store students
        
        String filename = "src/Data/data.csv"; //location of the file

        public void readData(String filename) throws FileNotFoundException{// this is reading student data from csv and adding it to the array list

        Scanner input = new Scanner(new File(filename));

        AddProgramme programme = new AddProgramme(); //loading programme information
        programme.readData("src/Data/data.csv");

        AddModule module = new AddModule();
        module.readData("src/Data/data.csv");

        

     
        while(input.hasNextLine()){ //these lines of code will read one csv file one row at a time
            String line = input.nextLine();
            String[] parts = line.split(",");

            if(parts.length <6){
                continue;
            }

            Programme programme2 = programme.findProgramme(parts[4]);
            Module module2 = module.findModule(parts[5]);

            Students s = new Students(parts[0],parts[1],parts[2],parts[3],programme2,module2);

            students.add(s);
        }

        input.close();
    }


    public void addStudents() throws IOException { 
        
        Scanner input = new Scanner(System.in);
        //collecting student information

        System.out.println("Enter your First Name:"); 
        String firstName = input.nextLine(); 

        System.out.println("Enter your Surname:"); 
        String surName = input.nextLine();

        System.out.println("Enter your Date of Birth");
        String dob = input.nextLine();

        System.out.println("Enter your Address:");
        String address = input.nextLine();

        System.out.println("Enter your programme choices");
        String programmeNames = input.nextLine();

        System.out.println("Enter your Module:");
        String moduleName = input.nextLine();

        AddProgramme programmes = new AddProgramme(); //this will load available programme info from the csv file
        programmes.readData("src/Data/data.csv");

        AddModule module = new AddModule();
        module.readData("src/Data/data.csv");
        
        Programme programme = programmes.findProgramme(programmeNames); //programme exists?

        if (programme == null){
            System.out.println("Programme not found");
            return;  //error msg if programme isnt found
        }

        if(module == null){
            System.out.println("Module not found");
        }

        Students student = new Students(firstName, surName, dob, address, programme,module); //creating new student object

        FileWriter writer = new FileWriter(filename,true); //opening the csv file for appending

        writer.write(firstName + "," + surName + ","+ dob + "," + address + "," + programme.getName() + "\n");

        writer.close(); 

        System.out.println("Student added successfully");
    

        }
    }
    

