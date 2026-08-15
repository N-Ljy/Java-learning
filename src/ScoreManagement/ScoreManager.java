package ScoreManagement;

import java.util.ArrayList;

public class ScoreManager {
    private ArrayList<Student>studentList=new ArrayList<>();

    public void addstudent(Student student){
        studentList.add(student);
        IO.println("student add successful");
    }

    public void deletestudent(int studentID){
            for (int i = 0; i < studentList.size(); i++) {
                if (studentID == studentList.get(i).getStudentID()) {
                    studentList.remove(i);
                    IO.println("student delete successful");
                    return;
                }
            }
            IO.println("student not found");
    }

    public void displayAllStudents(){
        for (int i = 0; i < studentList.size(); i++) {
            studentList.get(i).displayInfo();
        }
    }


}
