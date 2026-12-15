class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long sum = Arrays.stream(piles).asLongStream().sum();
System.out.println(sum);
        // Checking k = 1 use case as it is never a high.
        if(sum <= h){
            return 1;
        }
        int low = 1;

        int maxVal = Arrays.stream(piles).max().orElseThrow();
        int high = maxVal;

        do{
            int mid = (high+low)/2;
System.out.println("low " + low + " mid " + mid + " high" + high);
            if(countHours(piles, mid) > h){ 
                // Rate too low. Not enough hours to eat everything in time
                low = mid;
            } else {
                // count(r) >= h
                high = mid;
            }
// System.out.println("low " + low + " mid " + mid + " high" + high);
            
        }while(high>low+1);
        return high;
    }

    private int countHours(int[] piles, int rate){
        int res = 0;
        for(int count:piles){
            res+=Math.ceil((double)count/rate);
        }
System.out.println("a rate of " + rate + " would take hrs:" + res);
        return res;
    }
}
