import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {

    String name;
    int marks;

    // Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

// Main class
public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Highest Score");
            System.out.println("4. Show Lowest Score");
            System.out.println("5. Show Average Score");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    int marks = sc.nextInt();

                    students.add(new Student(name, marks));

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {

                        System.out.println("No student records found.");

                    } else {

                        System.out.println("\n----- STUDENT REPORT -----");

                        for (Student s : students) {

                            System.out.println(
                                    "Name: " + s.name +
                                            " | Marks: " + s.marks
                            );
                        }
                    }

                    break;

                case 3:

                    if (students.isEmpty()) {

                        System.out.println("No data available.");

                    } else {

                        Student highest = students.get(0);

                        for (Student s : students) {

                            if (s.marks > highest.marks) {
                                highest = s;
                            }
                        }

                        System.out.println("\nHighest Score");
                        System.out.println("Name  : " + highest.name);
                        System.out.println("Marks : " + highest.marks);
                    }

                    break;

                case 4:

                    if (students.isEmpty()) {

                        System.out.println("No data available.");

                    } else {

                        Student lowest = students.get(0);

                        for (Student s : students) {

                            if (s.marks < lowest.marks) {
                                lowest = s;
                            }
                        }

                        System.out.println("\nLowest Score");
                        System.out.println("Name  : " + lowest.name);
                        System.out.println("Marks : " + lowest.marks);
                    }

                    break;

                case 5:

                    if (students.isEmpty()) {

                        System.out.println("No data available.");

                    } else {

                        int total = 0;

                        for (Student s : students) {

                            total = total + s.marks;
                        }

                        double average = (double) total / students.size();

                        System.out.println("\nAverage Score: " + average);
                    }

                    break;

                case 6:

                    System.out.println("Program Closed.");
                    break;

                default:

                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}