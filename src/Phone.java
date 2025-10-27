public class Phone {
    static abstract class phone{
        abstract void model();
    }
    static class mobile extends phone{
        void model(){
            System.out.println("This is Mobile");
        }
    }
    static class iphone extends phone{
        void model(){
            System.out.println("This is iphone");
        }
    }
    public static void main(String[] args) {
        phone ph = new mobile();
        phone ph1 = new iphone();
        ph.model();
ph1.model();


    }
}
