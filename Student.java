public class Student {
    private String name;
    private int rollNo;
    private double cgpa;

    public Student(String name, int rollNo, double cgpa) {
        this.name = name;
        this.rollNo = rollNo;
        this.cgpa = cgpa;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + " | Roll: " + rollNo + " | CGPA: " + cgpa);
    }
}