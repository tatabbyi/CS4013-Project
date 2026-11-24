package RecordsSystemUL;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner; //This will help to get inputs from the data.csv file


public class Students { //creating a class that will be used for later
    public static void main(String[]args){
        Scanner ulObj = new Scanner(System.in);

        System.out.println("Enter your First Name:"); 
        String firstName = ulObj.nextLine();

        System.out.println("Enter your Surname:"); 
        String surName = ulObj.nextLine();

        System.out.println("Enter your Date of Birth:"); 
        int dOB = ulObj.nextInt();
        System.out.println("Enter your Address:"); 
        String address = ulObj.nextLine();
    }
}   