import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline here we start new line 

            switch (choice) {
                case 1: // here we Add Student 
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    students.add(new Student(id, name, marks));
                    System.out.println(" Student Added Successfully!");
                    break;

                case 2: // View Students
                    if (students.isEmpty()) {
                        System.out.println(" No Records Found!");
                    } else {
                        System.out.println("\n--- Student Records ---");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3: // Update Student
                    System.out.print("Enter ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.id == updateId) {
                            System.out.print("Enter New Name: ");
                            s.name = sc.nextLine();
                            System.out.print("Enter New Marks: ");
                            s.marks = sc.nextInt();
                            System.out.println(" Record Updated!");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println(" Student Not Found!");
                    }
                    break;

                case 4: // Delete Student
                    System.out.print("Enter ID to Delete: ");
                    int deleteId = sc.nextInt();
                    Student toRemove = null;
                    for (Student s : students) {
                        if (s.id == deleteId) {
                            toRemove = s;
                            break;
                        }
                    }
                    if (toRemove != null) {
                        students.remove(toRemove);
                        System.out.println(" Student Deleted!");
                    } else {
                        System.out.println(" Student Not Found!");
                    }
                    break;

                case 5: // Exit
                    System.out.println(" Exiting Program...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println(" Invalid Choice! Try Again.");
            }
        }
    }

}

