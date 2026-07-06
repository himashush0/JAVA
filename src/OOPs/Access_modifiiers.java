package OOPs;

 class student{
    String name;
    private int rollno = 24318120 ;
    protected double cgpa;

//    private void print(){
//        System.out.println(name + " " + rollno + " " + cgpa);
//    }
//
//    public void p (){
//       print(); //ye private ko access krne ke liye use krte hai  .
//    }

     void print(){
         System.out.println(name + " " + rollno + " " + cgpa);
     }
     int getrollno(){
         return rollno;         // getter
     }

     void setrollno(int x){
         rollno = x;            // setter
     }

}
public class Access_modifiiers {

    static void main() {
        student s = new student();
//        s.print();
        s.setrollno(24);
//        s.cgpa = 8.6;
//        s.name = "himanshu";

        s.print();

        student s1 = new student();
        s1.print();

    }
}
