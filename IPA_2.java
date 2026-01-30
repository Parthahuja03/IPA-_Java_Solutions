import java.util.ArrayList;
import java.util.Scanner;

public class IPA_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Footwear> ar= new ArrayList<>();
        for(int i=0;i<5;i++){
            int id = sc.nextInt();sc.nextLine();
            String name = sc.nextLine();
            String type = sc.nextLine();
            int price = sc.nextInt();sc.nextLine();
            ar.add(new Footwear(id,name,type, price));
        }
        String type = sc.nextLine();
        String name = sc.nextLine();
        int ans =getCountByType(ar,type);
        System.out.println(ans);

        Footwear second = getSecondHighestPriceByBrand(ar,name);
        if(second!=null){
            System.out.println(second.getId());
            System.out.println(second.getFootwearName());
            System.out.println(second.getPrice());
        }



    }

    public static int getCountByType(ArrayList<Footwear> al, String foowearType){
        int count =0;
        for (Footwear ar : al){
            if (ar.getType().equalsIgnoreCase(foowearType)){
                count++;
            }
        }
        return count;
    }

    public static Footwear getSecondHighestPriceByBrand(ArrayList<Footwear> al, String name){
        ArrayList<Footwear> ft = new ArrayList<>();
        for (Footwear f : al){
            if (f.getFootwearName().equalsIgnoreCase(name)){
                ft.add(f);
            }
        }
        if (ft.size()<2){
            return null;
        }
        else {
            ft.sort((f1,f2)->Integer.compare(f1.getPrice(), f2.getPrice()));
        }
        return ft.get(1);
    }
}
class Footwear{
    private int footwearId;
    private String footwearName;
    private String footwearType;
    private int price;

    Footwear(int footwearId,String footwearName,String footwearType,int price ){
        this.footwearId= footwearId;
        this.footwearName=footwearName;
        this.footwearType=footwearType;
        this.price=price;
    }
    public  String getType(){
        return footwearType;
    }
    public int getPrice(){
        return price;
    }
    public int getId(){
        return footwearId;
    }
    public String getFootwearName(){
        return footwearName;
    }
}