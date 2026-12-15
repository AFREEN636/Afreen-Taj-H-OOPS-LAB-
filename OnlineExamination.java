
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN;
    String Name;
    Integer Marks;
    Result status;

    Student(String usn, String name, int marks) {
        USN = usn;
        Name = name;
        Marks = marks;
        
        if (Marks == -1) {
            status = Result.ABSENT;
        } else if (Marks >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void display() {
        int m = Marks;

        System.out.println("\nStudent Details");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + m);
        System.out.println("Result Status: " + status);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for absent): ");
        int marks = sc.nextInt();

        Student s = new Student(usn, name, marks);

        s.display();

        sc.close();
    }
}
