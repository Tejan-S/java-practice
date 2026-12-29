package Pattern;

//* * * * 
//* * * *  
//* * * *  
//* * * *  

public class Pattern1 {
    static void printpattern(int size){

        for(int i = 0;i < size;i++){
            for(int j = 0;j < size ;j++){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
    public static void main(String[] args) {
        printpattern(4);
    }
    
}
