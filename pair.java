import java.util.*;
public class pair {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("size");
        int n=sc.nextInt();
        int [] arr=new int[n];


        for(int i=0;i<arr.length;i++){
            System.out.println("enter elements");
            arr[i]=sc.nextInt();
        }
        System.out.println("All pairs are");
        for(int i=0;i<arr.length;i++){
            for( int j=i+1;j<arr.length;j++){
                System.out.println("pairs are:"+arr[i]+","+arr[j]);
            }
        }
       
         
        
    }
    
}
