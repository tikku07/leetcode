class Solution {
    public int secondHighest(String s) {
       char max=' ';
        char smax=' ';
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                 if(ch>max){
               smax = max;
                    max = ch;
            }
            else if(ch>smax && ch<max){
                smax=ch;
            }
            }
           
        }
        if(smax!=' ')  return smax - '0';
        return -1;
    }
}