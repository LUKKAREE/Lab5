package grade;
import java.io.*;
import java.util.*;

public class Command2 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        String findGrade;

        System.out.print("Enter a grade: ");
        findGrade = keyboard.next();

        try {

            FileReader infile = new FileReader("Grade.txt");
            Scanner input = new Scanner(infile);

            while(input.hasNext()) {

                String name = input.next();
                String grade = input.next();
                int score = input.nextInt();

                if(grade.equals(findGrade)) {
                    System.out.println(name + " " + score);
                }

            }

            infile.close();

        } catch(IOException error) {
            error.printStackTrace();
        }

    }

}
