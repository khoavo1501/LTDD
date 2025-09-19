
package Class;

import java.util.Scanner;
public class NhanVien extends CanBo {
    //Thuoc tinh
    private String congViec224;
    
            
    // Phuong thuc
    //Ham khoi tao khong doi
    public NhanVien(){       
    }
    //Ham khoi tao co doi
    public NhanVien(String hoTen224,String ngaySinh224,String gioiTinh224,String diaChi224){
        super(hoTen224,ngaySinh224,gioiTinh224,diaChi224);
        this.congViec224=congViec224;
    }
    
    //Ham nhap
    public void nhapThongTin(Scanner sc){
        super .nhapThongTin(sc);
        System.out.print("\tNhap cong viec: ");
        congViec224=sc.nextLine();
    }
    
    //Ham hien thi
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tCong viec: "+congViec224);
    }
}


