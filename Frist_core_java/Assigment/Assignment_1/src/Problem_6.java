
class SalesManager {

    int id;
    String name;
    double salary;
    double incentive;
    int target;

    SalesManager() {
        this.id = 0;
        this.name = "Nothing";
        this.salary = 0.0;
        this.incentive = 0.0;
        this.target = 0;
    }

    SalesManager(int id, String name, double salary, double incentive, int target) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.incentive = incentive;
        this.target = target;
    }

    void display() {
        System.out.println(this.id);
        System.out.println(this.name);
        System.out.println(this.salary);
        System.out.println(this.incentive);
        System.out.println(this.target);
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

    void setIncentive(double incentive) {
        this.incentive = incentive;
    }

    void setTarget(int target) {
        this.target = target;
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

    double getIncentive() {
        return incentive;
    }

    int getTarget() {
        return target;
    }

    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nSalary: " + salary +
               "\nIncentive: " + incentive +
               "\nTarget: " + target;
    }

}

class Problem_6 {

    public static void main(String[] args) {

        SalesManager sm1 = new SalesManager();
        sm1.display();

        SalesManager sm2 = new SalesManager(101, "Rahul", 45000.0, 5000.0, 100);
        sm2.display();

        sm1.setId(102);
        sm1.setName("Amit");
        sm1.setSalary(50000.0);
        sm1.setIncentive(7000.0);
        sm1.setTarget(150);

        sm1.display();

        System.out.println("Using Getters:");

        System.out.println(sm1.getId());
        System.out.println(sm1.getName());
        System.out.println(sm1.getSalary());
        System.out.println(sm1.getIncentive());
        System.out.println(sm1.getTarget());

        System.out.println("Using toString:");
        System.out.println(sm1.toString());

        System.out.println("Hashcode of sm1: " + sm1.hashCode());
        System.out.println("Hashcode of sm2: " + sm2.hashCode());

    }

}
