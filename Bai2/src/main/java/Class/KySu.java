
package Class;

import java.util.Scanner;

public class KySu extends CanBo {
    //thuoc tinh
    private String nganhDaoTao224;
    //phuong thuc
    //Ham khoi tao khong doi
    public KySu(){
        
    }
    
    //Ham khoi tao co doi
    public KySu(String hoTen224,String ngaySinh224,String gioiTinh224,String diaChi224,String nganhDaoTao224){
        super(hoTen224,ngaySinh224,gioiTinh224,diaChi224);
        this.nganhDaoTao224=nganhDaoTao224;
    }
    
    public void nhapThongTin(Scanner sc){
        super.nhapThongTin(sc);
        System.out.print("\tNhap nhanh dao tao: ");
        nganhDaoTao224=sc.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tNganh dao tao: "+nganhDaoTao224);
        
    }
}
