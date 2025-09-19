package Class;

import java.util.Scanner;

public class KhachHang {
	// Thuoc tinh
	protected String tenChuHo224;
	protected int soNha224;
	protected String maCongTo224;
	public KhachHang() {
	}
	public KhachHang(String tenChuHo224, int soNha224, String maCongTo224) {
		this.tenChuHo224 = tenChuHo224;
		this.soNha224 = soNha224;
		this.maCongTo224 = maCongTo224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo224 = sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha224 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo224 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo224);
		System.out.println("\tSo nha: " + soNha224);
		System.out.println("\tMa cong to: " + maCongTo224);
	}
}
