import java.util.Scanner;

public class Challenge_2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to Challenge #2:");
        System.out.print("Enter your number: ");

        int number = input.nextInt();
        int cond = number/2;
        if (cond*2==number){
            System.out.println("Even Number: "+number);
        }else System.out.println("Odd Number: "+number);
    }
}
