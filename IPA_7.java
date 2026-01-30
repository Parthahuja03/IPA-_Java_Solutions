import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class IPA_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sim> ar = new ArrayList<>();
        for (int i =0;i<5;i++){
            int id = sc.nextInt(); sc.nextLine();
            String name=sc.nextLine();
            double balance= sc.nextDouble();sc.nextLine();
            double rate = sc.nextDouble();sc.nextLine();
            String circle=sc.nextLine();
            ar.add(new Sim(id,name,balance,rate,circle));
        }
        String a= sc.nextLine();
        String b = sc.nextLine();
        ArrayList<Sim> ans = transferCustomerCircle(ar,a,b);
        for (Sim s: ans){
            System.out.println(s.getId() + " " + s.getName() + " " + s.getCircle() + " " + s.getRatePerSecond());
        }


    }
    public static ArrayList transferCustomerCircle( ArrayList<Sim> ar, String circle, String circle2){
        ArrayList<Sim> a = new ArrayList<>();

        for(Sim s: ar){
            if(s.getCircle().equalsIgnoreCase(circle)){
                s.setCircle(circle2);
                a.add(s);
            }
        }

        Collections.sort(a,(c1,c2)->Double.compare(c2.getRatePerSecond(),c1.getRatePerSecond()));

        return a;

    }

}
class Sim{
    private int simId;
    private String customerName;
    private double balance;
    private double ratePerSecond;
    private String circle;

    Sim(int simId, String customerName, double balance, double ratePerSecond, String circle){
        this.simId=simId;
        this.customerName=customerName;
        this.balance=balance;
        this.ratePerSecond=ratePerSecond;
        this.circle=circle;
    }
    public  int getId(){
        return simId;
    }
    public String getName(){
        return customerName;
    }
    public double getBalance(){
        return balance;
    }
    public double getRatePerSecond(){
        return ratePerSecond;
    }
    public String getCircle(){
        return circle;
    }
    public void setCircle(String circle){
        this.circle=circle;
    }
}
