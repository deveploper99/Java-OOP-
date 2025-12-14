import java.util.Scanner;

public class Challenge_3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to Challenge #2:");
        System.out.print("Enter your First number: ");
        int num1 = input.nextInt();

        System.out.print("Enter your First number: ");
        int num2 = input.nextInt();

        num1 = num1+num2;
        num2 = num1-num2;
        num1 = num1-num2;
        System.out.println("Your Value: "+num1);
        System.out.println("Your Value: "+num2);



    }
}