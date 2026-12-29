package Pattern;
//1
//22
//333
//4444
//55555

public class Pattern6 {
      static void printpattern(int n){

        for(int i = 1;i <= n;i++){
            for(int j = 1;j <= i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printpattern(5);
        
    }    
}
