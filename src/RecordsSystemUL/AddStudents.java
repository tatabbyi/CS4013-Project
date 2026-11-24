package RecordsSystemUL;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class AddStudents {

        
        ArrayList<Students> students = new ArrayList<>(); // creating an arraylist to store students
        
        String filename = "src/Data/data.csv"; //location of the file

        public void addStudents() throws FileNotFoundException{

        Scanner input = new Scanner(System.in);


        System.out.println("Enter your First Name:"); 
        String firstName = input.nextLine(); //this will take in inputs for the csv file

        System.out.println("Enter your Surname:"); 
        String surName = input.nextLine();

        System.out.println("Enter your Date of Birth");
        String dob = input.nextLine();

        System.out.println("Enter your Address:");
        String address = input.nextLine();

        System.out.println("Enter your programme choices");
        String programmeNames = input.nextLine();
        AddProgramme programmes = new AddProgramme(); //this will load available programme info from the csv file
        programmes.readData("src/Data/data.csv");
        
        Programme programme = programmes.findProgramme(programmes);
    






    

    }
    
}
