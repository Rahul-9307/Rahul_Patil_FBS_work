

class BankHolder{
	int acountNo;
	String acountName;
	static double intersetRate;
	static {
		intersetRate = 8.5;
	}
	
	BankHolder() {
		this.acountNo = 0;
		this.acountName = "Nothing";
	}
	
	
	 BankHolder(int acountNo, String acountName) {
		
		this.acountNo = acountNo;
		this.acountName = acountName;

	}
	int getAcountNo() {
		return acountNo;
	}
	void setAcountNo(int acountNo) {
		this.acountNo = acountNo;
	}
	String getAcountName() {
		return acountName;
	}
	void setAcountName(String acountName) {
		this.acountName = acountName;
	}
	static double getIntersetRate() {
		return intersetRate;
	}
	static void setIntersetRate(double ir) {
		intersetRate = ir;
	}
	
	void display() {
		System.out.println("Account Name :" +this.acountName);
		System.out.println("Account Number :" +this.acountNo);
		System.out.println("IntersetRate  :" +intersetRate);
		System.out.println();
	}
	
}


class BankCount {

	public static void main(String[] args) {
		
		BankHolder e1;
		e1 = new BankHolder();
		e1.display();
		BankHolder e2;
		e2 = new BankHolder(2558565,"Rahul Patil");
		e2.display();
		BankHolder e3;
		e3 = new BankHolder(547845,"ankush");
		e3.display();
		
		BankHolder.setIntersetRate(5.5);
		
		e1.display();
		e2.display();
		e3.display();

	}

}
