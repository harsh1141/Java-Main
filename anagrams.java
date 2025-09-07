import java.util.*;
public class anagrams {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string 1:");
        String str=sc.nextLine();
        System.out.println("enter string 2:");
        String str1=sc.nextLine();

        str=str.replaceAll("\\s", "").toLowerCase();
        str1=str1.replaceAll("\\s", "").toLowerCase();

        char[] arr=str.toCharArray();
        char[] arr1=str1.toCharArray();

        Arrays.sort(arr);
        Arrays.sort(arr1);

        if (Arrays.equals(arr, arr1)) {
            System.out.println("Anagrams");
            
        }
        else{
            System.out.println("not Anagrams");
        }
    }
    
}
