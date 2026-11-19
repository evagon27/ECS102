import java.io.*;
import java.util.Scanner;

public class fileRead {
    public FileRead(String filename) throws Exception{
        File file = new File(filename);
        Scanner s = new Scanner(file);
        int total = 0;
        String user = "";
        int countdays = 0;
        while (s.hasNextLine()) {
            String line = s.nextLine();
            String[] tokens = line.split(",");
            if (user.equals("")){
                System.out.println(user + " slept" + total + " min     avg " + total * 1.0/countdays/60 + " hours");
                user = tokens[0];
                total = 0;
                countdays = 0;
                countdays += 1;
                total = total + Integer.parseInt(tokens[2]);
            }
            else if (user.equals(tokens[0])) {
                total = total + Integer.parseInt(tokens[2]);
            }
            //0 and 2

        }
    }
}

public static void main(String[] args) throws Exception{
    FileRead file = new FileRead("sleep.csv");
}