// Last updated: 12/22/2026, 2:25:18 PM
import java.util.Stack;

class Solution {
    public int calPoints(String[] ops) {

        Stack<Integer> stack = new Stack<>();

        for (String op : ops) {

            if (op.equals("+")) {

                int top = stack.pop();
                int newScore = top + stack.peek();

                stack.push(top);
                stack.push(newScore);

            } else if (op.equals("D")) {

                stack.push(stack.peek() * 2);

            } else if (op.equals("C")) {

                stack.pop();

            } else {

                stack.push(Integer.parseInt(op));
            }
        }

        int sum = 0;

        for (int score : stack) {
            sum += score;
        }

        return sum;
    }
}