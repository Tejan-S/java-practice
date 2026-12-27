//write a function which finds the sum of numbers ending with 4
//from an integer array
public class NumberEndingWithDigit {
    static int EndingDigit(int[]nums){
        int sum = 0;
        for(int num : nums){
            if(num % 10 == 4){
                sum = sum + num;   
         }
        }
        return sum;
    }

    public static void main(String[] args) {
        int []nums = {644,628,24,89};
        int result = EndingDigit(nums);
        System.out.println(result);
        
    }

    
}
