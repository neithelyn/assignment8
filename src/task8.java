import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] list = new Employee[n];
        double sum = 0;

        for (int i = 0; i < n; i++) {
            list[i] = new Employee(sc.next(), sc.nextDouble());
            sum += list[i].salary;
        }

        double average = sum / n;

        for (Employee e : list) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
    }
}