import java.util.Scanner;
public class armstrong {
    public static void harshu(int a) {
        int b,r,s=0;
        b=a;
        while (a>0) {
            r=a%10;
            s=(r*r*r)+s;
            a=a/10;
        }
        if (b==s) {
            System.out.println("armstrong");   
        }
        else{
            System.out.println("not armstrong");
        }
    }
        public static void main(String []args){
            System.out.println("enter a number");
            Scanner hero=new Scanner(System.in);
            int a=hero.nextInt();
            harshu(a);

        }

  
}
