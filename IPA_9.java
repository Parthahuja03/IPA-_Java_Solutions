import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class IPA_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> e = new ArrayList<>();
        for (int i =0;i< 4;i++){
            int employeeId= sc.nextInt();sc.nextLine();
            String name = sc.nextLine();
            String branch = sc.nextLine();
            double rating = sc.nextDouble();sc.nextLine();
            boolean transport = sc.nextBoolean();sc.nextLine();

            e.add(new Employee(employeeId,name,branch,rating,transport));
        }
        String b = sc.nextLine();
        int ans = findCountOfEmployeeUsingCompTransport(e,b);
        System.out.println(ans);
        ArrayList<Employee> ans2 = findEwithSecondHighestRating(e);
        for (Employee ar : ans2){
            System.out.println(ar.getEmployeeId());
            System.out.println(ar.getName());
        }

    }
    public static int findCountOfEmployeeUsingCompTransport(ArrayList<Employee> ar,String b){
        int count =0;
        for(Employee e : ar){
            if(e.isTransport() && e.getBranch().equalsIgnoreCase(b)){
                count++;
            }
        }
        return count;
    }
    public static ArrayList findEwithSecondHighestRating(ArrayList<Employee> ar){
        Collections.sort(ar,(c1,c2)->Double.compare(c2.getRating(),c1.getRating()));
        int ans=0;
        ArrayList<Employee> e = new ArrayList<>();
        ArrayList<Employee> s = new ArrayList<>();


        for (Employee al : ar){
            if(!al.isTransport()) {
                e.add(al);
            }
        }
        double max = e.get(0).getRating();
        for (Employee al : e){
            if(al.getRating()<max) {
                s.add(al);
                break;
            }
        }


        return s;
    }
}

class Employee{
    private int employeeId;
    private String  name;
    private String branch;
    private double rating;
    private boolean transport;
    Employee(int employeeId,String name, String branch, double rating, boolean transport){
        this.employeeId=employeeId;
        this.name=name;
        this.branch=branch;
        this.rating=rating;
        this.transport=transport;
    }

    public String getName() {
        return name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public boolean isTransport() {
        return transport;

    }

    public double getRating() {
        return rating;
    }

    public String getBranch() {
        return branch;
    }
}
