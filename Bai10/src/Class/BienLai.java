package Class;
import java.util.Scanner;
public class BienLai extends KhachHang {
	// Thuoc tinh
	private int chiSoMoi224;
	private int chiSoCu224;
	private double tien224;
	public BienLai() {

	}
	public BienLai(int chiSoMoi224, int chiSoCu224, double tien224) {
		this.chiSoMoi224 = chiSoMoi224;
		this.chiSoCu224 = chiSoCu224;
		this.tien224 = tien224;
	}

	public BienLai(String tenChuHo224, int chiSoMoi224, int chiSoCu224, double tien224) {
		this.tenChuHo224 = tenChuHo224;
		this.chiSoMoi224 = chiSoMoi224;
		this.chiSoCu224 = chiSoCu224;
		this.tien224 = tien224;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi224 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu224 = sc.nextInt();
		sc.nextLine();
		tien224 = (chiSoMoi224 - chiSoCu224) * 750;
	}

	// Ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi224);
		System.out.println("\tChi so cu: " + chiSoCu224);
		System.out.println("\tTien: : " + tien224);
	}
}
