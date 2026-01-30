import java.util.ArrayList;
import java.util.Scanner;

public class IPA_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> ar = new ArrayList<>();
        for (int i =0;i<4;i++){
            int rollno = sc.nextInt();sc.nextLine();
            String name = sc.nextLine();
            String branch = sc.nextLine();
            double score = sc.nextDouble();sc.nextLine();
            boolean dayScholar = sc.nextBoolean();sc.nextLine();

            ar.add(new Student(rollno,name,branch,score,dayScholar));
        }
        int ans = findCount(ar);
        System.out.println(ans);
        Student s = secondHighest(ar);
        System.out.println(s.getRollNo()+"#"+s.getName()+"#"+s.getScore());
    }

    public static int findCount(ArrayList<Student> ar){
        int count=0;
        for (Student st: ar){
            if (st.getScore()>80 && st.isDayScholar()){
                count++;
            }
        }
        return count;
    }

    public static Student secondHighest(ArrayList<Student> ar){
        ArrayList<Student> al = new ArrayList<>();
        for (Student s:ar){
            if (!s.isDayScholar()){
                al.add(s);
            }
        }
        if (al.size() < 2) {
            return null;
        }

        al.sort(((c1,c2)->Double.compare(c2.getScore(),c1.getScore())));
        return al.get(1);
    }
}
class Student{
    private int rollNo;
    private String name;
    private String branch;
    private double score;
    private boolean dayScholar;
    Student(int rollNo,String name,String branch,double score,boolean dayScholar){
        this.rollNo=rollNo;
        this.name=name;
        this.branch=branch;
        this.score=score;
        this.dayScholar=dayScholar;
    }
    public double getScore(){
        return score;
    }

    public boolean isDayScholar() {
        return dayScholar;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }
}
