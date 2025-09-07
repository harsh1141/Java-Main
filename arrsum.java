import java.util.*;
public class arrsum{
    public static void main(String[] args) {
        int sum=0;
        int hero[]=new int[5];
        Scanner hihi=new Scanner(System.in);
        System.out.println("enter elements to add");
        for(int i=0;i<5;i++){
            hero[i]=hihi.nextInt();
        }
        for(int i=0;i<5;i++){
            sum=sum+hero[i];
        }
        System.out.println(sum);

    }
}