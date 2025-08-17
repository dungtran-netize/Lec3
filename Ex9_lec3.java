package fc1_code;
import java.util.Scanner;
public class Ex9_lec3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap tuoi: ");
        int tuoi = sc.nextInt();
        String u = sc.nextLine();

        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();

        System.out.println("Ten: " + ten + ", Tuoi: " + tuoi);

        sc.close();
    }
}
