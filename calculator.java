//Create a Java Program that takes user input and performs basic calculations(+,-,*,/) in a console environment.
import java.util.*;
class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your first number:");
        int a=sc.nextInt();
        System.out.print("Enter your second number:");
        int b=sc.nextInt();
        System.out.print("If 1 is printed it will be Addition \n If 2 is printed it will be Substraction \n If 3 is printed it will be Multiplication \n If 4 is printed it will be Division\n Choose any one option :");
        int ch=sc.nextInt();
        switch(ch) {
            //Addition
            case 1:
                int sum=a+b;
                System.out.print("Addition is:"+sum);
                    break;
            //Substraction
                case 2:
                int sub=a-b;
                System.out.print("Substraction is:"+sub);
                    break;
            //Multiplication
                case 3:
                int mul=a*b;
                System.out.print("Multiplication is:"+mul);
                    break;
            //Division
                case 4:
                int div=a/b;
                System.out.print("Division is:"+div);
                default:
        }
    }
}