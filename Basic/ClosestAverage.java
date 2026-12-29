//Return the number that is closest to the average of the array.
//Input to the function:  [2, 9, 4, 15]
//Return from the function:  9
public class ClosestAverage {
    static int Average(int[]nums){
        int result = 0;

        for(int i=0;i<nums.length;i++){
             result = nums[i] % nums.length;
             

             if(result == nums[i]){

             }
        }
        return result;

    }
    public static void main(String[] args) {
        int[]nums = {2,9,4,15};
        System.out.println(Average(nums));
        
    }
    
}
