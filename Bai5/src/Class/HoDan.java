package Class;
import java.util.Date;
import java.util.Scanner;
public class HoDan extends Nguoi {
	private int soNguoi224;
	private int soNha224;
	private Nguoi[] list; // list la mang danh sach chua cac thanh vien trong ho
	public HoDan() {
		list = new Nguoi[10];
	}
	public HoDan(String hoTen, Date ngaySinh, String ngheNghiep, int soNguoi224, int soNha224) {
		super(hoTen, ngaySinh, ngheNghiep);
		this.soNguoi224 = soNguoi224;
		this.soNha224 = soNha224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so nguoi: ");
		soNguoi224 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha224 = sc.nextInt();
		sc.nextLine();
		System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi224; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list[i] = new Nguoi();
			list[i].nhapThongTin(sc);
		}
	}
	public void hienThiThongTin() {
		System.out.println("\tSo nguoi: " + soNguoi224);
		System.out.println("\tSo nha: " + soNha224);
		System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
		for (int i = 0; i < soNguoi224; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list[i].hienThiThongTin();
		}
	}
	public Nguoi[] getList() {
		return list;
	}
	public int getSoNguoi() {
		return soNguoi224;
	}
}
