import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.io.*;


public class NumsGen {
    /*purpose of this file is to generate a large list of 6 digit keys
    to be executed in Main. 
    Once the test is done, it will output to a file which Main will read and execute with.
    May use circlein and my cheatsheets for help

    */
     private static final int COUNT = 10;
     private static final int MIN = 1000;   // smallest possible ID
     private static final int MAX = 9999;   // largest possible ID
     private static final String OUTPUT_FILE = "ids_and_initials.txt";

     private static final Random r = new Random();
     // declared Random r = new Random();

     public static List<Integer> generateIDs(int count){
          List<Integer> ids = new ArrayList<>();

          for (int i = 0; i < count; i++) {
               // A random six digit number gets generated
               int id = r.nextInt(MAX - MIN + 1) + MIN;
               ids.add(id);
          }

          return ids;
     }

    public static List<String> generateInitials(int count) {
          List<String> initials = new ArrayList<>();
          //for count amount of times, we fill the initials list with a set for randomly gen initials with char

          //Below this generates a list of three digit Initials
          // How to generate random char
          // char c = (char)(r.nextInt(26) + 'a');

          for (int i = 0; i < count; i++) {
               //A random Letter is chose as a first, mid and last initial.
               //For the sake of simplicity i am ignoring two named peasants

               char first = (char)(r.nextInt(26) + 'A');
               char mid = (char)(r.nextInt(26) + 'A');
               char last = (char)(r.nextInt(26) + 'A');
               //This gets appended to the initials list
               initials.add("" + first +"."+ mid +"." + last);
          }

          return initials;
     }

   public static void main(String[] args) {
     List<Integer> ids = generateIDs(COUNT);
     List<String> initials = generateInitials(COUNT);


     

     // Try block to check for exceptions
     // file write code snatched from https://www.geeksforgeeks.org/java/java-program-to-write-into-a-file/
     try {
          BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

          System.out.print("Enter the Path : ");

          // Reading File name
          
          //went with id_initials.txt
          String path = br.readLine();

          // Create an object of BufferedWriter
          BufferedWriter f_writer = new BufferedWriter(new FileWriter(path));

     // Writing (content) to the file
     //   f_writer.write(text);
     for (int i = 0; i < COUNT; i++) {
          // insert here ids.get(i)
          f_writer.write(ids.get(i) + " " + initials.get(i) + "\n");
          // f_writer.write(initials.get(i) + "\n");
     }

     // This part shows the output in the terminal, now commented out
     for (int i = 0; i < COUNT; i++) {
          System.out.println(ids.get(i)+ " " +initials.get(i) + "\n");
     }

          // Close the BufferedWriter object
          f_writer.close();
     }

     // Catch block to handle if exceptions occurs
     catch (IOException e) {

          // Print the exception on console
          // using getMessage() method
          System.out.print(e.getMessage());
     }

   }


}


