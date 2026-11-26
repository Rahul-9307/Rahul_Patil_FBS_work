
class HR {

    int id;
    String name;
    double salary;
    double commission;

    HR() {
        this.id = 0;
        this.name = "Nothing";
        this.salary = 0.0;
        this.commission = 0.0;
    }

    HR(int id, String name, double salary, double commission) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.commission = commission;
    }

    void display() {
        System.out.println(this.id);
        System.out.println(this.name);
        System.out.println(this.salary);
        System.out.println(this.commission);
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

    void setCommission(double commission) {
        this.commission = commission;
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

    double getCommission() {
        return commission;
    }

    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nSalary: " + salary +
               "\nCommission: " + commission;
    }

}

class Problem_5 {

    public static void main(String[] args) {

        HR h1 = new HR();
        h1.display();

        HR h2 = new HR(101, "Rahul", 35000.0, 5000.0);
        h2.display();

        h1.setId(102);
        h1.setName("Amit");
        h1.setSalary(40000.0);
        h1.setCommission(6000.0);

        h1.display();

        System.out.println("Using Getters:");

        System.out.println(h1.getId());
        System.out.println(h1.getName());
        System.out.println(h1.getSalary());
        System.out.println(h1.getCommission());

        System.out.println("Using toString:");
        System.out.println(h1.toString());

        System.out.println("Hashcode of h1: " + h1.hashCode());
        System.out.println("Hashcode of h2: " + h2.hashCode());

    }

}
