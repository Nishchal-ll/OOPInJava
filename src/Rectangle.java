public class Rectangle {

static class Rectanglee{
    public  int width;
    public int height;
    public Rectanglee(int width, int height){
        this.width = width;
        this.height = height;
    }
    public void calculate(){
        int area = width * height;
        System.out.println("Area of rectangle is: " + area);
    }
}
    public static void main(String[] args) {
Rectanglee r1 = new Rectanglee(5,3);
r1.calculate();
    }
}