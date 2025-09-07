import java.util.*;
public class rotatearray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int []arr=new int[n];
        int []temparr=new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.println("enter array elements:");
            arr[i]=sc.nextInt();
        }
        System.out.println("enter no. of elements to rotate");
        int rotate = sc.nextInt();        
        int x=0;
        for(int j=arr.length-rotate;j<n;j++){
            temparr[x++]=arr[j];
        }
        for(int i=0;i<arr.length-rotate;i++){
            temparr[x++]=arr[i];
        }
        for(int i=0;i<temparr.length;i++){
        System.out.println(temparr[i]);
        }
    }
}
