import java.util.Scanner;
public class reverse {
    public static void heroine(int c) {
        int r,s=0;
        while (c>0) {
            r=c%10;
            c=c/10;
            System.out.println("reverse order is"+r);

            
        }
    }
    public static void main(String[] args) {
        Scanner denaa=new Scanner(System.in);
        System.out.println("enter number to reverse");
        int c=denaa.nextInt();
        heroine(c);
    }
}
