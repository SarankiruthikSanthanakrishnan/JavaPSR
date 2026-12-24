package Day4;

import java.util.Scanner;

class Student{
    private String s_name;
    private int age;
    private String roll_no;
    private String department;


    //Constructor (Default)
    public Student(String s_name, int age, String roll_no, String department) {
        this.s_name = s_name;
        this.age = age;
        this.roll_no = roll_no;
        this.department = department;
    }

    //Setters and Getters
    public String getS_name() {
        return s_name;
    }

    public void setS_name(String s_name) {
        this.s_name = s_name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getRoll_no() {
        return roll_no;
    }

    public void setRoll_no(String roll_no) {
        this.roll_no = roll_no;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
        displayStudent();
    }

    //Methods
    public  void displayStudent(){
        System.out.println("==================");
        System.out.println("Name : "+s_name);
        System.out.println("Age : "+age);
        System.out.println("Roll No : "+roll_no);
        System.out.println("Department : "+department);
    }


}

public class BasicofFunction {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String name,rollno,department;
        int age;

        System.out.print("Enter the Name :");
        name=sc.nextLine();

        System.out.print("Enter the Age :");
        age=Integer.parseInt(sc.nextLine());

        System.out.print("Enter the Rollno :");
        rollno=sc.nextLine();

        System.out.print("Enter the Department :");
        department=sc.nextLine();

        Student s = new Student(name, age, rollno, department);

        System.out.print("1.Display Student \n2.Update Name \n3.Update Age \n4.Update Roll Number \n5.Update Department \n");
        System.out.println("Enter you Option : ");
        int choice = Integer.parseInt(sc.nextLine());
        switch (choice) {
            case 1:
                s.displayStudent();
                break;
            case 2:
                System.out.print("Enter you Name to Update : ");
                String u_name=sc.nextLine();
                s.setS_name(u_name);
                s.displayStudent();
                break;
            case 3:
                System.out.print("Enter you Age to Update : ");
                int u_age=Integer.parseInt(sc.nextLine());
                s.setAge(u_age);
                s.displayStudent();
                break;
            case 4:
                System.out.print("Enter you Rollno to Update : ");
                String u_rollno=sc.nextLine();
                s.setRoll_no(u_rollno);
                s.displayStudent();
                break;
            case 5:
                System.out.print("Enter you Department to Update : ");
                String u_department=sc.nextLine();
                s.setDepartment(u_department);
                s.displayStudent();
                break;
            default:
                System.out.print("Invalid Choice");
                break;
        }
        sc.close();


    }

}

