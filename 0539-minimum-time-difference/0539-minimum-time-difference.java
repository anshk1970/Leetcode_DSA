class Solution {
    public int findMinDifference(List<String> timePoints) {
        int[] mins = new int[timePoints.size()];
        for(int i = 0;i<timePoints.size();i++){
            String hr = timePoints.get(i).substring(0,2);
            String mn = timePoints.get(i).substring(3);
            int minsVal = Integer.parseInt(hr)* 60 + Integer.parseInt(mn);
            mins[i] = minsVal;
        }
        Arrays.sort(mins);
        int minVal = Integer.MAX_VALUE;
        for(int i = 0;i<mins.length-1;i++){
            int diff = mins[i+1]-mins[i];
            minVal = Math.min(minVal,diff);
        }
        return Math.min(minVal, 24*60 - mins[mins.length-1] + mins[0]);

        
    }
}