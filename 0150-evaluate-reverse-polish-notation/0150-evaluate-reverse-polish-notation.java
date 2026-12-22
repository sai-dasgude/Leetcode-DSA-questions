class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int ans;

        for(int i=0;i<tokens.length;i++){
            String curr = tokens[i];

            if(curr.equals("+")){
                int first = stack.pop();
                int second = stack.pop();
                 ans = second + first;
                stack.push(ans);
            }
            else if(curr.equals("-")){
                int first = stack.pop();
                int second = stack.pop();
                 ans = second - first;
                stack.push(ans);
            }
            else if(curr.equals("*")){
                int first = stack.pop();
                int second = stack.pop();
                 ans = second * first;
                stack.push(ans);
            }
            else if(curr.equals("/")){
                int first = stack.pop();
                int second = stack.pop();
                 ans = second / first;
                stack.push(ans);
            }
            else{
                int num = Integer.parseInt(curr);
                stack.push(num);
            }
        }

        return stack.peek();
    }
}