import java.util.Scanner;

public class GradeEvaluator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Quiz 1 score: ");
        int quiz1 = sc.nextInt();

        System.out.print("Enter Quiz 2 score: ");
        int quiz2 = sc.nextInt();

        System.out.print("Enter Quiz 3 score: ");
        int quiz3 = sc.nextInt();

        double average = (quiz1 + quiz2 + quiz3) / 3.0;

        System.out.print("Did the student have perfect sttendance? (true/false): ");
        boolean perfectAttendance = sc.nextBoolean();

        String formattedAverage = String.format("%.2f", average);
        System.out.println("\nAverage Score - " + formattedAverage);

        if (average >= 75) {
            System.out.println("Result: Passed");

            if (average >= 90 && perfectAttendance) {
                System.out.println("Additional Remark: With Honors");
            }
        } else {
            System.out.println("Result: Failed");
        }

        sc.close();
    }
}
