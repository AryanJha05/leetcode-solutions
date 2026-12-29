class Solution {

    public void backtrack(String s, StringBuilder curr, boolean[] used, ArrayList<String> res){


        if(curr.length() != 0) res.add(curr.toString());

        if(curr.length() == s.length()) return;

        for(int i = 0; i < s.length(); i++){

            if(i > 0 && s.charAt(i) == s.charAt(i - 1) && !used[i - 1]) continue;

            if(used[i]) continue;

            used[i] = true;
            curr.append(s.charAt(i));

            backtrack(s, curr, used, res);

            curr.deleteCharAt(curr.length() - 1);
            used[i] = false;
        }
    }

    public int numTilePossibilities(String tiles) {

        boolean[] used = new boolean[tiles.length()];

        ArrayList<String> res = new ArrayList<>();

        char[] arr = tiles.toCharArray();
        Arrays.sort(arr);
        tiles = new String(arr);

        backtrack(tiles, new StringBuilder(), used, res);

        return res.size();
    }
}