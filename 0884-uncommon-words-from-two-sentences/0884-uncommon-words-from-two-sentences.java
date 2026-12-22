class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] s1Arr = s1.split(" ");
        String[] s2Arr = s2.split(" ");

        Map<String, Integer> counts = new HashMap<>();
        for(String s : s1Arr){
            counts.put(s,counts.getOrDefault(s,0)+1);
        }
        for(String s : s2Arr){
            counts.put(s,counts.getOrDefault(s,0)+1);
        }
        List<String> list = new ArrayList<>();
        for(String s: counts.keySet()){
            if(counts.get(s)==1) list.add(s);
        }
         String[] res= new String[list.size()];
         int i = 0;
         while(i<list.size()){
            res[i] = list.get(i);
            i++;
         }
         return res;
    }
}