package Pattern;
//12345
//1234
//123
//12
//1

public class Pattern5 {

    static void printpattern(int n){

        for(int i = 1;i <= n;i++){
            for(int j = 1;j <= n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printpattern(5);
        
    }    
}

    

