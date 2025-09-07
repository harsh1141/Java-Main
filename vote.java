import java.util.Scanner;
public class vote{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Are you a citizen? (true/false)");
        boolean b=sc.nextBoolean();
        System.out.println("enter your age");
        int a=sc.nextInt();
        if (b && a>18) {
            System.out.println("Elegible for voting");
        }
        else {
            System.out.println("not eligible");
        }
       
        
    }
}
