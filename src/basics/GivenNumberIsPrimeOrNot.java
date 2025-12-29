package basics;

import java.util.Scanner;

public class GivenNumberIsPrimeOrNot {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//       isPrimeNUmber();
        GivenNumberIsPrimeOrNot givenNumberIsPrimeOrNot = new GivenNumberIsPrimeOrNot();

        int number = in.nextInt();
        int count = 0;
        for(int  i = 2; i * i <= number; i++){
            if(number % i == 0){
                count++;
                break;

            }
        }
        if(count == 0){
            System.out.println("prime number");
        }else{
            System.out.println("not a prime number.. ");
        }



    }

   public static void isPrimeNUmber(){
       Scanner in = new Scanner(System.in);
        int number = in.nextInt();
        boolean numberPrime = true;
        if (number <= 1) {
            System.out.println("number is not a prime number...");
            return;
        }

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                numberPrime = false;
                break;
            }
        }

        if (numberPrime) {
            System.out.println("number is prime number ...");
        } else {
            System.out.println("number is not a prime number...");
        }
    }
}
