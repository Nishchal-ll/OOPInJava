public class Student {
    static class Students{
        String name;
        int marks;

        public Students(String name, int marks){
            this.name=name;
            this.marks=marks;
        }
        public void show(){
            System.out.println("Student name is "+name+" and marks is "+marks);
        }
    }
    public static void main(String[] args) {
        Students s1 = new Students("Alex",5);
        s1.show();
    }
}
