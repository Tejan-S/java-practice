public class DifferLargeSmall {
    static int Difference(int[]nums){
    int Largest = nums [0];
    int Smallest = nums [0];

    for(int i = 0;i < nums.length;i++){
        if(nums[i] > Largest){
            Largest = nums[i];

        }

        if(nums[i] < Smallest)
            Smallest = nums[i];
    }
    return Largest - Smallest;
    }

    public static void main(String[] args) {
        int []nums = {14,3,27,9,8,15,56,10,34,57};
        System.out.println("Difference:" + Difference(nums));
        
    }
    
}
