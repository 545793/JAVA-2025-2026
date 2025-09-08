
/**
 * Add Program description
 * 
 * @Charita Sree Potluri
 * @version1
 * @September7,2025
 */
public class Imprecision
{
       public static void main (String[] args){
        //create double vars for y and z
        double x=12345.6789e200;
        double y = 1/x;  //see lab
        double z = x*y;  //see lab
      
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of z-1 is: " + (1-z));
    }
}