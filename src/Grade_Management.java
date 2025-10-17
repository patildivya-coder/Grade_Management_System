import java.util.Scanner;

public class Grade_Management {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Grade Management System =====");
        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();
        String[] names = new String[numStudents];
        int[] marks = new int[numStudents];
        char[] grades = new char[numStudents];
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter details for student " + (i + 1) + ":");
            System.out.print("Name: ");
            names[i] = sc.next();
            System.out.print("Marks (out of 100): ");
            marks[i] = sc.nextInt();
            if (marks[i] >= 90)
                grades[i] = 'A';
            else if (marks[i] >= 75)
                grades[i] = 'B';
            else if (marks[i] >= 60)
                grades[i] = 'C';
            else if (marks[i] >= 45)
                grades[i] = 'D';
            else
                grades[i] = 'F';
        }

        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        double average = (double) total / numStudents;

        System.out.println("\n===== Student Grades =====");
        System.out.println("Name\tMarks\tGrade");
        for (int i = 0; i < numStudents; i++) {
            System.out.println(names[i] + "\t" + marks[i] + "\t" + grades[i]);
        }

        System.out.println("\nClass Average: " + average);

        if (average >= 90)
            System.out.println("Overall Performance: Excellent ");
        else if (average >= 75)
            System.out.println("Overall Performance: Good ");
        else if (average >= 60)
            System.out.println("Overall Performance: Average ");
        else if (average >= 45)
            System.out.println("Overall Performance: Needs Improvement ");
        else
            System.out.println("Overall Performance: Poor ");

        sc.close();
    }
}
