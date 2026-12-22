class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>hp=new HashMap<>();
        for(int i=0;i<s.length();i++){
           if(hp.containsKey(s.charAt(i))){
             hp.put(s.charAt(i),hp.get(s.charAt(i))+1);
           }
           else{
           
            hp.put(s.charAt(i),1);
           }
        }
        if (hp.size()<=k){
            return 0;
        }
       List<Integer> freqs = new ArrayList<>(hp.values());
        Collections.sort(freqs);
        
        // Sum the smallest (hp.size() - k) frequencies
        int deletions = 0;
        for (int i = 0; i < hp.size() - k; i++) {
            deletions += freqs.get(i);
        }
        
        return deletions;
    }
}