import java.util.*;
public class arrevenodd {
    public static void main(String[] args) {
        
       
        Scanner you=new Scanner(System.in);
        System.out.println("enter a number to check even/odd" );
        int n=you.nextInt();
        int arr[]=new int[n]; 
        System.out.println("enter numbers");
        for(int i=0;i<n; i++){
            arr[i]=you.nextInt();
       }

        for(int i=0; i<n; i++){
            if (arr[i]%2==0) {
                System.out.println("Even"+arr[i]);
            }
            else{
                System.out.println("odd"+arr[i]);
            }
        }
       
        
    }
   

}
