import java.util.*;
public class countarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int []arr=new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.println("enter array elements");
            arr[i]=sc.nextInt();
        }
        int x=4;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]>x) {
                System.out.println(i);
            }
        }
       // System.out.println("elements greater then x are: "+count);
    }
}
