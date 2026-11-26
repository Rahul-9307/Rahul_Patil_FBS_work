
class Admin {

    int id;
    String name;
    double salary;
    double allowance;

    Admin() {
        this.id = 0;
        this.name = "Nothing";
        this.salary = 0.0;
        this.allowance = 0.0;
    }

    Admin(int id, String name, double salary, double allowance) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.allowance = allowance;
    }

    void display() {
        System.out.println(this.id);
        System.out.println(this.name);
        System.out.println(this.salary);
        System.out.println(this.allowance);
    }

    void setId(int id) {
        this.id = id;
    }

    void setName(String name) {
        this.name = name;
    }

    void setSalary(double salary) {
        this.salary = salary;
    }

    void setAllowance(double allowance) {
        this.allowance = allowance;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }

    double getAllowance() {
        return allowance;
    }

    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nSalary: " + salary +
               "\nAllowance: " + allowance;
    }

}

class Problem_7 {

    public static void main(String[] args) {

        Admin a1 = new Admin();
        a1.display();

        Admin a2 = new Admin(101, "Rahul", 40000.0, 5000.0);
        a2.display();

        a1.setId(102);
        a1.setName("Amit");
        a1.setSalary(45000.0);
        a1.setAllowance(6000.0);

        a1.display();

        System.out.println("Using Getters:");

        System.out.println(a1.getId());
        System.out.println(a1.getName());
        System.out.println(a1.getSalary());
        System.out.println(a1.getAllowance());

        System.out.println("Using toString:");
        System.out.println(a1.toString());

        System.out.println("Hashcode of a1: " + a1.hashCode());
        System.out.println("Hashcode of a2: " + a2.hashCode());

    }

}
