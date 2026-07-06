package OOPs;

public class User_define_datatype {
    public static class Student{   // class is a blueprint

        String name;
        int rollno;
        double cgpa;
    }
    static void main() {
        Student s = new Student(); //s , s1 , s2 is a object.
        s.name = "himanshu";
        s.rollno = 24318120;
        s.cgpa = 9.04;

        Student s1 = new Student();
        s1.name = "Nitish";
        s1.rollno = 24318122;
        s1.cgpa = 9.04;

        Student s2 = new Student();
        s2.name = "Pintu";
        s2.rollno = 24318123;
        s2.cgpa = 9.04;

        System.out.println(s.name + " " + s.rollno + " " + s.cgpa);
    }
}
