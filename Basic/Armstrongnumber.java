public class Armstrongnumber {
    static boolean  Armstrongnumber (int n){
        int duplicate = n;
        int sum = 0;

        while(n>0){
            int lastdigit = n % 10;
            sum = sum + (lastdigit*lastdigit*lastdigit);
            n = n / 10;
        }
            return sum == duplicate;
    }
               
    public static void main(String[] args) {
        int n = 121;

        boolean result = Armstrongnumber(n);

        if(result){
            System.out.println("it is an armstrong number");
        }else{
            System.out.println("it is not an armstrong number");
        }
        
    }
    
}
