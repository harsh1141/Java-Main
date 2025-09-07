import java.util.Scanner;
public class prime {
 public static void maihoonna(int a) {
    int count=0,i;
    for(i=1;i<=a;i++){
        if (a%i==0) {
            count++;
        }
    }
    if (count ==2) {
        System.out.println("prime");
    }
    else{
        System.out.println("not prime");
    }
    
 }   
 public static void main(String[] args) {
    Scanner hero=new Scanner(System.in);
    System.out.println("enter a number");
    int a=hero.nextInt();
    maihoonna(a);
 }
}
