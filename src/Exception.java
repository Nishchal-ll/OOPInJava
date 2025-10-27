public class Exception {
    public static void main(String[] args) {
        int a=10;
        try {
            int b = a / 0;
        }
        catch (ArithmeticException e) {       //other 3 types of exceptions also
            System.out.println("Cant divide by zero");
        }
        finally {
            System.out.println("Error");
        }
    }
}
