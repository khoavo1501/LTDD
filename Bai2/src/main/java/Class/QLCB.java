package Class;
import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CanBo> dscb;
    public QLCB(){
        dscb=new ArrayList<CanBo>(10);
    }
    public void themCanBo(CanBo cb){
        dscb.add(cb);    }
    public void nhapDanhSach(Scanner sc){
        CanBo cb;
        System.out.print("Nhap vao so luong can bo: ");
        int n=sc.nextInt();
        sc.nextLine();        
        System.out.println("Nhap thong tin chi tiet: ");
        for(int i=0;i<n;i++){
            System.out.println("Lan thu nhap: "+(i+1)+":");
            System.out.println("Chon lcan bo (1-KySu ; 2-NhanVien ; 3-CongNhan): ");
            int chon224=sc.nextInt();
            sc.nextLine();
            cb=new CanBo();            
            switch (chon224) {
                case 1:
                    cb=new KySu();
                    break;
                case 2:
                    cb=new NhanVien();
                    break;
                case 3:
                    cb=new CongNhan();
                    break;
                    
                default:
                    cb=new KySu();             
            }
            cb.nhapThongTin(sc);
            themCanBo(cb);
        }
    }
    public void timKiemCanBo(String hoTen224){
        for(CanBo cb : dscb){
            if(hoTen224.equals(cb.getHoTen())){
                cb.hienThiThongTin();
            }
        }
    }
}
