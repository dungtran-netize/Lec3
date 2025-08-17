
package fc1_code;
import java.util.Scanner;
public class Ex11_lec3 { 
    String MSV;
    String ten;
    String ngaySinh;
    String chuyenNganh;
    float gpa;
    public static void nhap(){
    Scanner sc = new Scanner(System.in);
        System.out.print("nhap ma sinh vien: ");
        String MSV = sc.nextLine();
        System.out.println("nhap ho va ten: ");
        String ten = sc.nextLine();
        System.out.println("nhap ngay sinh: ");
        String ngaySinh = sc.nextLine();
        System.out.println("nhap chuyen nganh: ");
        String chuyenNganh = sc.nextLine();
        System.out.println("nhap GPA: ");
        float gpa = sc.nextFloat();
}
    public void hienThi() {
        System.out.println("Ma SV: " + MSV);
        System.out.println("Ten: " + ten);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Chuyen nganh: " + chuyenNganh);
        System.out.println("GPA: " + gpa);
    }
    public static void main(String[] args) {
        Ex11_lec3 sv = new Ex11_lec3();  
        sv.nhap();                       
        sv.hienThi(); 
    }
}
