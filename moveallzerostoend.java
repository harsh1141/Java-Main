import java.util.*;
public class moveallzerostoend {
    public static void lass(int[]arr) {
        int i=0,j=arr.length-1;
        for( i=0;i<arr.length;i++){
           
            if (arr[i]==0) {
                while (i<j && arr[j]==0) {
                    j--;
                }
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                
            }  
        } 
        i++;
        }
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter array size");
            int n=sc.nextInt();
            int[] arr= new int[n];

            for(int i=0;i<arr.length;i++){
                System.out.println("enter array elements");
                arr[i]=sc.nextInt();
            }
            lass(arr);
            for(int k=0;k<arr.length;k++)
            System.out.println( (arr[k]));  
    }
}
