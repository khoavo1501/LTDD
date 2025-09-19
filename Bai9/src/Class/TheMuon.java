package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {
	// thuoc tinh
	private int soMuon224;
	private Date ngayMuon224;
	private Date hanTra224;
	private String soHieu224;

	// phuong thuc
	// ham khoi tao khong doi so
	public TheMuon() {

	}

	// ham khoi tao co doi so
	public TheMuon(int soMuon224, Date ngayMuon224, String soHieu224) {
		this.soMuon224 = soMuon224;
		this.ngayMuon224 = ngayMuon224;
		this.soHieu224 = soHieu224;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so muon: ");
		soMuon224 = sc.nextInt();
		sc.nextLine();

		System.out.print("\tNhap ngay muon: ");
		String strNgayMuon = sc.nextLine();
		ngayMuon224 = strToDate(strNgayMuon);

		String strNgayTra = "31-12-2020";
		hanTra224 = strToDate(strNgayTra);

		System.out.println("\tNhap so hieu: ");
		soHieu224 = sc.nextLine();
	}

	private Date strToDate(String strNgayMuon) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date = sdf.parse(strNgayMuon);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo phieu muon: " + soMuon224);
		System.out.println("\tNgay muon: " + ngayMuon224);
		System.out.println("\tHan tra: " + hanTra224);
		System.out.println("\tSo hieu: " + soHieu224);
	}

	// ham lay ra thong tin ve han tra
	public Date getHanTra() {
		return hanTra224;
	}
}
