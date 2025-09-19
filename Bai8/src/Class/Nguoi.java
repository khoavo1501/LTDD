package Class;
import java.util.Scanner;
public class Nguoi {
	// thuoc tinh
	protected String hoTen224;
	protected String ngaySinh224;
	protected String queQuan224;
	public Nguoi() {

	}
	public Nguoi(String hoTen224, String ngaySinh224, String queQuan224) {
		this.hoTen224 = hoTen224;
		this.ngaySinh224 = ngaySinh224;
		this.queQuan224 = queQuan224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen224 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh224 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan224 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen224);
		System.out.println("\tNgay sinh: " + ngaySinh224);
		System.out.println("\tQue quan: " + queQuan224);
	}
}
