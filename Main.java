
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        // Create Student Object
        Student s = new Student(id, name, age, dept, email);

        // Pass Student Object to DAO
        dao.insertStudent(s);

        // Display Retrieved Student Information
        dao.displayStudents();

        sc.close();
    }
}
