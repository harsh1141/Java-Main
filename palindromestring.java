import java.util.*;
public class palindromestring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string");
        String s=sc.nextLine();
         int n=s.length();
         boolean isPalindrome = true;
        
        for(int i=0;i<n/2;i++){
            if (s.charAt(i)!=s.charAt(n-i-1)) {
                System.out.println("not palindrome");
                isPalindrome = false;
                break;
            }
                
            }if(isPalindrome){
                System.out.println(" palindrome");
               
            }
        
    }
   

    
}
