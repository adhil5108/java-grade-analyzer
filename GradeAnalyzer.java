import java.util.Scanner;

public class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int mark = sc.nextInt();

        if (mark <= 100 && mark >= 90) {
            System.out.println("Grade: A");
        } else if (mark >= 80 && mark < 90) {
            System.out.println("Grade: B");
        } else if (mark >= 70 && mark < 80) {
            System.out.println("Grade: C");
        } else if (mark >= 60 && mark < 70) {
            System.out.println("Grade: D");
        } else if (mark >= 50 && mark < 60) {
            System.out.println("Grade: E");
        } else if (mark < 50 && mark >= 0) {
            System.out.println("Grade: F (Fail)");
        } else {
            System.out.println("Invalid input! Please enter marks between 0 and 100.");
        }

    }
}
