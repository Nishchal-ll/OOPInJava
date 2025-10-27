public class overload {

    static class Greeting {
        public void greet() {
            System.out.println("Hello!");
        }

        public void greet(String name) {
            System.out.println("Hello, " + name + "!");
        }
    }

    public static void main(String[] args) {
        Greeting obj = new Greeting();
        obj.greet();          // Calls greet() without parameters
        obj.greet("Nishchal"); // Calls greet(String name)
    }
}
