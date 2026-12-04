class Solution {
    public int firstMatchingIndex(String s) {
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            char nch=s.charAt(s.length()-i-1);
            if(ch==nch) return i;
            
        }
        return -1;
    }
}