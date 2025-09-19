package Class;
import java.util.Scanner;

public class CanBo {
        //Thuộc tính
    private String hoTen224;
    private String ngaySinh224;
    private String gioiTinh224;
    private String diaChi224;
    
    //Phuong thuc
    //Ham khoi tao khong doi
    public CanBo(){  
    }
    //Ham khoi tao co doi
    public CanBo(String hoTen224, String ngaySinh224, String gioiTinh224, String diaChi224){
        this.hoTen224 = hoTen224;
        this.ngaySinh224=ngaySinh224;
        this.gioiTinh224=gioiTinh224;
        this.diaChi224=diaChi224;
    }
    //Ham nhap
    public void nhapThongTin(Scanner sc){
        System.out.println("\tNhap ho ten: ");
        hoTen224=sc.nextLine();
        System.out.println("\tNhap ngay sinh (dd/MM/yy): ");
        ngaySinh224=sc.nextLine();
        System.out.println("\tNhap gioi tinh: ");
        gioiTinh224=sc.nextLine();
        System.out.println("\tNhap dia chi: ");
        diaChi224=sc.nextLine();
    }
    //Ham hien thi
    public void hienThiThongTin(){
        System.out.printf("\tHo ten: "+hoTen224);
        System.out.printf("\tNgay sinh: "+ngaySinh224);
        System.out.printf("\tGioi tinh: "+gioiTinh224);
        System.out.printf("\tDia chi: "+diaChi224);
    }
    
    //Ham lay thong tin ho ten
    public String getHoTen(){
        return this.hoTen224;
    }
}
