package Class;
import java.util.Scanner;
public class TaiLieu {
	// thuoc tinh
	private String maTaiLieu224;
	private String tenNXB224;
	private int soBanPhatHanh224;
	public TaiLieu() {
	}
	public TaiLieu(String maTaiLieu224, String tenNXB224, int soBanPhatHanh224) {
		this.maTaiLieu224 = maTaiLieu224;
		this.tenNXB224 = tenNXB224;
		this.soBanPhatHanh224 = soBanPhatHanh224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ma tai lieu: ");
		maTaiLieu224 = sc.nextLine();
		System.out.print("\tNhap ten nha xuat ban: ");
		tenNXB224 = sc.nextLine();
		System.out.print("\tNhap so ban phat hanh: ");
		soBanPhatHanh224 = sc.nextInt();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tMa tai lieu: " + maTaiLieu224);
		System.out.println("\tTen nha xuat ban: " + tenNXB224);
		System.out.println("\tSo ban phat hanh: " + soBanPhatHanh224);
	}
	public String getMaTaiLieu() {
		return maTaiLieu224;
	}
}
