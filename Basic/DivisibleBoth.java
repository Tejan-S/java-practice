//Return how many numbers are divisible by both 3 and 5.
//Input to the function:  [15, 9, 30, 10, 45, 7]
//Return from the function:  3
public class DivisibleBoth {
    static int CheckDivisible(int[]nums){
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if(nums[i] % 3 == 0 && nums[i] % 5 == 0){
                count++;
            }
            
        }
        return count;
    }
    public static void main(String[] args) {
        int []nums = {15,9,30,10,45,7};
        System.out.println(CheckDivisible(nums));
    }
    
}
