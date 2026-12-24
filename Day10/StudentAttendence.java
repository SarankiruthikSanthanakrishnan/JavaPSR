package Day10;

class Attendence {
    private String studentName;
    private String rollNumber;
    private String dept;
    private Boolean isPresent;
    private static int totalStudents = 0;
    private static int presentStudents = 0;

    public Attendence() {
        this.studentName = "";
        this.rollNumber = "";
        this.dept = "";
        this.isPresent = false;
    }

    public Attendence(String studentName, String rollNumber, String dept, Boolean isPresent) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.dept = dept;
        if (isPresent) {
            presentStudents++;
        }
        this.isPresent = isPresent;
        totalStudents++;

    }

    void displayData() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + dept);
        System.out.println("Is Present: " + (isPresent ? "Yes" : "No"));
    }

    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
        System.out.println("Present Students: " + presentStudents);

    }
}

public class StudentAttendence {
    public static void main(String[] args) {
        Attendence student1 = new Attendence("John Doe", "12345", "Information Technology", true);
        Attendence student2 = new Attendence("Kumar", "12345", "Computer Science", false);
        Attendence student3 = new Attendence("Raja", "12345", "Computer Science", false);
        Attendence student4 = new Attendence("Ravi", "12345", "Agriculture", true);
        Attendence student5 = new Attendence("Roshini", "12345", "Bio-Tech", true);
        Attendence student6 = new Attendence("Santhiya", "12345", "Bio Med", false);
        Attendence student7 = new Attendence("Jaya", "12345", "Computer Science", false);
        Attendence[] students = { student1, student2, student3, student4, student5, student6, student7 };

        /*
         * Attendence max = students[0];
         * 
         * for (Attendence student : students) {
         * if (student.salary && student.totalStudents > max.totalStudents) {
         * max = student;
         * }
         * }
         */

        for (Attendence student : students) {
            student.displayData();
        }
        Attendence.displayTotalStudents();

    }

}
