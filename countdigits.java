import java.util.Scanner;
public class countdigits {
    public static void hero( int b) {
        int count=0;
        while (b>0) {
            count++;
            b=b/10;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        Scanner bhkk=new Scanner(System.in);
        System.out.println("enter digits to count");
        int b=bhkk.nextInt();
        
        hero(b);
    }
}
