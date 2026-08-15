package ScoreManagement;

import java.util.Scanner;

public class main {
    static void main() {
        IO.println("Welcome to the Score Management System");
        ScoreManager manager = new ScoreManager();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            IO.println("1. Add student");
            IO.println("2. Delete student");
            IO.println("3. Display all students");
            IO.println("4. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    IO.println("Please enter your name ");
                    String name = sc.next();
                    IO.println("Enter your ID ");
                    int studentid = sc.nextInt();
                    IO.println("Enter your mathscore ");
                    double mathscore = sc.nextDouble();
                    IO.println("Enter your english score ");
                    double englishscore = sc.nextDouble();
                    IO.println("Enter your chineseScore");
                    double chineseScore = sc.nextDouble();
                    IO.println("Enter your physicsScore");
                    double physicsScore = sc.nextDouble();
                    IO.println("Enter your chemistryScore");
                    double chemistryScore = sc.nextDouble();
                    Student student = new Student(name, studentid, mathscore, chineseScore, englishscore, physicsScore, chemistryScore);
                    manager.addstudent(student);
                }
                case 2 -> {
                    IO.println("Enter the student ID to delete");
                    int studentID = sc.nextInt();
                    manager.deletestudent(studentID);
                }
                case 3 ->{
                    manager.displayAllStudents();
                }
                case 4 -> {
                    IO.println("Exiting the program...");
                    running = false;
                }
            }
        }
    }
}
