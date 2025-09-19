package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class KhachSan {
    private ArrayList<KhachTro> ds224;
    public KhachSan() {
        ds224 = new ArrayList<KhachTro>(10);
    }
    public void themKhachTro(KhachTro kt) {
        ds224.add(kt);
    }
public void nhapDanhSach(Scanner sc) {
    KhachTro khach;

    System.out.print("Nhap vao so luong khach: ");
    int n = sc.nextInt();
    sc.nextLine();

    System.out.println("Nhap vao thong tin khach tro:");
    for (int i = 0; i < n; i++) {
        System.out.println("Khach tro thu " + (i + 1) + " la:");
        khach = new KhachTro();
        khach.nhapThongTin(sc);
        themKhachTro(khach);
    }
}
public void hienThiDanhSach() {
    for (KhachTro khach : ds224) {
        khach.hienThiThongTin();
    }
}
public double tinhTien(int CMND224) {
    double tien = 0;

    for (KhachTro khach : ds224) {
        if (khach.getCMND224() == CMND224) {
            tien = khach.getSoNgayTro() * khach.getGiaPhong();
        }
    }
    return tien;
}

}

