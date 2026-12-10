class Solution {

 
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> pos= new HashMap<>();
        
        int m = operations.length;
        int n= nums.length;
        for(int i=0;i<n;i++){
          pos.put(nums[i],i);
        }
        for(int i=0;i<m;i++){
            int idx=pos.get(operations[i][0]);
            nums[idx]=operations[i][1];
            pos.remove(operations[i][0]);
            pos.put(operations[i][1],idx);
        }
      return nums;
    }
}