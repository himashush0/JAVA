package OOPs;

public class pass_by_method {
    public static class Student{   // class is a blueprint

        String name;
        int rollno;
        double cgpa;

        void print(){
            System.out.println(name + " " + rollno + " " + cgpa);
        }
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

//        change(s);

//        System.out.println(s.name + " " + s.rollno + " " + s.cgpa);
        s.print();
        s1.print();
        s2.print();

    }

//    static void change(Student x) {
//        x.name = "Vishal";
//    }
}
