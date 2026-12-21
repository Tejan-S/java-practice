public class Bas1{
    public static  void main(String[]args){

        //ADDING OF TWO NUMBERS
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println(" sum "+ sum );


        //ALL BASIC DATATYPES
        int age = 14;
        double marks = 76.8;
        char grade = 'A';
        String name = "tejan";
        boolean passward = true;
        System.out.println(age +" " + grade+" " + marks +" "+ name +" "+ passward);


        //ARITHMETIC OPERATION
        int x = 10;
        int y = 2;
        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(x / y);//quotient
        System.out.println(x % y);//remainder
        System.out.println((double) x / y);

        //INCREMENT(PRE AND POST)
        int z = 5;
        int e = z++;//post increment(use the current value first then increase a by 1)
        int f = ++z;//pre increment(increment a by 1 first then use the new value)
        System.out.println(z+" "+e+" "+f);


        //TYPE CASTING
        double d = 9.99;//double to int
        int i = (int)d;

        int o = 65;//int to char
        char ch = (char) o;

        byte big = (byte) 130;//int to byte

        System.out.println(i);
        System.out.println(ch);
        System.out.println(big);




        //STRING CONCATENATION TRAPS
        System.out.println(1+2+"java"); //3java
        System.out.println("java"+1+2); //java12
        System.out.println('A'+1); //66
        System.out.println(" "+'A'+1); //A1


        //SWAPPING TWO VARIABLES
        int m = 10;
        int q = 20;
        int temp = m;
          m = q;
          q = temp;
        System.out.println(m+" "+q);



        //COMPOUND ASSIGNMENT OPERATORS
        int n = 10;               
         n += 5;
         n -= 3;
         n *= 2;
         n /= 5;
         n %= 3;
     System.out.println(n);  
                                                        //  nt n = 10;			10
                                                       //n += 5;	n = n + 5	10 + 5	15
                                                      //n -= 3;	n = n - 3	15 - 3	12
                                                     //n *= 2;	n = n * 2	12 × 2	24
                                                    //n /= 5;	n = n / 5	24 / 5	4
                                                   //n %= 3;	n = n % 3	24... no, 4 % 3	  1


    //TOKEN IDENTIFICATION
    //int total = price * qty + 5;  //int | total | = | price | * | qty | + | 5 | ;
   // System.out.println("hi");

    
   // INTEGER OVERFLOW
      int max = Integer.MAX_VALUE;
    System.out.println(max);
    System.out.println(max + 1);

    }
}