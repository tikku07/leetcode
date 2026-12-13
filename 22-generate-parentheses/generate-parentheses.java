class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        vp(0, 0, n, "", ans);
        return ans;
    }

    public void vp(int open, int close, int n, String s, List<String> ans) {

        if (open == n && close == n) {
            ans.add(s);
            return;
        }

        if (open < n) {
            vp(open + 1, close, n, s + "(", ans);
        }

        if (close < open) {
            vp(open, close + 1, n, s + ")", ans);
        }
    }
}