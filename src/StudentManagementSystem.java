import java.util.Scanner;
public class StudentManagementSystem {
    public static void main(String[] args){

       Scanner scan = new Scanner(System.in);

       System.out.println("Enter the student name: ");
       String name = scan.next();

        System.out.println("Enter the student ID: ");
        int id = scan.nextInt();

        Student student = new Student(name, id);

        System.out.println("\nStudent information: ");
        student.displayInfo();
    }
}
