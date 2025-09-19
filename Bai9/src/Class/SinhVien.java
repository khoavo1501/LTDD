package Class;
import java.util.Scanner;
public class SinhVien {
	protected String hoTen224;
	protected String maSV224;
	protected String ngaySinh224;
	protected String lop224;
	public SinhVien() {
	}
	public SinhVien(String hoTen224, String maSV224, String ngaySinh224, String lop224) {
		this.hoTen224 = hoTen224;
		this.maSV224 = maSV224;
		this.ngaySinh224 = ngaySinh224;
		this.lop224 = lop224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen224 = sc.nextLine();

		System.out.print("\tNhap ma sinh vien: ");
		maSV224 = sc.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		ngaySinh224 = sc.nextLine();

		System.out.print("\tNhap lop: ");
		lop224 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen224);
		System.out.println("\tNgay sinh: " + ngaySinh224);
		System.out.println("\tMa sinh vien: " + maSV224);
		System.out.println("\tLop: " + lop224);
	}
}
