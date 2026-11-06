// Problem: Count special characters in a string.

import java.util.Scanner;

public class countspecailchar {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count=0;
        for(char i:s.toCharArray()){
            if(!Character.isLetterOrDigit(i)){
                count++;
            }
        }
        System.out.println(count);

}
}
