import java.util.Scanner;

public class StudentView {
    private Scanner scanner = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n--- Student Management Menu ---");
        System.out.println("1. Enter Student Details");
        System.out.println("2. Print Student Details (ID, Name, Course)");
        System.out.println("3. Exit");
        System.out.print("Choose an option (1-3): ");
        
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number (1-3): ");
            scanner.next();
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); 
        return choice;
    }

    public String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public void printStudentDetails(String studentId, String studentName, String studentCourse) {
        if (studentId == null || studentId.isEmpty()) {
            System.out.println("\n[!] No student details found. Please enter details first.");
            return;
        }
        System.out.println("     STUDENT DETAILS       ");
        System.out.println("===========================");
        System.out.println(" ID     : " + studentId);
        System.out.println(" Name   : " + studentName);
        System.out.println(" Course : " + studentCourse);
    }
}