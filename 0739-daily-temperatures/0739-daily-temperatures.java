class Node{
    int value;
    int position;

    public Node(int value , int position){
        this.value = value;
        this.position = position;
    }
}


class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Node> stack = new Stack<>();

        int length = temperatures.length - 1;

        int[] answer = new int[length+1];

        answer[length] = 0;

        Node node = new Node(temperatures[length] , length);
        stack.push(node);

        for(int i=length-1 ; i>=0 ; i--){

            int current_temp = temperatures[i];
            boolean isbig = false;

            while(!isbig && !stack.isEmpty()){
                Node currnode = stack.peek();

                if(currnode.value > current_temp){
                    answer[i] = currnode.position - i;
                    Node newnode = new Node(current_temp , i);
                    stack.push(newnode);
                    isbig = true;
                }
                else{
                    stack.pop();
                }
            }

            if(isbig==false){
                Node newnode = new Node(current_temp , i);
                stack.push(newnode);
                answer[i] = 0;
        
            }
        }
        return answer;
   }
}