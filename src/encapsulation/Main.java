package encapsulation;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setName("Rohan");
        emp.setAge(30);
        emp.setSalary(50000);

        System.out.println("Name: " + emp.getName());
        System.out.println("Age: " + emp.getAge());
        System.out.println("Salary: $" + emp.getSalary());
    }
}
