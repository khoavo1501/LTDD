package Class;
import java.util.Scanner;
public class Sach extends TaiLieu {
	// thuoc tinh
	private String tacGia224;
	private int soTrang224;

	// phuong thuc
	// ham khoi tao khong doi so
	public Sach() {
	}
	// ham khoi tao co doi so
	public Sach(String maTaiLieu, String tenNXB, int soBanPhatHanh, String tacGia224, int soTrang224) {
		super(maTaiLieu, tenNXB, soBanPhatHanh);
		this.tacGia224 = tacGia224;
		this.soTrang224 = soTrang224;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap tac gia: ");
		tacGia224 = sc.nextLine();
		System.out.print("\tNhap so trang: ");
		soTrang224 = sc.nextInt();
		sc.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\ttac gia: " + tacGia224);
		System.out.println("\tSo trang: " + soTrang224);
	}
}
