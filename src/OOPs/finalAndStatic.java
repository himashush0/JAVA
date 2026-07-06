package OOPs;
class cricket{
    final String country = "India";
    int run;
    String name;
    double avg;
}

public class finalAndStatic {
    static void main() {
        cricket c1 = new cricket();
        System.out.println(c1.country);
        cricket c2 = new cricket();
        System.out.println(c2.country);
    }
}
