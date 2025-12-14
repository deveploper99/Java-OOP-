
import java.util.Scanner;

public class Addition {
    public static void main(String[]args){

        Scanner input = new Scanner(System.in);
        System.out.println("welcome to adition calculator:");

        System.out.print("Please Enter First Number:" );
        int num1 = input.nextInt();
        System.out.print("Please Enter second Number:" );
        int num2 = input.nextInt();

        int sum = num1 + num2;
        System.out.println("Your Results is :"+sum);


//        num1 = num1+num2;
//        num2 = num1-num2;
//        System.out.println("Your Results is :"+num2);


    }
}
