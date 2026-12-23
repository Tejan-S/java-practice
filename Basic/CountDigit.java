public class CountDigit {
    static int countdig(int num){
        int count = 0;

        while(num >0){
            count++;
            num = num / 10;
        }
        
        
        return count;

    }
    public static void main(String[] args) {
        int num = 12345;
        int count = countdig(num);
        System.out.println("count:"+ count);
    }
    
}
