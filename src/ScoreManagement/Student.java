package ScoreManagement;

public class Student {
    String name;
    int studentID;
    double mathScore;
    double chineseScore;
    double englishScore;
    double physicsScore;
    double chemistryScore;
    
    //空参构造
    public Student() {
    }
    //有参构造
    public Student(String name, int studentID, double mathScore, double chineseScore, double englishScore, double physicsScore, double chemistryScore) {
        this.name = name;
        this.studentID = studentID;
        this.mathScore = mathScore;
        this.chineseScore = chineseScore;
        this.englishScore = englishScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }
    
    //get方法
    public String getName() {
        return name;
    }
    public int getStudentID() {
        return studentID;
    }
    public double getMathScore() {
        return mathScore;
    }
    public double getChineseScore() {
        return chineseScore;
    }
    public double getEnglishScore() {
        return englishScore;
    }
    public double getPhysicsScore() {
        return physicsScore;
    }
    public double getChemistryScore() {
        return chemistryScore;
    }
    public double getAverageScore() {
        return calculateAverageScore();
    }
    //set方法
    public void setName(String name) {
        this.name = name;
    }
    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
    public void setMathScore(double mathScore) {
        this.mathScore = mathScore;
    }
    public void setChineseScore(double chineseScore) {
        this.chineseScore = chineseScore;
    }
    public void setEnglishScore(double englishScore) {
        this.englishScore = englishScore;
    }
    public void setPhysicsScore(double physicsScore) {
        this.physicsScore = physicsScore;
    }
    public void setChemistryScore(double chemistryScore) {
        this.chemistryScore = chemistryScore;
    }
    
    //计算平均分
    public double calculateAverageScore() {
        return (mathScore + chineseScore + englishScore + physicsScore + chemistryScore) / 5;
    }
    //计算总分
    public double calculateTotalScore() {
        return mathScore + chineseScore + englishScore + physicsScore + chemistryScore;
    }
    //求最高分
    public double findHighestScore() {
        double highestScore = mathScore;
        if (chineseScore > highestScore) {
            highestScore = chineseScore;
        }
        if (englishScore > highestScore) {
            highestScore = englishScore;
        }
        if (physicsScore > highestScore) {
            highestScore = physicsScore;
        }
        if (chemistryScore > highestScore) {
            highestScore = chemistryScore;
        }
        return highestScore;
    }
    //求最低分
    public double findLowestScore() {
        double lowestScore = mathScore;
        if (chineseScore < lowestScore) {
            lowestScore = chineseScore;
        }
        if (englishScore < lowestScore) {
            lowestScore = englishScore;
        }
        if (physicsScore < lowestScore) {
            lowestScore = physicsScore;
        }
        if (chemistryScore < lowestScore) {
            lowestScore = chemistryScore;
        }
        return lowestScore;
    }
    //展示成绩
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentID);
        System.out.println("Math Score: " + mathScore);
        System.out.println("Chinese Score: " + chineseScore);
        System.out.println("English Score: " + englishScore);
        System.out.println("Physics Score: " + physicsScore);
        System.out.println("Chemistry Score: " + chemistryScore);
        System.out.println("Average Score: " + getAverageScore());
        System.out.println("Total Score: " + calculateTotalScore());
        System.out.println("Highest Score: " + findHighestScore());
        System.out.println("Lowest Score: " + findLowestScore());
    }
}
