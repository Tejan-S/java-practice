public class ReverseNumber {
    static  int revnums(int nums){

    int reverse = 0;

    if(nums < 0){
        nums = -nums;
    }
    
    while (nums >0){
    int lastdigit = nums % 10;
    reverse = (reverse*10) + lastdigit;
    nums = nums / 10;
    }
    return reverse;
}

    public  static void main(String[]args){
        int reverse = revnums(-564213);
        System.out.println("reverse:"+reverse);

    }
    
}
