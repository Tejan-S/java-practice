public class CountDigit {
    static int countdig(int num){
        int count = 0;

        if(num < 0){
            num = -num;
        }

        if(num == 0 ){
            return 1;
        }

        

        while(num >0){
            count++;
            num = num / 10;
        }
        
        
        return count;

    }
    public static void main(String[] args) {
       // int num = 12345;
        int count = countdig(-1204504);
        System.out.println("count:"+ count);
    }
    
}
