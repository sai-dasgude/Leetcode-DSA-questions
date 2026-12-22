class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int size = nums.length;
        for(int i=size-2;i>=0;i--){
              stack.push(nums[i]);
        }


        for(int i=size-1 ; i>=0 ; i--){
            boolean isbig = false ; 
            int curr = nums[i];
            while(!isbig && !stack.isEmpty()){
                if(stack.peek() > curr){
                    nums[i] = stack.peek();
                    stack.push(curr);
                    isbig = true;
                }else{
                    stack.pop();
                }
            }
            if(!isbig){
                nums[i] = -1;
                stack.push(curr);
            }
        }
        return nums;
    }
}