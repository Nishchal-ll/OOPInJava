public class Car {
    static class vehicle{
        String name;
        public vehicle(String name){
            this.name=name;
        }
        public void show(){
            System.out.println("The vehicle is" + name);
        }
    }
    static class car extends vehicle{
        public car(String name){
            super(name);        //using super to call parent constructor
        }
        public void show(){
            System.out.println("The car is" + name);
        }
    }
    static class bike extends vehicle{
        public bike(String name){
            super(name);
        }
        public void show(){
            System.out.println("The bike is" + name);
        }
    }
    public static void main(String[] args) {
        vehicle v = new vehicle("yo vehicle");
       v.show();

       car c = new car("yo car");
       c.show();

       bike b = new bike("yo bike");
       b.show();
    }
}
