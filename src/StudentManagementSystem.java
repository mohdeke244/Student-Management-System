import java.util.Scanner;
public class StudentManagementSystem {
    public static void main(String[] args){

       Scanner scan = new Scanner(System.in);
        System.out.println("Enter number of students: ");
        int numStudents = scan.nextInt();
        Student[] students = new Student[numStudents];

        for(int i=0; i<numStudents; i++){

            System.out.println("\nEnter the student info " + (i+1)+ ": ");

            System.out.println("Enter the student name: ");
            String name = scan.next();

            System.out.println("Enter the student ID: ");
            int id = scan.nextInt();

            Student student = new Student(name, id);

            students[i] = student;
        }

        System.out.println("\nAll Student information: ");

        for(int i=0; i<numStudents; i++){
            System.out.println("\nStudent"+(i+1)+ ": ");
            students[i].displayInfo();
        }




    }
}
