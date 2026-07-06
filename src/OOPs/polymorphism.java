package OOPs;

public class polymorphism {
    public static class dog{
        void speak(){
            System.out.println("bark");
        }
    }
    public static class cat{
        void speak(){
            System.out.println("meow");
        }
    }
    public static class lion{
        void speak(){
            System.out.println("roar");
        }
    }
    public static class human{
        void speak(){
            System.out.println("hello world");
        }
    }
    static void main() {
        dog d = new dog();
        cat c = new cat();
        lion l = new lion();
        human h = new human();

        d.speak();
        c.speak();
        l.speak();
        h.speak();

    }
}
