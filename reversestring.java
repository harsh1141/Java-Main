import java.util.*;
public class reversestring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        int n=s.length();

        String[] word=s.trim().split("\\s+");
        StringBuilder ans=new StringBuilder();
        for(int i=word.length-1;i>=0;i--){
            ans.append(word[i]);
            if (i>0) {
                ans.append(" ");
            }
        }
        System.out.println(ans.toString());
    }
    
}
