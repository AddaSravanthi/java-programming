import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        Stack<Integer> stack = new Stack<>();
        boolean[] valid = new boolean[s.length()];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(i);
            } else {
                if (!stack.isEmpty()) {
                    char open = s.charAt(stack.peek());

                    if ((open == '(' && ch == ')') ||
                        (open == '[' && ch == ']') ||
                        (open == '{' && ch == '}')) {
                        int index=stack.pop();
                        valid[index] = true;
                        valid[i] = true;
                    }
                }
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (valid[i]) {
                ans.append(s.charAt(i));
            }
        }

        if (ans.length() == 0)
            System.out.println("No Valid Parentheses!");
        else
            System.out.println(ans);
    }
}