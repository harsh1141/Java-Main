import java.util.*;
public class ReverseArray {
    public static void harsh(int[]arr) {
        int i=0,j=arr.length-1;
        while (i<j) {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
            
        }
    }
    public static void main(String[] args) {
        Scanner hs=new Scanner(System.in);
        System.out.println("enter array size");
        int n=hs.nextInt();
        int[]arr=new int[n];

        for(int i=0;i<arr.length;i++){
        System.out.println("enter array elements");
         arr[i]=hs.nextInt();
        } 
        harsh(arr);
       
        for(int k=0;k<arr.length;k++)
        System.out.println("reversed elements are:"+ (arr[k]));
    }
}
