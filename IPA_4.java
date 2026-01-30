import java.util.ArrayList;
import java.util.Scanner;

public class IPA_4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<College> ar = new ArrayList<>();

        int n = sc.nextInt();
        for (int i =0;i<n;i++){
            int id = sc.nextInt();sc.nextLine();
            String name = sc.nextLine();
            int contact = sc.nextInt(); sc.nextLine();
            String address = sc.nextLine();
            int pin = sc.nextInt(); sc.nextLine();
            ar.add(new College(id,name,contact,address,pin));
        }
        String b = sc.nextLine();
        ArrayList<College> ans = findCollegeWithMaxPin(ar);

        for (College c: ans){
            System.out.println("id-"+c.getId());
            System.out.println("name-"+c.getName());
            System.out.println("contactNo-"+c.getContact());
            System.out.println("address-"+c.getaddress());
            System.out.println("pincode-"+c.getPinCode());
        }

        ArrayList<College> ans2 = searchCollegeByAddress(ar,b);
        for (College c: ans2){
            System.out.println("id-"+c.getId());
            System.out.println("name-"+c.getName());
            System.out.println("contactNo-"+c.getContact());
            System.out.println("address-"+c.getaddress());
            System.out.println("pincode-"+c.getPinCode());
        }

    }
    public static ArrayList findCollegeWithMaxPin(ArrayList<College>ar){
        int max=0;

        for (College a : ar){
            if (a.getPinCode()>max){
                max= a.getPinCode();
            }
        }
        ArrayList<College> c = new ArrayList<>();
        for (College as : ar){
            if (as.getPinCode()==max){
                c.add(as);
            }
        }
        return c;
    }

    public static ArrayList searchCollegeByAddress(ArrayList<College> ar,String add){
        ArrayList<College> c = new ArrayList<>();
        for (College cl : ar){
            if (cl.getaddress().equalsIgnoreCase(add)){
                c.add(cl);
            }
        }
        return c;
    }
}

class College{
    private int id;
    private String name;
    private int contact;
    private String address;
    private int pinCode;

    College(int id, String name, int contact, String address, int pinCode){
        this.id=id;
        this.name=name;
        this.contact=contact;
        this.address=address;
        this.pinCode=pinCode;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getPinCode() {
        return pinCode;
    }
    public String getaddress() {
        return address;
    }

    public int getContact() {
        return contact;
    }
}
