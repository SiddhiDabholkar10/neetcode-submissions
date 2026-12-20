class Solution {
    public int countDays(int[] weights, int maxCapacityOfShip){
        int load = 0;
        int daysNeeded = 1;
        for(int i=0;i<weights.length; i++){
            if(load + weights[i] <= maxCapacityOfShip){
                load+= weights[i];
            }
            else{
                daysNeeded++;
                load = weights[i];
            }
        }
        return daysNeeded;
        
    }
    public int shipWithinDays(int[] weights, int days) {
        int low = Arrays.stream(weights).max().getAsInt();
        int high = Arrays.stream(weights).sum();
        while (low<=high){
            int mid = low + (high-low)/2;
            int daysNeeded = countDays(weights, mid);
            if(daysNeeded > days){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return low;

    }
}