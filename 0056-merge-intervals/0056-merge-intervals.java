class Solution {
    public int[][] merge(int[][] intervals) {
       
       Arrays.sort(intervals,(a,b)->a[0]-b[0]);

       List<List<Integer>>ls=new ArrayList<>();

       for(int[] x:intervals){
        List<Integer>temp=new ArrayList<>();
        for(int y:x)temp.add(y);
        ls.add(temp);
       }

       List<List<Integer>>ans=new ArrayList<>();

       ans.add(ls.get(0));

       for(int i=1;i<ls.size();i++){
        List<Integer>prev=ans.get(ans.size()-1);
        List<Integer>curr=ls.get(i);
        int currst=curr.get(0);
        int currlast=curr.get(1);
        int prevlast=prev.get(1);

        if(currst<=prevlast){
            prev.set(1,Math.max(prevlast,currlast));
        }
        else{
            ans.add(curr);
        }
       }

       int n=ans.size();
       
       int [][]res=new int[n][2];

        int k=0;
       for(List<Integer>l:ans){
            res[k][0]=l.get(0);
            res[k][1]=l.get(1);
            k++;
       }

       return res;





    }
}