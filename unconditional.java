import java.util.Scanner;

/**
 * Write a description of class unconditional here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class unconditional
{
    public static void main(String[] args){
        System.out.println("Give me range");
        Scanner input= new Scanner(System.in);
        int range= input.nextInt();
        
        for(int i=1; i<=10; i++){
            if(i % 2 ==1){
            continue;
        }
            System.out.println(i);
            
        }
    }
}