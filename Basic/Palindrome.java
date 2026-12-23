public class Palindrome {
    static void palind(int nums){

        int reverse = 0;
        int original = nums;

        // if(nums < 0){
        //     nums = -nums; //negitive values are not allowed in palindrome  this is note and out will not be posible

        // }

        while(nums > 0){
        int digit = nums % 10;
         reverse = reverse * 10 + digit;
         nums = nums / 10;
        }

        if(original == reverse){
            System.out.println("yes it is a palindrome");
        }else{
            System.out.println("no it  is not a palindrome");
        }

    }
    public static void main(String[] args) {
        palind(121);
        
    }
    
}
