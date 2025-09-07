import java.util.*;
public class arrprint{
    public static void main(String[] args) {
        int arr[]=new int[5];
        Scanner suar=new Scanner(System.in);
        System.out.println("enter array elements");
        for(int i=0;i<5;i++){
            arr[i]=suar.nextInt();
        }
        for(int i=0;i<5;i++){
            System.out.println(arr[i]);
        }
    }
}