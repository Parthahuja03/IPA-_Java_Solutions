import java.util.ArrayList;
import java.util.Scanner;

public class IPA_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Player> ar = new ArrayList<>();
        for (int i =0;i<4;i++){
            int id=sc.nextInt();sc.nextLine();
            String skill = sc.nextLine();
            String level = sc.nextLine();
            int points = sc.nextInt();sc.nextLine();

            ar.add(new Player(id,skill,level,points));
        }
        String s = sc.nextLine();
        String l =sc.nextLine();

        int ans = findPointForGivenSkill(ar,s);

        ArrayList<Player> ans2= getPlayerBasedOnLevel(ar,l,s);
        System.out.println(ans);
        for (Player p : ans2){
            System.out.println(p.getId());
        }

    }
    public static int findPointForGivenSkill(ArrayList<Player> ar, String skill){
        int sum=0;
        for (Player p : ar){
            if(p.getSkill().equalsIgnoreCase(skill)){
                sum+=p.getPoints();
            }
        }
        return sum;
    }
    public  static ArrayList getPlayerBasedOnLevel(ArrayList<Player> ar, String level, String skill){
        ArrayList<Player> a= new ArrayList<>();
        for(Player p : ar){
            if(p.getSkill().equalsIgnoreCase(skill) && p.getLevel().equalsIgnoreCase(level)&& p.getPoints()>20){
                a.add(p);
            }
        }
        return a;
    }
}
class Player{
    int playerId;
    String skill;
    String level;
    int points;
    Player(int playerId, String skill, String level, int points ){
        this.playerId= playerId;
        this.skill = skill;
        this.level=level;
        this.points=points;
    }
    public int getPoints(){
        return points;
    }
    public String getSkill(){
        return skill;
    }
    public String getLevel(){
        return level;
    }
    public int getId(){
        return playerId;
    }

}
