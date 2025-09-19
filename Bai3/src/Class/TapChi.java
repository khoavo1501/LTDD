package Class;
import java.util.Scanner;
public class TapChi extends TaiLieu {
	// thuoc tinh
	private int soPhatHanh224;
	private int thangPhatHanh224;
	public TapChi() {
	}
	public TapChi(String maTaiLieu, String tenNXB, int soBanPhatHanh, int soPhatHanh224, int thangPhatHanh224) {
		super(maTaiLieu, tenNXB, soBanPhatHanh);
		this.soPhatHanh224 = soBanPhatHanh;
		this.thangPhatHanh224 = thangPhatHanh224;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap so phat hanh: ");
		soPhatHanh224 = sc.nextInt();
		System.out.print("\tNhap thang phat hanh: ");
		thangPhatHanh224 = sc.nextInt();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo phat hanh: " + soPhatHanh224);
		System.out.println("\tThang phat hanh: " + thangPhatHanh224);
	}
}
