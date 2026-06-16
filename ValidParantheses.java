import java.util.Stack;

public class ValidParantheses {

    static boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            // Opening brackets → push
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // Closing brackets
            else {
                if (stack.isEmpty())
                    return false;

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // Stack should be empty
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String s = "{[(]}";

        if (isValid(s))
            System.out.println("Valid Parentheses");
        else
            System.out.println("Invalid Parentheses");
    }
}
