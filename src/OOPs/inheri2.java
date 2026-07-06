package OOPs;
class students {
    void shows (){
        System.out.println("Name : Himanshu kumar");
    }
}

class course extends students {
    void dis (){
        System.out.println("Course : B-tech CSE");
    }
}

class result extends course {
    void display (){
        System.out.println("Marks :" + 9.5 + " CGPA" );
    }
}
public class inheri2 {
    static void main() {
        students  s = new students();
        result st = new result();
        s.shows();
        st.dis();
        st.display();


    }
}
