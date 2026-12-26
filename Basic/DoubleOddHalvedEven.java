
import java.util.*;

public class DoubleOddHalvedEven {
    static int[] newarray(int[]nums){

        int []result = new int[nums.length];

        for(int i=0;i<nums.length;i++){
            if(nums[i] / 2 == 0){
                result[i] = nums[i] % 2;
            }else{
                result[i] = nums[i] * 2;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[]nums = {9,77,100,90,91,2};
        System.out.println(Arrays.toString(newarray(nums)));
        
    }
    
}
