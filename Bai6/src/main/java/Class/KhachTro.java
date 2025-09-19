package Class;
import java.util.Scanner;
public class KhachTro extends Nguoi{
    private int soNgayTro224;
    private String loaiPhong224;
    private double giaPhong224;
    
    public KhachTro(){
       
    }
    public KhachTro(String hoTen224,int CMND224,int soNgayTro224,String loaiPhong224,Double giaPhong224 ){
        this.hoTen224=hoTen224;
        this.CMND224=CMND224;
        this.soNgayTro224=soNgayTro224;
        this.loaiPhong224=loaiPhong224;
        this.giaPhong224=giaPhong224;
    }
    // ham nhap
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);

        System.out.print("\tNhap so ngay tro: ");
        soNgayTro224 = sc.nextInt(); 
        sc.nextLine();
        System.out.print("\tNhap loai phong: ");
        loaiPhong224 = sc.nextLine(); 
        System.out.print("\tNhap gia phong: ");
        giaPhong224 = sc.nextDouble(); 
        sc.nextLine();
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\tSo ngay tro: " + soNgayTro224);
        System.out.println("\tLoai phong: " + loaiPhong224);
        System.out.println("\tGia phong: " + giaPhong224);
    }
    public int getSoNgayTro(){
        return soNgayTro224;
    }
    public Double getGiaPhong(){
        return giaPhong224;
    }
}
