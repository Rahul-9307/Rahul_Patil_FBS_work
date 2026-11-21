class Date{
	int day;
	int year;
	int month;
	String dow;
	
	Date(){
		this.day = 06;
		this.month = 07;
		this.year = 2004;
		this.dow = "Thuesday";
	}
	Date(int day,int month, int year, String dow){
		this.day=day;
		this.month= month;
		this.year=year;
		this.dow=dow;
	}
	
	int getDay() {
		return day;
	}
	void setDay(int day) {
		this.day = day;
	}
	int getYear() {
		return year;
	}
	void setYear(int year) {
		this.year = year;
	}
	int getMonth() {
		return month;
	}
	void setMonth(int month) {
		this.month = month;
	}
	String getDow() {
		return dow;
	}
	void setDow(String dow) {
		this.dow = dow;
	}
	void display() {
		System.out.println("Day is "+this.day);
		System.out.println("Month is "+this.month);
		System.out.println("Year is "+this.year);
		System.out.println("Dow is "+this.dow);
	}
}
class TestDate {
	public static void main(String[] args) {
		Date d1;
		d1 = new Date();
		d1.display();
		Date d2;
		d2 = new Date(3,3,2007,"Monday");
		d2.display();
		System.out.println("My name is rahul patil what is your name");
		System.out.println("this is my applicaiton of the system");
		
	}

}
