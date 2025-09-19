package Class;
import java.util.Scanner;
public class HocSinh extends Nguoi {
	private String lop224;
	private String khoHoc224;
	private String kyHoc224;
	public HocSinh() {
	}
	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen224 = hoTen224;
		this.lop224 = lop224;
		this.khoHoc224 = khoHoc224;
		this.kyHoc224 = kyHoc224;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap lop: ");
		lop224 = sc.nextLine();

		System.out.print("\tNhap khoa hoc: ");
		khoHoc224 = sc.nextLine();

		System.out.print("\tNhap ky hoc: ");
		kyHoc224 = sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLop: " + lop224);
		System.out.println("\tKhoa hoc: " + khoHoc224);
		System.out.println("\tKy hoc: " + kyHoc224);
	}
	public String getLop() {
		return lop224;
	}
}
