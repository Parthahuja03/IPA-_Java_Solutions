import java.util.*;

public class IPA_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Phone> ar =  new ArrayList<>();
        for (int i =0;i<4;i++){
            int id=sc.nextInt();sc.nextLine();
            String os = sc.nextLine();
            String brand = sc.nextLine();
            int price = sc.nextInt();sc.nextLine();

            ar.add(new Phone(id,os,brand,price));
        }
        String b = sc.nextLine();
        String o = sc.nextLine();
        int ans1=findPriceForGivenBrand(ar,b);
        if(ans1==0){
            System.out.println("The given Brand is not available");
        }
        else{
            System.out.println(ans1);
        }
        ArrayList<Phone> ans2 =getPhoneBasedOnOs(ar,o);
        for (Phone p : ans2){
            System.out.println(p.id);
        }
    }
    public static int findPriceForGivenBrand(ArrayList<Phone> ar, String brand){
        int sum =0;
        for(Phone p: ar){
            if(p.brand.equalsIgnoreCase(brand)){
                sum+=p.price;
            }
        }
        return sum;
    }
    public static ArrayList getPhoneBasedOnOs(ArrayList<Phone> ar, String os){
        ArrayList<Phone> ans= new ArrayList<>();
        for (Phone p:ar){
            if(p.os.equalsIgnoreCase(os) && p.price>=50000){
                ans.add(p);
            }
        }
        return ans;
    }

}
class Phone{
    int id;
    String os;
    String brand;
    int price;
    Phone(int id,String os,String brand,int price){
        this.id=id;
        this.os=os;
        this.brand=brand;
        this.price=price;
    }

}

