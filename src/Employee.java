public class Employee {
    static class employee {
        int salary;

        public employee(int salary) {
            this.salary = salary;            //this keyword
        }

        public void show() {
            System.out.println("The salary is" + salary);
        }
    }

    static class manager extends employee {
        public manager(int salary) {
            super(salary);            // calling the parent constructor using super
        }

    }

    public static void main(String[] args) {
        employee e1 = new employee(50);
        e1.show();

        manager m1 = new manager(150);
        m1.show();
    }
}
