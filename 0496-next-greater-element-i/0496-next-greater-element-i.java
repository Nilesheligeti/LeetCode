class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[]=new int[nums1.length];
        

        for(int i=0;i<nums1.length;i++){

            for(int j=0;j<nums2.length;j++){

                if(nums1[i]==nums2[j]){
                     Stack<Integer>st=new Stack<>();
                    for(int k=nums2.length-1;k>j;k--){
                       
                        while(!st.isEmpty() && st.peek()<=nums1[i]){
                            st.pop();
                        }
                         st.push(nums2[k]);
                    }

                        while(!st.isEmpty() && st.peek() <= nums1[i])st.pop();
                        ans[i]=st.isEmpty()?-1:st.peek();
                        break;

                       
                    
                }
                
            }
        }
        return ans;
    }
}