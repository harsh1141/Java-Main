import java.util.*;
public class binarysearch {
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        System.out.println("size");
        int n=sc.nextInt();
        int [] arr=new int[n];


        for(int i=0;i<arr.length;i++){
            System.out.println("enter elements");
            arr[i]=sc.nextInt();
        }
        
        int start=0;
        int end=arr.length-1;
        System.out.println("Enter target element to search:");
        int target = sc.nextInt();
        while (start <= end) {
            int mid = (start+end) / 2;
    
            if (arr[mid] == target) {
                System.out.println("found at index:"+mid);
                break;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
    

    }
    
}
