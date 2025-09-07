import java.util.*;
public class shortestpath {
    public static void main(String[] args) {
        Scanner hero=new Scanner(System.in);
        System.out.println("enter path direction (use N, S, E, W):");
        String path=hero.nextLine();
        int n=path.length();
        int x=0,y=0;

        for(int i=0;i<n;i++){
            char dir=path.charAt(i);
            if (dir=='S') {
                y--;
            }
            else if (dir=='N') {
                y++;
            }
            else if (dir=='E') {
                x++;
            }else{
                x--;
            }
            double distance=Math.sqrt(x*x+y*y) ;
            System.out.println("after step"+(i+1)+" : " +distance);
        }
    }
    
}
