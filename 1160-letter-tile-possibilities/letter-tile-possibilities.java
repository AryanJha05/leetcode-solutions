class Solution {

    public int backtrack(String s, boolean[] used){

        int count = 0;

        for(int i = 0; i < s.length(); i++){

            if(used[i]) continue;

            if(i > 0 && s.charAt(i) == s.charAt(i - 1) && !used[i - 1]) continue;

            used[i] = true;

            count += 1 + backtrack(s, used);

            used[i] = false;
        }

        return count;
    }

    public int numTilePossibilities(String tiles){

        boolean[] used = new boolean[tiles.length()];

        char[] arr = tiles.toCharArray();
        Arrays.sort(arr);
        tiles = new String(arr);

        return backtrack(tiles, used);
    }
}