import java.util.*;
public class secondmax {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int []arr=new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.println("enter array elements");
            arr[i]=sc.nextInt();
        }

        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if (arr[i]>max) {
                max=arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if (arr[i]>smax && arr[i]!=max) {
                smax=arr[i];
            }
        }
        System.out.println(" 2nd largest element is:"+smax);
        System.out.println(" largest element is:"+max);
    }
    
}
