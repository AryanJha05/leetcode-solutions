class Solution {

    public int backtrack(int n, int idx, boolean[] used){

        if(idx > n) return 1;

        int cnt = 0;

        for(int i = 1; i <= n; i++){

            if(used[i]) continue;

            if(i % idx != 0 &&  idx % i != 0) continue;

            used[i] = true;

            cnt += backtrack(n, idx + 1, used);

            used[i] = false;
        }

        return cnt;
    }

    public int countArrangement(int n) {
        
        boolean[] used = new boolean[n + 1];

        return backtrack(n, 1, used);
    }
}