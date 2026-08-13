class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        

        HashMap<Integer,Integer>map=new HashMap<>();

        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        List<Integer>al=new ArrayList<>(map.keySet());

        Collections.sort(al,(a,b)->{
            return map.get(b)-map.get(a);
        });

        int min=Integer.MAX_VALUE;
         min=Math.min(min,k);

        int res[]=new int[min];

        for(int i=0;i<min;i++){
            res[i]=al.get(i);
        }

        return res;
    }
}