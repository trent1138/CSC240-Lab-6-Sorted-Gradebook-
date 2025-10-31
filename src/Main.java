import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gradebook gradebook = new Gradebook(5);

        
        // enter 5 students
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter student <firstName> <lastName> <score>: ");
            String firstName = scanner.next();
            String lastName = scanner.next();
            int testScore = scanner.nextInt();

            Student student = new Student(firstName, lastName, testScore);
            gradebook.addStudent(student);
        }

        
        // Sort by descending order
        gradebook.sortStudents();

        
        // show sorted students
        System.out.println();
        gradebook.displayStudents();

        
        scanner.close();
    }
}