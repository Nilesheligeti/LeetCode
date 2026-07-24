class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> ls=new ArrayList<>();
        int m=nums1.length;
        int n=nums2.length;
        int i=0,j=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        while(i<m && j<n){
            if(nums1[i]==nums2[j]){
                ls.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j])i++;
            else j++;
        }

        i=0;
        int arr[]=new int[ls.size()];
        for(int x:ls){
            arr[i++]=x;
        }

        return arr;

    }
}