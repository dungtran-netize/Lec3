
package fc1_code;
import java.util.Scanner;
public class Ex10_lec3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  
        sc.useDelimiter(",");
        System.out.println("nhap so: ");
        while (sc.hasNextInt()) {
            int so = sc.nextInt();
            System.out.println("So: " + so);
        }
       sc.close();
    }
    
}
