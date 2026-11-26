abstract class Employee{
	int id;
	String name;
	double salary;
	Employee() {
		this.id = 0;
		this.name = "NA";
		this.salary = 0;
	}
	Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	int getId() {
		return id;
	}
	void setId(int id) {
		this.id = id;
	}
	String getName() {
		return name;
	}
	void setName(String name) {
		this.name = name;
	}
	double getSalary() {
		return salary;
	}
	void setSalary(double salary) {
		this.salary = salary;
	}
	abstract double calSalary() ;
	
	public String toString() {
		
		return "ID "+id + "\n name: "+name+"\n salay: " +salary;
	}
	void display() {
		System.out.println("ID: "+this.id);
		System.out.println("Name: "+this.name);
		System.out.println("Salary: "+this.salary);
	}
}
class HR extends Employee{
	double commission;

	HR() {
		super();
		this.commission = 0;
	}
	HR(int id, String name, double salary,double commission) {
		super(id,name,salary);
		this.commission = commission;
	}
	double getCommission() {
		return commission;
	}
	void setCommission(double commission) {
		this.commission = commission;
	}
	double calSalary() {
		return this.salary+this.commission;
	}
	
	public String toString() {
	
		return super.toString() + "\n comminsion "+ commission;
	}
	void display() {
		super.display();
		System.out.println("Commission: "+this.commission);
	}
}
class Admin extends Employee{
	double allowance;

	Admin() {
		super();
		this.allowance = 0;
	}
	Admin(int id, String name, double salary,double allowance) {
		super(id,name,salary);
		this.allowance = allowance;
	}
	double getAllowance() {
		return allowance;
	}
	void setAllowance(double allowance) {
		this.allowance = allowance;
	}
	double calSalary() {
		return this.salary+this.allowance;
	}
	void display() {
		super.display();
		System.out.println("Allowance: "+this.allowance);
	}	
}
class SalesManager extends Employee{
	int target;
	double incentive;
	SalesManager() {
		super();
		this.target = 0;
		this.incentive = 0;
	}
	
	SalesManager(int id, String name, double salary,int target, double incentive) {
		super(id,name,salary);
		this.target = target;
		this.incentive = incentive;
	}

	int getTarget() {
		return target;
	}

	void setTarget(int target) {
		this.target = target;
	}

	double getIncentive() {
		return incentive;
	}

	void setIncentive(double incentive) {
		this.incentive = incentive;
	}
	double calSalary() {
		return this.salary+this.incentive;
	}
	
	public String toString() {
		return "\n ID "+id + "\n name: "+name+"\n salay: " +salary+"\n target: "+target+"\n incentive: "+incentive;
	}
//	void display() {
//		super.display();
//		System.out.println("Target: "+this.target);
//		System.out.println("Incentive: "+this.incentive);
//	}
	
	
}

class TestEmploye {
	
	public static void main(String[] args) {
		Employee e1=new SalesManager(102,"Virat",23000,5,2000);
		Employee e2=new Admin(103,"Rohit",30000,2000);

		Employee e3=new HR(104,"Dhoni",35000,4000);
		allEmployee(e2);
	}

	static void allEmployee(Employee e2) {
		
			Admin s1 = (Admin)e2;
			System.out.println(s1.getAllowance());
//		}
//		if (e2 instanceof SalesManager) {
//			SalesManager s2 = (SalesManager)e2;
//			System.out.println(s2.getIncentive());
//		}
//		if (e2 instanceof HR) {
//			HR s3 = (HR)e2;
//			System.out.println(s3.getCommission());
//		}
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getSalary());
		
		
		
	}

	public static void main3(String[] args) {
		
		Employee e1;
		
		e1=new SalesManager(102,"Virat",23000,5,2000);
		System.out.println(e1); 
		
//		e1=new Admin(103,"Rohit",30000,2000);
//		System.out.println(e1.calSalary()); 
//		
		e1=new HR(104,"Dhoni",35000,4000);
		System.out.println(e1); 
	}

}






