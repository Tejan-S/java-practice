public class StudentPass {
    static int Pass(int[]nums){
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if(nums[i] >= 35){
                count++;
            } 
        }
        return count;
    }
    public static void main(String[] args) {
        int[] nums = {40,22,35,90,18};
        System.out.println(Pass(nums));
        
    }
    
}
