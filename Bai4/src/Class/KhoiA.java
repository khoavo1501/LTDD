package Class;
import java.util.Scanner;
public class KhoiA extends ThiSinh {
	// thuoc tinh
	private String mon1224;
	private String mon2224;
	private String mon3224;
	public KhoiA() {
	}

	public KhoiA(String mon1224, String mon2224, String mon3224) {
		this.mon1224 = mon1224;
		this.mon2224 = mon2224;
		this.mon3224 = mon3224;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap mon 1: ");
		mon1224 = sc.nextLine();
		System.out.print("\tNhap mon 2: ");
		mon2224 = sc.nextLine();
		System.out.print("\tNhap mon 3: ");
		mon3224 = sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTo hop mon thi: " + mon1224 + " - " + mon2224 + " - " + mon3224);
	}
}
