
class MinStack {

    Stack<Integer> valuestack;
    Stack<int[]> minstack;

    public MinStack() {
        valuestack = new Stack<>();
        minstack = new Stack<>();
    }

    public void push(int value) {

        valuestack.push(value);

        if(minstack.isEmpty() || value < minstack.peek()[0]){
            minstack.push(new int[]{value, 1});
        }
        else if(value == minstack.peek()[0]){
            minstack.peek()[1]++;
        }
    }

    public void pop() {

        int val = valuestack.pop();

        if(val == minstack.peek()[0]){

            minstack.peek()[1]--;

            if(minstack.peek()[1] == 0){
                minstack.pop();
            }
        }
    }

    public int top() {
        return valuestack.peek();
    }

    public int getMin() {
        return minstack.peek()[0];
    }
}
