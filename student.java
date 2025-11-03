class Student { 
    int salary;
    String name;
    static String company = "jntua";

    void display() {
        System.out.println("Salary: " + salary + ", Name: " + name + ", Company: " + company);
    }

    public static void main(String[] args) {
        Student std = new Student();
        Student std1 = new Student();

        std.name = "Charan";
        std.salary = 10000;
        std.display();

        std1.name = "Ashok";
        std1.salary = 25000;
        std1.display();
    }
}
