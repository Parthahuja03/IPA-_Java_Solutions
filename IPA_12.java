import java.util.ArrayList;
import java.util.Scanner;

public class IPA_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<AutoCar> ar = new ArrayList<>();

        for (int i =0;i<4;i++){
            int id = sc.nextInt();sc.nextLine();
            String brand= sc.nextLine();
            int testConduct = sc.nextInt();sc.nextLine();
            int testPass = sc.nextInt();sc.nextLine();
            String env = sc.nextLine();

            ar.add(new AutoCar(id,brand,testConduct,testPass,env));
        }
        String env = sc.nextLine();
        String brand= sc.nextLine();
        int ans = findTestPasssedByEnv(ar,env);
        String ans2= updateCarGrade(ar,brand);
        System.out.println(ans);
        System.out.println(ans2);
    }

    public static int findTestPasssedByEnv(ArrayList<AutoCar> ar, String env){
        int sum=0;
        for(AutoCar a:ar){
            if(a.getEnv().equalsIgnoreCase(env)){
                sum+=a.getTestPassed();
            }
        }
        return sum;
    }
    public static String updateCarGrade(ArrayList<AutoCar> ar, String brand){
        int rating =0;
        String ans = null;
        for (AutoCar a : ar){
            if (a.getBrand().equalsIgnoreCase(brand)){
                rating=(a.getTestPassed()*100)/a.getTestConducted();
                if(rating>=80){
                    ans=a.getBrand()+"::"+"A1";
                }
                else {
                    ans=a.getBrand()+"::"+"B2";
                }
            }
        }
        return ans;
    }

}
class AutoCar{
    int id;
    String brand;
    int testConducted;
    int testPassed;
    String env;
    AutoCar(int id, String brand, int testConducted, int testPassed, String env){
        this.env=env;
        this.id=id;
        this.brand=brand;
        this.testConducted=testConducted;
        this.testPassed=testPassed;
    }

    public String getBrand(){
        return brand;
    }

    public int getId() {
        return id;
    }

    public int getTestConducted() {
        return testConducted;
    }

    public int getTestPassed() {
        return testPassed;
    }

    public String getEnv() {
        return env;
    }
}

