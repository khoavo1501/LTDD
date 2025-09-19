package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen224;
	protected Date ngaySinh224;
	protected String queQuan224;
	public Nguoi() {
	}
	public Nguoi(String hoTen, Date ngaySinh, String queQuan) {
		this.hoTen224 = hoTen224;
		this.ngaySinh224 = ngaySinh224;
		this.queQuan224 = queQuan224;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen224 = sc.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh224= strToDate(strDate);

		System.out.print("\tNhap que quan: ");
		queQuan224 = sc.nextLine();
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
	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen224);
		System.out.println("\tNgay sinh: " + ngaySinh224);
		System.out.println("\tQue quan: " + queQuan224);
	}

	// ham lay ra que quan
	public String getQueQuan() {
		return queQuan224;
	}

	// ham lay ra thong tin ve ngay sinh
	public Date getNgaySinh() {
		return ngaySinh224;
	}
}

