import java.util.Scanner;
public class palindrome {
    public static void bhey(int a) {
        int r,s=0,b;
        b=a;
        while (a>0) {
            r=a%10;
            s=s*10+r;
            a=a/10;
        }
        if (s==b) {
            System.out.println("palindrome");
            
        }
        else{
            System.out.println("not palindrome");
        }
    }
    public static void main(String[] args) {
        Scanner nai=new Scanner(System.in);
        System.out.println("enter a number");
       int a=nai.nextInt();
       bhey(a);
    }
}
