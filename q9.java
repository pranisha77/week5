import java.util.Scanner;

/**
 * Write a description of class q9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q9
{ public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a number to reverse");
    int num= sc.nextInt();
    int reversed=0;
    int temp= num;
    while(temp!=0){
        int digit= temp%10;
        reversed=reversed*10+digit;
        temp=temp/10;
        
    } 
    System.out.println("Original number"+num);
    System.out.println("Reversed number is "+reversed);
    
}
}