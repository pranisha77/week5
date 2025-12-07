import java.util.Scanner;

/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{ public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Whelcome to calculator");
    char choice ='y';
    while(choice == 'y' || choice=='Y'){
        System.out.println("Enter two numbers");
        System.out.println("Enter first number");
        int num1= sc.nextInt();
        System.out.println("Enter second number");
        int num2= sc.nextInt();
        System.out.println("Enter operation (+,_,/,*)");
        char operation= sc.next().charAt(0);
        switch(operation){
            case'+':
            int sum= num1+num2;
            System.out.println("The sum is "+sum);
            break;
            case'-':
            int dif= num1-num2;
            System.out.println("The difference is "+dif);
            break;
            case'/':
            int div= num1/num2;
            System.out.println("The division is"+div);
            break;
            case'*':
            int prod= num1*num2;
            System.out.println("The product is"+prod);
             break;
             
            
        }
        
    }
}
}