import java.util.*;
public class countstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string");
        String s=sc.nextLine();
        int n=s.length();

        StringBuilder result=new StringBuilder();
        int count =1;
        for(int i=1;i<n;i++){
            if (s.charAt(i)== s.charAt(i-1)) {
                count++;
            }else{
                result.append(s.charAt(i-1)).append (count);
                count =1;
            }
        }
        result.append(s.charAt(n-1)).append(count);
        System.out.println(result.toString());
    }
}
