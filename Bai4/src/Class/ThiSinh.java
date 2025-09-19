package Class;
import java.util.Scanner;
public class ThiSinh {
	// thuoc tinh
	private int soBD224;
	private String hoTen224;
	private String diaChi224;
	private String dienUuTien224;
	public ThiSinh() {
	}
	public ThiSinh(int soBD224, String hoTen224, String diaChi224, String dienUuTien224) {
		this.soBD224 = soBD224;
		this.hoTen224 = hoTen224;
		this.diaChi224 = diaChi224;
		this.dienUuTien224 = dienUuTien224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so bao danh: ");
		soBD224 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen224 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi224 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien224 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD224);
		System.out.println("\tHo ten: " + hoTen224);
		System.out.println("\tDia chi: " + diaChi224);
		System.out.println("\tDien uu tien: " + dienUuTien224);
	}   
	public int getSoBD() {
		return soBD224;
	}
}
