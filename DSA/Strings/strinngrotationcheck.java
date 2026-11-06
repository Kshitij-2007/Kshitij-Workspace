// Problem: Check whether one string is a rotation of another.

import java.util.Scanner;

public class strinngrotationcheck {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String s1 = sc.nextLine();
        Bollean ans=(s+s).contains(s1) ;
        System.out.println(ans);

}
}
