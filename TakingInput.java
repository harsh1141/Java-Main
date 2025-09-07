import java.util.*;
public class TakingInput {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int [] arr=new int[n];

        //Input
        System.out.println("Enter array elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        //Output
        System.out.println("Elements are");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]*2);
        }
    }
}
