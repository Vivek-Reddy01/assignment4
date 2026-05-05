package com.assignment4.problem01;
import java.util.Scanner;

public class EmployeePayrollSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter type (1-Employee, 2-Manager, 3-Developer): ");
            int type = sc.nextInt();
            sc.nextLine();

            switch (type) {
                case 1:
                    employees[i] = new Employee(name, salary);
                    break;
                case 2:
                    employees[i] = new Manager(name, salary);
                    break;
                case 3:
                    employees[i] = new Developer(name, salary);
                    break;
                default:
                    System.out.println("Invalid type. Default Employee created.");
                    employees[i] = new Employee(name, salary);
            }
        }
        System.out.println("\n--- Employee Details ---");
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}