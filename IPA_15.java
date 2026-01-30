import java.util.ArrayList;
import java.util.Scanner;

public class IPA_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<NV> ar = new ArrayList<>();
        for (int i=0;i<4;i++){
            int id = sc.nextInt();sc.nextLine();
            String name=sc.nextLine();
            int vp=sc.nextInt();sc.nextLine();
            int vc=sc.nextInt();sc.nextLine();
            String pur=sc.nextLine();

            ar.add(new NV(id,name,vp,vc,pur));
        }
        int a = sc.nextInt();sc.nextLine();
        String b = sc.nextLine();
        int ans =func1(ar,a);
        ArrayList<NV> ans2 = func2(ar,b);
        System.out.println(ans);
        for (NV n : ans2){

            if((n.vc*100)/n.vp==100){
                System.out.println(n.name+"%"+"Star");
            }
            else if((n.vc*100)/n.vp>= 80 && (n.vc*100)/n.vp<= 99){
                System.out.println(n.name+"%"+"Leader");
            }
            else if((n.vc*100)/n.vp>= 55 && (n.vc*100)/n.vp<= 79){
                System.out.println(n.name+"%"+"Inspirer");
            }
            else{
                System.out.println(n.name+"%"+"Striver");
            }
        }

    }
    public static int func1(ArrayList<NV> ar, int percentage){
        ArrayList<Integer> a = new ArrayList<>();
        int avg=0;
        for (NV n : ar){
            avg=(n.vc*100)/n.vp;
            if(avg>=percentage){
                a.add(n.vc);
            }
        }
        int sum=0;
        for (int i:a){
            sum+=i;
        }

        return sum/a.size();
    }
    public static ArrayList func2(ArrayList<NV> ar, String p){

        ArrayList<NV> a1= new ArrayList<>();

        for(NV a:ar){

            if (a.getPurpose().equals(p)){
                a1.add(a);

            }
        }

        return a1;
    }
}
class NV{
    int id;
    String name;
    int vp;
    int vc;
    String purpose;
    NV(int id,String name, int vp,int vc,String purpose){
        this.id=id;
        this.name=name;
        this.vp=vp;
        this.vc=vc;
        this.purpose=purpose;
    }

    public String getPurpose(){
        return purpose;
    }

}