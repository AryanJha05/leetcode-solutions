class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) map.put(nums[i], i);

        for(int[] op : operations){

            int oVal = op[0];
            int nVal = op[1];

            int idx = map.get(oVal);

            nums[idx] = nVal;

            map.remove(oVal);
            map.put(nVal, idx);

        }

        return nums;
    }
}