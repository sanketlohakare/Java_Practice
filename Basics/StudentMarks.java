
import java.util.Scanner;

class StudentMarks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Enter marks of five subjects
        System.out.println("Enter marks of five subjects:");

        System.out.print("Subject 1: ");
        float s1 = sc.nextFloat();

        System.out.print("Subject 2: ");
        float s2 = sc.nextFloat();

        System.out.print("Subject 3: ");
        float s3 = sc.nextFloat();

        System.out.print("Subject 4: ");
        float s4 = sc.nextFloat();

        System.out.print("Subject 5: ");
        float s5 = sc.nextFloat();

        // Calculate Total
        float total = s1 + s2 + s3 + s4 + s5;

        // Calculate Average
        float average = total / 5;

        // Calculate Percentage (each subject out of 100)
        float percentage = (total / 500) * 100;

        // Display result
        System.out.println("Total Marks = " + total);
        System.out.println("Average = " + average);
        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    }
}
