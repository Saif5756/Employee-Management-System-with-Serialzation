import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Employee_Manager em = new Employee_Manager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Employee\n2. Show All\n3. Exit2");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.println("Enter Department :");
                String Department = sc.next();
                System.out.print("Enter Salary: ");
                int salary = sc.nextInt();

                em.add(new Employee(id, name,Department, salary ));
                System.out.println("Saved.");
            } else if (choice == 2) {
                em.show();
            } else if (choice == 3) {
                break;
            }
        }
        sc.close();
    }
}