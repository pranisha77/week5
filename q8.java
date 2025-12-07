import java.util.Scanner;

/**
 * Write a description of class q8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q8
{ public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a number");
    int num= sc.nextInt();
    for(int i=1; i<=10; i++){
        int table= num*i;
        System.out.println(num+ "*" +i+ "="+table);
        
    }
}
}