
class PlacedStudent {

    int frn;
    String studentName;
    double distanceCovered;
    String companyName;
    String designation;

    PlacedStudent() {
        this.frn = 0;
        this.studentName = "Nothing";
        this.distanceCovered = 0.0;
        this.companyName = "Nothing";
        this.designation = "Nothing";
    }

    PlacedStudent(int frn, String studentName, double distanceCovered, String companyName, String designation) {
        this.frn = frn;
        this.studentName = studentName;
        this.distanceCovered = distanceCovered;
        this.companyName = companyName;
        this.designation = designation;
    }

    void display() {
        System.out.println(this.frn);
        System.out.println(this.studentName);
        System.out.println(this.distanceCovered);
        System.out.println(this.companyName);
        System.out.println(this.designation);
    }

    void setFrn(int frn) {
        this.frn = frn;
    }

    void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    void setDistanceCovered(double distanceCovered) {
        this.distanceCovered = distanceCovered;
    }

    void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    void setDesignation(String designation) {
        this.designation = designation;
    }

    int getFrn() {
        return frn;
    }

    String getStudentName() {
        return studentName;
    }

    double getDistanceCovered() {
        return distanceCovered;
    }

    String getCompanyName() {
        return companyName;
    }

    String getDesignation() {
        return designation;
    }

    public String toString() {
        return frn + " " + studentName + " " + distanceCovered + " " + companyName + " " + designation;
    }

}

class Problem_4 {

    public static void main(String[] args) {

        PlacedStudent ps1 = new PlacedStudent();
        ps1.display();

        PlacedStudent ps2 = new PlacedStudent(101, "Rahul", 12.5, "TCS", "Java Developer");
        ps2.display();

        ps1.setFrn(102);
        ps1.setStudentName("Amit");
        ps1.setDistanceCovered(15.5);
        ps1.setCompanyName("Infosys");
        ps1.setDesignation("Software Engineer");

        ps1.display();

        System.out.println("Using Getters:");

        System.out.println(ps1.getFrn());
        System.out.println(ps1.getStudentName());
        System.out.println(ps1.getDistanceCovered());
        System.out.println(ps1.getCompanyName());
        System.out.println(ps1.getDesignation());

        System.out.println("Using toString:");
        System.out.println(ps1.toString());

        System.out.println("Hashcode of ps1: " + ps1.hashCode());
        System.out.println("Hashcode of ps2: " + ps2.hashCode());

    }

}
