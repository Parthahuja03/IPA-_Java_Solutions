import java.util.ArrayList;
import java.util.Scanner;

public class IPA_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Movie> m = new ArrayList<>();

        for (int i =0;i<4;i++){
            String name = sc.nextLine();
            String company = sc.nextLine();
            String genre = sc.nextLine();
            int budget = sc.nextInt();sc.nextLine();

            m.add(new Movie(name,company,genre,budget));
        }
        String b = sc.nextLine();
        ArrayList<Movie> ans= getMovieByGenre(m,b);
        for (Movie a:ans){
            if(a.getBudget()>80000000){
                System.out.println("High Budget Movie");
            }
            else {
                System.out.println("Low Budget Movie");
            }
        }
    }
    public static ArrayList getMovieByGenre(ArrayList<Movie> m,String sGenre){
        ArrayList<Movie> e = new ArrayList<>();
        for (Movie ar:m){
            if (ar.getGenre().equalsIgnoreCase(sGenre) ){
                e.add(ar);
            }
        }
        return e;
    }
}
class Movie{
    String name;
    String company;
    String genre;
    int budget;
    Movie(String name, String company, String genre, int budget){
        this.name = name;
        this.company= company;
        this.budget=budget;
        this.genre=genre;
    }
    public String getName(){
        return name;
    }
    public String getCompany(){
        return company;
    }
    public String getGenre(){
        return genre;
    }
    public int getBudget(){
        return budget;
    }
}
