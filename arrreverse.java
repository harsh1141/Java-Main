import java.util.*;
public class arrreverse {
  public static void main(String[] args) {
    int a, r=0;
    int arr[] = new int[2];
    Scanner sc = new Scanner(System.in);
    System.out.println("enter elements to reverse");

    for (int i = 0; i < 2; i++) {
      arr[i] = sc.nextInt();
     
      while (arr[i] > 0) {
        a = arr[i] % 10;
        r = r * 10 + a;
        arr[i] = arr[i] / 10;
      }
      System.out.println("reversed element is: " + r);
    }
    for (int i = 0; i < 2; i++) {
     // System.out.println("original  array element: " + arr[i]);
    }
  }
}
