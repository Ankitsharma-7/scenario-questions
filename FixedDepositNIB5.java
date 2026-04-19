import java.util.Scanner;

class FixedDepositNIB5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = 'y';
        while (ch == 'y') {
            double P = sc.nextDouble();
            double rate = sc.nextDouble();
            int years = sc.nextInt();
            int months = years * 12;
            if (P<1000 && years<5 ){
                System.out.println("Invalid price or year");    
            }else{
                double monthlyRate = rate / 12 / 100;
                double A = P * Math.pow(1 + monthlyRate, months);
                double fee = A * 0.005;
                double finalAmount = A - fee;
                System.out.println("final amount = " + finalAmount);
                ch = sc.next().charAt(0);
            }
            
        }
    }
}