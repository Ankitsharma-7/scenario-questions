class Person {
    String name;
    double monthlyP;
    static String collegeName = "Herald";

    public Person(String name, double pay) {
        this.name = name;
        this.monthlyP = pay;
    }
    public double calculateAnnualSalary() {
        return monthlyP * 12;
    }
}
class Teacher extends Person {
    String sub; 
    double Bonus;
    public Teacher(String n, double p, String s, double b) {
        super(n, p);
        this.sub = s;
        this.Bonus = b;
    }
    @Override
    public double calculateAnnualSalary() {
        double baseAnnual = super.calculateAnnualSalary();
        return baseAnnual + Bonus;
    }
}
class Staff extends Person {
    int hrs;
    double rate;
    public Staff(String n, int h, double r) {
        super(n, 0); 
        this.hrs = h;
        this.rate = r;
    } 
    public double calculateSalary() {
        double result = (double) hrs * rate;
        return result;
    }
}
public class schoolApp9 {
    public static void main(String[] args) {
        
        Teacher t = new Teacher("arya karki", 35000.0, "Python", 5000.0);
        System.out.println("Teacher Salary: " + t.calculateAnnualSalary());

        Staff s = new Staff("Ankit", 25000, 15.5);
        System.out.println("Staff Salary: " + s.calculateSalary());

        System.out.println("College Name: " + Person.collegeName);
    }
}