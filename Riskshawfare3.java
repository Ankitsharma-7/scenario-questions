import java.util.Scanner;
public class Riskshawfare3{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        
        System.out.println("enter distance:");
        
        double distance= in.nextDouble();
        
        System.out.println("enter wating time:");
        
        int time= in.nextInt();
        double basefare=50.0;
        double rate=40.0;
        double WaitRate=2.0;
        double totalFare = basefare + (distance * rate) + (time * WaitRate);
        
        System.out.println("your fare is:"+ totalFare);  
        
    }
}