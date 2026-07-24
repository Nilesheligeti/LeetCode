class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer>set=new HashSet<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int i=0,j=0;
        int m=nums1.length,n=nums2.length;

        while(i<m && j<n){
            if(nums1[i]==nums2[j]){
                set.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j])i++;
            else j++;
        }
        
        int arr[]=new int[set.size()];
        int k=0;
        for(int x:set){
            arr[k++]=x;
        }
        return arr;
    }
}