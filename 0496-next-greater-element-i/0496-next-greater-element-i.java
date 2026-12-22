class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
           Stack<Integer> stack = new Stack<>();
           HashMap<Integer , Integer> map = new HashMap<>();

           int size = nums2.length;

           map.put(nums2[size-1] , -1);
           stack.push(nums2[size-1]);

           for(int i=size-1 ; i>=0 ; i--){
                 int curr = nums2[i];
                 boolean isbig = false;

                 while(!isbig && !stack.isEmpty()){
                        if(stack.peek() > curr){
                            map.put(nums2[i] , stack.peek());
                            stack.push(curr);
                            isbig = true;
                        }else{
                            stack.pop();
                        }
                 }
                 if(!isbig){
                    stack.push(curr);
                   map.put(curr , -1);

                 }
           }


           for(int i=0;i<nums1.length;i++){
                nums1[i] = map.get(nums1[i]);
           }

           return nums1;
    }
}