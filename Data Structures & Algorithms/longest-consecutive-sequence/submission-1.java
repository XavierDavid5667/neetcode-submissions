class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int len=0;

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }

        for(Integer i: set){
            if(!set.contains(i-1)){
                int num=i;
                int count=0;
                while(set.contains(num)){
                    num++;
                    count++;
                }
                len=Math.max(len,count);
            }
        }
        return len;
        
    }
}
