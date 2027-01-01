class Solution {

    public void backtrack(String s, int idx, int parts, StringBuilder curr, List<String> res){
       if(parts >= 4){
            if(idx == s.length()) res.add(curr.toString());
            return;
       }

       int num = 0;

       for(int i = idx; i < s.length(); i++){

            if(i > idx && s.charAt(idx) == '0') break;

            num = (num * 10) + (s.charAt(i) - '0');

            if(num > 255) break;

            int len = curr.length();
            if(parts > 0) curr.append(".");

            curr.append(num);

            backtrack(s, i + 1, parts + 1, curr, res);

            curr.setLength(len);
            
       }
    }

    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();

        int len = s.length();
        if(len < 4 || len > 12) return res;

        backtrack(s, 0, 0, new StringBuilder(), res);

        return res;
    }
}