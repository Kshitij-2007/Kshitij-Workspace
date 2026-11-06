// Problem: Compress a string by grouping repeated characters.

import java.util.Scanner;

public class stringcompression {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter:");
        String s = sc.nextLine();
        int count=1;
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }
            else{
                sb.append(s.charAt(i-1));
                sb.append(count);
                count=1;
            }
                
        }
        sb.append(s.charAt(s.length() - 1));
                sb.append(count);
        System.out.println(sb);
}
}