
package Class;

import java.util.Scanner;

public class CongNhan extends CanBo {
    //thuoc tinh
    private String bac224;
   
    //phuong thuc
    //ham khoi tao khong doi
    public CongNhan(){
    }
    
    //ham khoi tao co doi
    public CongNhan(String hoTen224,String ngaySinh224,String gioiTinh224,String diaChi224,String nganhDaoTao224){
        super(hoTen224,ngaySinh224,gioiTinh224,diaChi224);
        this.bac224=bac224;
    }
    
    //Ham nhap
    public void nhapThongTin(Scanner sc){
      super.nhapThongTin(sc);
      System.out.print("\tNhap bac: ");
      bac224=sc.nextLine();
    }
    
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("\tBac: "+bac224);
    }
}
