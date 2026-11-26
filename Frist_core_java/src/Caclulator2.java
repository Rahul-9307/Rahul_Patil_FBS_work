
class calucator{
	void add(int a, int b) {
		System.out.println(a+b);
		System.out.println("void add(int a, int b)");
	}
	void add(int a, double b) {
		System.out.println(a+b);
		System.out.println("void add(int a, double b)");
	}
	void add(double a, double b) {
		System.out.println(a+b);
		System.out.println("void add(double a, double b)");
	}
	void add(double a, int b) {
		System.out.println(a+b);
		System.out.println("void add(double a, int b)");
	}
	
}
class Multiple{
	void multi(int a, int b) {
		System.out.println(a*b);
		System.out.println("void add(int a, int b)");
	}
	void multi(int a, double b) {
		System.out.println(a*b);
		System.out.println("void add(int a, double b)");
	}
	void multi(double a, double b) {
		System.out.println(a*b);
		System.out.println("void add(double a, double b)");
	}
	void multi(double a, int b) {
		System.out.println(a*b);
		System.out.println("void add(double a, int b)");
	}
}
class Sub{
	void sub(int a, int b) {
		System.out.println(a-b);
		System.out.println("void add(int a, int b)");
	}
	void sub(int a, double b) {
		System.out.println(a-b);
		System.out.println("void add(int a, double b)");
	}
	void sub(double a, double b) {
		System.out.println(a-b);
		System.out.println("void add(double a, double b)");
	}
	void sub(double a, int b) {
		System.out.println(a-b);
		System.out.println("void add(double a, int b)");
	}
}

class Caclulator2 {
	public static void main(String[] args) {
		calucator v1;
		v1 = new calucator();
		v1.add(10, 10.5);
		v1.add(10.5, 5);
		Multiple v2;
		v2 = new Multiple();
		v2.multi(10.5, 5);
		Sub v3;
		v3 = new Sub();
		v3.sub(55, 5.5);
		
	}
	

}
