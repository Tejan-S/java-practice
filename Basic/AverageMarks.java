public class AverageMarks {
    static double  Average(int[]nums){
        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            total = total + nums[i];
        }
            return (double) total / nums.length;
    }
    public static void main(String[] args) {
        int []nums = {70,85,90,55};
        System.out.println(Average(nums));
        
    }
    
}
