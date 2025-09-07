import java.util.*;
public class twoDarray {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int[4][4];
        int n= arr.length, m= arr[0].length;
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr [i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr [i][j]+ " ");
                
            }
            System.out.println();
        }
    }
    
}
