class Solution {

    public void backtrack(int idx, int k, int n, List<Integer> curr, List<List<Integer>> res){

        if(curr.size() == k){
            if(n == 0) res.add(new ArrayList<>(curr));
            return;
        }

        for(int i = idx; i < 10; i++){

            if(i > n) break;

            curr.add(i);

            backtrack(i + 1, k, n - i, curr, res);

            curr.remove(curr.size() - 1);
        }

    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();

        backtrack(1, k, n, new ArrayList<>(), res);

        return res;
    }
}