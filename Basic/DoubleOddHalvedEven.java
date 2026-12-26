
//Return a new array where every odd number is doubled and every even number is halved.
//Input to the function:  [4, 7, 10, 3]
//Return from the function:  [2, 14, 5, 6]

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
