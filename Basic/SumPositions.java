//Return the sum of the numbers at positions 0, 2, 4 and so on.
//Input to the function:  [10, 3, 20, 7, 30]
//Return from the function:  60

public class SumPositions {
    static int Position(int[]nums){
        int sum = 0;
        for(int i=0;i<nums.length;i += 2){
       sum  = sum + nums[i];

        }
        return sum;
    }
    public static void main(String[] args) {
        int []nums = {10,3,20,7,30};
        System.out.println(Position(nums));
        
    }
    
}
