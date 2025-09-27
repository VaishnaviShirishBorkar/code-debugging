/*
 Question 7: Magical Forest Spell

 Theme: Fantasy / Magical Forest

 Spells are written using brackets: (), [], {}. Determine if the spell is balanced
 so it will activate correctly. A spell is balanced if every opening bracket has
 a matching closing bracket in the correct order.

 Input: s = "([{}])"
 Output: True

 Explanation:
 The brackets open and close properly: ( → [ → { → } → ] → ), so the spell is balanced.
*/

import java.util.Stack;

public class MagicalForestSpell {
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c); // push opening brackets
            } else {
                if (stack.isEmpty()) return false; // no matching opening
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false; // mismatched closing
                }
            }
        }

        return stack.isEmpty(); // true if all brackets matched
    }

    public static void main(String[] args) {
        String s = "([{}])";
        boolean result = isBalanced(s);
        System.out.println("Is the spell balanced? " + result);
    }
}
