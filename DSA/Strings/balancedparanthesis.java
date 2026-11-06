// Problem: Check whether parentheses are balanced.

import java.util.*;

public class balancedparanthesis {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter:");
        String s = sc.nextLine();

        Stack<Character> st = new Stack<>();

        for(char ch : s.toCharArray()) {

            if(ch=='(' || ch=='{' || ch=='[') {
                st.push(ch);
            }

            else if(ch==')' || ch=='}' || ch==']') {

                if(st.isEmpty()) {
                    System.out.println(false);
                    return;
                }

                char top = st.pop();

                if((ch==')' && top!='(') ||
                   (ch=='}' && top!='{') ||
                   (ch==']' && top!='[')) {

                    System.out.println(false);
                    return;
                }
            }
        }

        System.out.println(st.isEmpty());
    }
}