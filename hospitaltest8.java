class Patient {
    String Name;
    int Age;
    int days;
    double rate;

    public Patient(String name, int age, int d, double r) {
        this.Name = name;
        this.Age = age;
        this.days = d;
        this.rate = r;
    }
    public double calculateTotalBill() {
        double total = (double) days * rate;
        
        if (days > 7) {
            double off = total * 0.1;
            return total - off;
        }
        
        return total;
    }
    public void displayDetails() {
        double finalBill = calculateTotalBill();
        System.out.println("Patient Name: " + Name);
        System.out.println("Age: " + Age);
        System.out.println("Stayed in hospital: " + days);
        System.out.println("Payement to be done: " + finalBill);
        System.out.println(""); 
    }
}
public class hospitaltest8 {
    public static void main(String[] args) {
        Patient pat1 = new Patient("Ram", 40, 10, 2000.0);
        Patient pat2 = new Patient("Hari", 20, 15, 3000.0);

        pat1.displayDetails();
        pat2.displayDetails();
    }
}