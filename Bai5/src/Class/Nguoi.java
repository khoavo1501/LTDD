package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	private String hoTen224;
	private Date ngaySinh224;
	private String ngheNghiep224;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen224, Date ngaySinh224, String ngheNghiep224) {
		this.hoTen224 = hoTen224;
		this.ngaySinh224 = ngaySinh224;
		this.ngheNghiep224 = ngheNghiep224;
	}

	// nhap cac thong tung nguoi trong ho gia dinh
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen224 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh224 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep224 = sc.nextLine();
	}
	private Date strToDate(String strDate) {
		Date date = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}
		return date;
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen224);
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh224));
		System.out.println("\tNghe nghiep: " + ngheNghiep224);
	}
	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String strDate = sdf.format(date);
		return strDate;
	}
	public Date getNgaySinh() {
		return ngaySinh224;
	}
}
