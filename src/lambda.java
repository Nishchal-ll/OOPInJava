import org.w3c.dom.ls.LSOutput;

interface Greeting{
    void greeting();
}
public class lambda {
    public static void main(String[] args) {
        Greeting g = () -> System.out.println("This is the use of lambda expression");
        g.greeting();
    }
}