//
//class Employee {
//
//    // Data Members
//    int Id;
//    String Name;
//    int Salary;
//
//    // 1. Default Constructor
//    Employee() {
//        this.Id = 0;
//        this.Name = "Nothing";
//        this.Salary = 0;
//    }
//
//    // 2. Parameterized Constructor
//    Employee(int Id, String Name, int Salary) {
//        this.Id = Id;
//        this.Name = Name;
//        this.Salary = Salary;
//    }
//
//    // 3. Setter Methods
//    void setId(int Id) {
//        this.Id = Id;
//    }
//
//    void setName(String Name) {
//        this.Name = Name;
//    }
//
//    void setSalary(int Salary) {
//        this.Salary = Salary;
//    }
//
//    // 4. Getter Methods
//    int getId() {
//        return this.Id;
//    }
//
//    String getName() {
//        return this.Name;
//    }
//
//    int getSalary() {
//        return this.Salary;
//    }
//
//    // 5. Display Method
//    void display() {
//        System.out.println("Employee ID     : " + this.Id);
//        System.out.println("Employee Name   : " + this.Name);
//        System.out.println("Employee Salary : " + this.Salary);
//        System.out.println("--------------------------------");
//    }
//}
//
//// Main Class
//public class Array {
//
//    public static void main(String[] args) {
//
//        // Creating Employee Array
//        Employee[] arr = new Employee[3];
//
//        // Creating Employee Objects
//        arr[0] = new Employee(101, "Rahul", 2500);
//        arr[1] = new Employee(102, "Ankush", 4500);
//        arr[2] = new Employee(103, "Akash", 14500);
//
//        // Displaying Employee Details
//        for (int i = 0; i < arr.length; i++) {
//
//            arr[i].display();
//
//        }
//    }
//}
