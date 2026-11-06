// Problem: Check whether a string contains only digits.

import java.util.*;
public class containsonlydigits {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Boolean res=s.matches("\\d+");
        System.out.println(res);
        sc.close();
        

}
}


