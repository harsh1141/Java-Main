import java.util.Scanner;
public class datatypes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter radius r=");
       // int r=sc.nextInt();
       float r=sc.nextFloat();
        double pi=3.14;
        double area=pi*r*r;
        System.out.println( "area=" +area );
    }
}
