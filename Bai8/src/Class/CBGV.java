package Class;
import java.util.Scanner;
public class CBGV extends Nguoi {
	private double luongCung224;
	private double thuong224;
	private double phat224;
	private double luongThucLinh224;
	public CBGV() {

	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap luong cung: ");
		luongCung224 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap thuong: ");
		thuong224 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap phat: ");
		phat224 = sc.nextDouble();
		sc.nextLine();

		// tinh luong
		luongThucLinh224 = luongCung224 + thuong224 - phat224;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLuong cung: " + luongCung224);
		System.out.println("\tThuong: " + thuong224);
		System.out.println("\tPhat: " + phat224);
		System.out.println("\tLuong thuc linh: " + luongThucLinh224);
	}

	// ham lay ra thong tin ve luong thuc linh
	public double getLuongThucLinh() {
		return luongThucLinh224;
	}
}
