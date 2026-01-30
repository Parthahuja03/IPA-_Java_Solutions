import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class IPA_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Medicine> m = new ArrayList<>();
        for(int i=0;i<4;i++){
            String name= sc.nextLine();
            String batch =sc.nextLine();
            String disease=sc.nextLine();
            int price = sc.nextInt();sc.nextLine();

            m.add(new Medicine(name,batch,disease,price));
        }
        String b = sc.nextLine();
        ArrayList<Integer> ans= getPriceByDisease(m,b);
        for (int i =0;i<ans.size();i++){
            System.out.println(ans.get(i));
        }
    }
    public static ArrayList<Integer> getPriceByDisease(ArrayList<Medicine> ar, String disease){
        ArrayList<Integer> price = new ArrayList<>();
        for (Medicine m: ar){
            if(m.getDisease().equalsIgnoreCase(disease)){
                price.add(m.getPrice());
            }
        }
        Collections.sort(price);
        return price;
    }
}
class Medicine{
    String name;
    String batch;
    String disease;
    int price;
    Medicine(String name, String batch, String disease, int price ){
        this.name=name;
        this.batch=batch;
        this.disease=disease;
        this.price=price;
    }
    public int getPrice(){
        return price;
    }
    public String getDisease(){
        return disease;
    }


}
