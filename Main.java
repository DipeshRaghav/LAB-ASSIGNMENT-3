import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager mgr = new StudentManager();
        try {
            mgr.addStudent(new Student(102, "Karan", "karan@mail.com", "BCA", 77.5));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
        try {
            Student s = mgr.getStudent(102);
            s.displayInfo();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program execution completed.");
        sc.close();
    }
}
