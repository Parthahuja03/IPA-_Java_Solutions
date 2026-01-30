import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class IPA_1 {
    public static void main(String[] args) {
        ArrayList<Course> cr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<4;i++){
            int courseId = sc.nextInt(); sc.nextLine();
            String courseName = sc.nextLine();
            String courseAdmin = sc.nextLine();
            int quiz = sc.nextInt(); sc.nextLine();
            int handson = sc.nextInt(); sc.nextLine();
            cr.add(new Course(courseId,courseName, courseAdmin, quiz, handson));
        }
        String b = sc.nextLine();
        int a = sc.nextInt();

        int ans =findAvgOfQuizByAdmin(cr,b);
        if (ans ==0){
            System.out.println("No Course found");
        }
        else {
        System.out.println(ans);
        }
        ArrayList<Course> cl = sortCourseByHandsOn(cr, a);
        if (cl == null) {
            System.out.println("No Course found with mentioned attribute");
        }
        else{
            for (Course c : cl) {
                System.out.println(c.getCourseName());
            }
        }

    }
    public static int findAvgOfQuizByAdmin(ArrayList<Course> cr, String b){
        int average =0;
        int sum =0;
        int count=0;
        for(Course c: cr){
            if(c.getCourseAdmin().equalsIgnoreCase(b)){
                sum+= c.getQuiz();
                count++;
            }
        }

        if(count==0){
            return 0;
        }
        else {
            average=sum/count;
            return average;
        }

    }
    public static ArrayList sortCourseByHandsOn(ArrayList<Course> cr, int a){
        ArrayList<Course> al = new ArrayList<>();

        for ( Course c: cr){
            if (c.getHandson()<a){
                al.add(c);
            }
        }
        if (al.isEmpty()) {
            return null;
        }
        al.sort((c1, c2) -> Integer.compare(c1.getHandson(), c2.getHandson()));

        return al;
    }
}
class Course{
    private int courseId;
    private String courseName;
    private String courseAdmin;
    private int  quiz;
    private int handson;
    Course(int courseId,String courseName,String courseAdmin,int quiz, int handson){
        this.courseId=courseId;
        this.courseName=courseName;
        this.courseAdmin=courseAdmin;
        this.quiz=quiz;
        this.handson= handson;
    }
    public int getCourseId(){return courseId;}

    public String getCourseName() {
        return courseName;
    }

    public String getCourseAdmin() {
        return courseAdmin;
    }
    public int getQuiz(){return quiz;}

    public int getHandson() {
        return handson;
    }
}
