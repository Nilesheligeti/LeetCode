class Solution {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {

        int st[]=new int[flowers.length];
        int end[]=new int[flowers.length];

        for(int i=0;i<flowers.length;i++){
            st[i]=flowers[i][0];
            end[i]=flowers[i][1];
        }

        Arrays.sort(st);
        Arrays.sort(end);

        int ans[]=new int[people.length];

        for(int i=0;i<people.length;i++){
            int x=floor(st,people[i],flowers.length);
            int y=floor1(end,people[i],flowers.length);
            ans[i]=x-y;
        }


        return ans;

    }

    static int floor(int[] st,int id,int m){
        int l=0,h=m-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(st[mid]<=id)l=mid+1;
            else h=mid-1;
        }
        return l;
    }

    static int floor1(int[] end,int id,int m){
        int l=0,h=m-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(end[mid]<id)l=mid+1;
            else h=mid-1;
        }
        return l;
    }
}