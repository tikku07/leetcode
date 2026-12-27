class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
         Map<Integer, Boolean> arr = new TreeMap<>();
        for(Integer bulb:bulbs){
            if (arr.containsKey(bulb)){
                arr.put(bulb,!arr.get(bulb));
            }
            else{
                arr.put(bulb,true);
            }
        }
        List<Integer> result = new ArrayList<>();
        for (Integer bulb:arr.keySet()){
            if(arr.get(bulb)){
                result.add(bulb);
            }
        }
        return result;
    }
}