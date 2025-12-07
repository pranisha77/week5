
/**
 * Write a description of class q3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3
{ public static void main(String[] args){
    int sum=0;
    int i=1;
    int sq=0;
    do {
        
        sq= i*i;
        i= i+1;
        sum= sum+sq;
        
    } while (i<=10);
    System.out.println("The sum of square of first 10 natural numbers are " +sum);
}
}
