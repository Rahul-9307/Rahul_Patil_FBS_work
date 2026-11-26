//4. Employee
//o id
//o name
//o salary

class Employee{
	int Id;
	String Name;
	int Salary;
	
	Employee(){
		this.Id = 0;
		this.Name = "Nothing";
		this.Salary = 0;
	}
	 Employee(int Id, String Name, int Salary) {
		this.Id = Id;
		this.Name = Name;
		this.Salary = Salary;
	}
	 void display() {
		 System.out.println(this.Id);
		 System.out.println(this.Name);
		 System.out.println(this.Salary);
	 }
	 void setId(int Id) {
		 this.Id = Id;
	 }
	 void setName(String  Name) {
		 this.Name = Name;
	 }
	 void setSalary(int Salary) {
		 this.Salary = Salary;
	 }
	 int getId() {
		 return Id;
	 }
	 String getNmae() {
		 return Name;
	 }
	 int getSalary() {
		 return Salary;
	 }
}
class Problem_3 {

	public static void main(String[] args) {
		Employee d1;
		d1 = new Employee();
		d1.display();
		
		
		
		
		 Employee d2 = new Employee(101,"Rahul",2078645);

	        d2.display();

	        d1.setId(15);
	        d1.setName("Rahul");
	        d1.setSalary(205526);

	        d1.display();

	        System.out.println("Using Getters:");

	        System.out.println(d1.getId());
	        System.out.println(d1.getNmae());
	        System.out.println(d1.getSalary());

	        System.out.println("Hashcode of d1: " + d1.hashCode());
	        System.out.println("Hashcode of d2: " + d2.hashCode());
	    }
		

	}


