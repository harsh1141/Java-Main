import java.util.*;
public class Sumofelements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n= sc.nextInt();
        int [] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.println("enter array elements to add");
             arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
           
        }
        System.out.println(sum);
    }
    
}
