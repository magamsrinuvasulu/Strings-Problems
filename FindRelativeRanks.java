class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n=score.length;
        int[] arr=score.clone();
        Arrays.sort(arr);
        HashMap<Integer,Integer> map=new HashMap<>();
        String[] ans=new String[n];
        for(int i=n-1;i>=0;i--){
            int rank=n-i;
            if(rank==1)
            map.put(arr[i],1);
            else if(rank==2)
            map.put(arr[i],2);
            else if(rank==3)
            map.put(arr[i],3);
            else
            map.put(arr[i],rank);
        }
        for(int i=0;i<n;i++){
            int rank=map.get(score[i]);
            if(rank==1)
            ans[i]="Gold Medal";
            else if(rank==2)
            ans[i]="Silver Medal";
            else if(rank==3)
            ans[i]="Bronze Medal";
            else
            ans[i]=String.valueOf(rank);
        }
        return ans;
    }
}