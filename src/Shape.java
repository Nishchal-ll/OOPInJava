public class Shape {
    int length;
    int width;
    int radius;

    Shape(int length, int width, int radius){
        this.length = length;
        this.width = width;
        this.radius = radius;
    }
        static class Rectangle extends Shape {
            Rectangle(int length, int width) {
                super(length, width, 0);
            }

            public void calculate() {
                System.out.println("Area of rectangle is "+length*width);
            }
        }
        static class Circle extends Shape {
            Circle(int radius) {
                super(0, 0, radius);
            }

            public void calculate() {
                System.out.println("Area of circle is "+radius * radius);
            }
        }

        public static void main(String[] args) {
Rectangle r1 = new Rectangle(5,3);
r1.calculate();
Circle c1 = new Circle(10);
c1.calculate();
        }
    }

