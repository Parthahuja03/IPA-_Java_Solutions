import java.util.ArrayList;
import java.util.Scanner;

public class IPA_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> ar = new ArrayList<>();

        for(int i=0;i<4;i++){
            int id= sc.nextInt();sc.nextLine();
            int pages= sc.nextInt();sc.nextLine();
            String title = sc.nextLine();
            String author = sc.nextLine();
            double price = sc.nextDouble();sc.nextLine();

            ar.add(new Book(id,pages,title,author,price));

        }
        ArrayList<Book> ans = findBookWithMaxPrice(ar);
        String b = sc.nextLine();

        ArrayList<Book> ans2 = searchBookByTitle(ar,b);
        for (Book a1: ans){
            System.out.println(a1.getId()+ " " + a1.getTitle());
        }
        for (Book a2: ans2){
            System.out.println(a2.getId());
            System.out.println(a2.getPages());
        }


    }
    public static ArrayList findBookWithMaxPrice(ArrayList<Book> ar){
        double  max=0;
        ArrayList<Book> al = new ArrayList<>();
        for(Book b: ar){
            if(b.getPrice()>max){
                max=b.getPrice();
            }
        }
        for (Book a: ar){
            if(a.getPrice()==max){
                al.add(a);
            }
        }
        return al;
    }
    public static ArrayList searchBookByTitle(ArrayList<Book> ar, String title){
        ArrayList<Book> al = new ArrayList<>();
        for(Book b : ar){
            if(b.getTitle().equalsIgnoreCase(title)){
                al.add(b);
            }
        }
        return al;
    }

}

class Book{
    private  int id;
    private int pages;
    private String title;
    private  String author;
    private double price;

    Book(int id, int pages,String title, String author, double price){
        this.id = id;
        this.title= title;
        this.author= author;
        this.pages=pages;
        this.price=price;
    }

    public double getPrice(){
        return price;
    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public int getPages() {
        return pages;
    }

}

