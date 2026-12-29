package Pattern;
//1
//12
//123
//1234
//12345

public class Pattern4 {
    static void printpattern(int n){
        for(int i = 1;i <= n;i++){
            for(int j = 1;j <= i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printpattern(5);
        
    }    
}
