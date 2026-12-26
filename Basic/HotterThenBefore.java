//Given a week of temperatures, return how many days were hotter than the day before.
//Input to the function:  [30, 32, 31, 35, 36, 34, 37]
//Return from the function:  4

public class HotterThenBefore {
    static int Hotter(int[]nums){
        int count = 0;

        for(int i=1;i<nums.length;i++){
            if(nums[i] > nums[i-1]){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[]nums = {30,32,31,35,36,34,37};
        System.out.println(Hotter(nums));
        
    }
    
}
