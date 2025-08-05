import java.util.Scanner;

public class Employee {
    int id;
    String name;
    String department;
    TrainingModule trainingModule;


    public Employee() {
        this(0, "Unknown", "None");
    }

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;

        trainingModule = new TrainingModule("Java Basics", 10);
    }

    public void showDetails() {
        System.out.println("Employee Info:");
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + department);
    }


    public int calculateBonus(int base) {
        return base / 10;  //
    }

    public int calculateBonus(int base, int rating) {
        if (rating > 4) {
            return base / 5;
        } else if (rating > 2) {
            return base / 10;
        } else {
            return base / 20;
        }
    }


    public static boolean validateID(String id) {
        if (id.length() != 5) return false;
        for (char ch : id.toCharArray()) {
            if (!Character.isDigit(ch)) return false;
        }
        return true;
    }


    public static Employee readEmployeeDetails(Scanner sc) {
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        String idStr = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        boolean validID = validateID(idStr);
        int id = 0;
        if (validID) {
            id = Integer.parseInt(idStr);
        } else {
            System.out.println("Invalid Employee ID! It should be numeric and 5 digits long.");
            System.out.println("Proceeding with ID=0");
        }

        return new Employee(id, name, dept);
    }
}
