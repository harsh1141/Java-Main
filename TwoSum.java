import java.util.*;
public class TwoSum {
    public static void himii(int[]arr) {
        int target=15;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if (arr[i]+arr[j]==target) {
                    System.out.println(i+" "+j); 
                }
            }
            
        }
    }
    public static void main(String[] args) {
        Scanner hero=new Scanner(System.in);
        System.out.println("enter array size");
        int n=hero.nextInt();
        int []arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=hero.nextInt();
            
        }
        himii(arr);
        
    }
}
