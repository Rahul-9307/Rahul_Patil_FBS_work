class Student{
	int frn;
	String Name;
	int distanceCovered;
	
	
	 Student() {
		this.frn = 0;
		this.Name = "Default";
		this.distanceCovered = 0;

	}
	Student(int frn,int distanceCovered,String Name) {
		this.frn = frn;
		this.distanceCovered = distanceCovered;
		this.Name = Name;
	}
	void display() {
		System.out.println(this.frn);
		System.out.println(this.Name);
		System.out.println(this.distanceCovered);
	}
	
	void setfrn(int frn) {
		this.frn = frn;
	}
	void setName(String Name) {
		this.Name = Name;
	}
	
	void setDistanceCovered(int distanceCovered) {
		this.distanceCovered = distanceCovered;
	}
	
	int getfrn() {
		return frn;
	}
	String  getName() {
		return Name;
	}
	
	int getDistanceCovered() {
		return distanceCovered;
	}
	
	
	
}
class Problem_2 {

	public static void main(String[] args) {
		Student d1 = new Student();
		d1.display();


        Student d2 = new Student(2458,25,"Rahul");

        d2.display();

        d1.setfrn(152458);
        d1.setDistanceCovered(856);
        d1.setName("Ankush");
       
        d1.display();

        System.out.println("Using Getters:");

        System.out.println(d1.getfrn());
        System.out.println(d1.getName());
        System.out.println(d1.getDistanceCovered());

        System.out.println("Hashcode of d1: " + d1.hashCode());
        System.out.println("Hashcode of d2: " + d2.hashCode());
		
	}

}
