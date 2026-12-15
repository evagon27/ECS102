// FileOperator
//___________________________
 //- myFile : File 
// - fileReader : Scanner
//______________________________________
 //+ getStringData(filename : String)  : ArrayList<String> 

import java.util.*;
import java.io.*;
import java.io.File;
import java.io.FileNotFoundException;

public class FileOperator {
    private static File myFile;
    private static Scanner fileReader;

    public static ArrayList<String> getStringData(String filename) throws Exception{
        ArrayList<String> list = new ArrayList<>();
        try {
            myFile = new File(filename);
            fileReader = new Scanner(myFile);
            while(fileReader.hasNextLine()) {
                list.add(fileReader.nextLine());
            } 
        }
        catch(FileNotFoundException e) {
            System.out.println(e.getMessage());
        }   


        return list;
    }
}
