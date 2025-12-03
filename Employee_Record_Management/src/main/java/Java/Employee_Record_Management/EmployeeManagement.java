package Java.Employee_Record_Management;
import java.util.*;

public class EmployeeManagement {
    private List<Employee> employeeList = new ArrayList<>();
    private Set<Integer> employeeIds = new HashSet<>();
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    // Add Employee Details
    public boolean addEmployee(Employee emp) {
        if (employeeIds.contains(emp.getId())) {
            System.out.println("Employee ID already exists!");
            return false;
        }

        employeeList.add(emp);
        employeeIds.add(emp.getId());
        employeeMap.put(emp.getId(), emp);

        System.out.println("Employee added successfully!");
        return true;
    }

    // Update Employee Details
    public boolean updateEmployee(int id, String name, String dept, double salary) {
        Employee emp = employeeMap.get(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return false;
        }

        emp.setName(name);
        emp.setDepartment(dept);
        emp.setSalary(salary);

        System.out.println("Updated successfully!");
        return true;
    }

    // Delete Employee Details
    public boolean deleteEmployee(int id) {
        Employee emp = employeeMap.remove(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return false;
        }

        employeeList.remove(emp);
        employeeIds.remove(id);

        System.out.println("Deleted successfully!");
        return true;
    }

    // Display All Employees
    public void displayEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        employeeList.forEach(System.out::println);
    }
    
    // Search Employee by ID
    public void searchEmployee(int id) {
        Employee emp = employeeMap.get(id);

        if (emp == null) {
            System.out.println("Employee not found!");
        } else {
            System.out.println("Employee Found: " + emp);
        }
    }

    // Main Runner
    public static void main(String[] args) {
        EmployeeManagement system = new EmployeeManagement();
        
        system.addEmployee(new Employee(101, "Mani", "IT", 45000));
        system.addEmployee(new Employee(102, "Vijay", "HR", 40000));
        system.addEmployee(new Employee(103, "Stee", "SDE", 78000));
        system.addEmployee(new Employee(104, "Siva", "Java", 34000));
        system.addEmployee(new Employee(105, "Aarthi", "Web Developer", 33000));
        system.addEmployee(new Employee(106, "Ram", "UI/UX", 26000));
        system.addEmployee(new Employee(107, "Meena", "MERN", 83000));
        system.addEmployee(new Employee(108, "Sangeetha", "Softeware", 53000));
        system.addEmployee(new Employee(109, "Abi", "Technical HR", 32000));
        system.addEmployee(new Employee(110, "Gokul", "AI", 78000));
        
        System.out.println("------------------------------------------------");
        system.displayEmployees();
        System.out.println("------------------------------------------------");

        system.updateEmployee(102, "Jeson Vijay", "HR", 50000);
        system.searchEmployee(102);
        System.out.println("------------------------------------------------");
        system.deleteEmployee(102);
        System.out.println("------------------------------------------------");
        system.displayEmployees();
    }
}