import java.util.*;
public class loweercasevovel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String str=sc.nextLine();
        int n=str.length();
        
        int count=0;

        for(int j=0;j<n;j++){
            char ch=str.charAt(j);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
               
           
            
        }
        System.out.println(count);
    }
    
}
