package Day10;

class Student {
    String rollNo;
    String name;
    String dept;
    String Batch;

    public Student() {
        this.rollNo = "";
        this.name = "";
        this.dept = "";
        this.Batch = "";
    }

    public Student(String rollNo, String name, String dept, String batch) {
        this.rollNo = rollNo;
        this.name = name;
        this.dept = dept;
        Batch = batch;
    }

    void displayStudents() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
        System.out.println("Batch: " + Batch);

    }

    // void CountStudents(){

    // }

}

public class RecordStudent {
    public static void main(String[] args) {
        Student stu = new Student();
        Student saran = new Student("21AD094", "Saran", "AIDS", "2021");
        stu.displayStudents();
    }
}
