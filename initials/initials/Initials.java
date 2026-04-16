

package initials.initials;
import java.util.Scanner;
public class Initials{
    public static void main(String[] args){
        
        String first,second,third;
        Scanner inputDevice= new Scanner(System.in);
        System.out.println("Enter your first initial:");
        first= inputDevice.next();
        System.out.println("Enter your second initial:");
        second= inputDevice.next();
        System.out.println("Enter your third initial:");
        third= inputDevice.next();
        System.out.println(first+"." +second+ "." +third);
    }
}

