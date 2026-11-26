

class Date {

    int day;
    int month;
    int year;
    String dow;

    Date() {
        this.day = 0;
        this.month = 0;
        this.year = 0;
        this.dow = "Nothing";
    }

    Date(int day, int month, int year, String dow) {
        this.day = day;
        this.month = month;
        this.year = year;
        this.dow = dow;
    }

    void display() {
        System.out.println(this.day);
        System.out.println(this.year);
        System.out.println(this.month);
        System.out.println(this.dow);
    }

    void setDay(int day) {
        this.day = day;
    }

    void setMonth(int month) {
        this.month = month;
    }

    void setYear(int year) {
        this.year = year;
    }

    void setDow(String dow) {
        this.dow = dow;
    }

    int getDay() {
        return day;
    }

    int getMonth() {
        return month;
    }

    int getYear() {
        return year;
    }

    String getDow() {
        return dow;
    }
}

class Problem_1 {

    public static void main(String[] args) {

        Date d1 = new Date();

        d1.display();

        Date d2 = new Date(6, 7, 2004, "Tuesday");

        d2.display();

        d1.setDay(15);
        d1.setMonth(8);
        d1.setYear(2026);
        d1.setDow("Saturday");

        d1.display();

        System.out.println("Using Getters:");

        System.out.println(d1.getDay());
        System.out.println(d1.getMonth());
        System.out.println(d1.getYear());
        System.out.println(d1.getDow());

        System.out.println("Hashcode of d1: " + d1.hashCode());
        System.out.println("Hashcode of d2: " + d2.hashCode());
    }
}
