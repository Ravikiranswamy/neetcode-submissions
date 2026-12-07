

class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < operations.length; i++) {

            if (operations[i].equals("C")) {
                stack.pop();
            }
            else if (operations[i].equals("+")) {
                int num1 = stack.peek();
                int num2 = stack.get(stack.size() - 2);

                stack.push(num1 + num2);
            }
            else if (operations[i].equals("D")) {
                int num = stack.peek();
                stack.push(num * 2);
            }
            else {
                int num = Integer.parseInt(operations[i]);
                stack.push(num);
            }
        }

        int sum = 0;

        while (!stack.isEmpty()) {
            sum += stack.pop();
        }

        return sum;
    }
}