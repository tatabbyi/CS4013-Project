package RecordsSystemUL;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class AddStudents {

    private String firstName; //using "private" to store info
    private String surName;
    private String dob;
    private String address;

    public AddStudents(String firstName,String surName, int dob, String address){ //This constructor will intialise the student object. (String/int differientate the type of data that is coming in)

        this.firstName = firstName; //this is calling an instant method now.
        this.surName = surName;
        this.dob = dob;
        this.address = address;

    }
    
}
