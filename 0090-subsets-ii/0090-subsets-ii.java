class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>>list=new HashSet<>();
        Arrays.sort(nums);
        powerset(nums,list,0,new ArrayList<>());
        return new ArrayList<>(list);
    }

    public void powerset(int[] nums,Set<List<Integer>>list,int idx,List<Integer>al){
        if(idx==nums.length){
            list.add(new ArrayList<>(al));
            return;
        }

        powerset(nums,list,idx+1,al);
        al.add(nums[idx]);
        powerset(nums,list,idx+1,al);
        al.remove(al.size()-1);
    }
}