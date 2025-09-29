import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your full name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine();
        System.out.print("Enter your course & section: ");
        String course = input.nextLine();
        System.out.print("Enter your favorite subject: ");
        String favoriteSubject = input.nextLine();
        System.out.print("Are you enrolled? (true/false): ");
        Boolean enrolled = input.nextBoolean();

        System.out.println("");
        System.out.println("---Student Information---");
        System.out.println("");
        System.out.println("Full Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course/Section: " + course);
        System.out.println("Favorite Subject; " + favoriteSubject);
        System.out.println("Enrolled: " + enrolled);

        input.close();
    }
}
