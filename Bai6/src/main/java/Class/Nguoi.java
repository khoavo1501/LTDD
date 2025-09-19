package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
    protected String hoTen224;
    protected Date ngSinh224;
    protected int CMND224;
    public Nguoi(){
    }
    public Nguoi( String hoTen224,Date ngSinh224,int CMND224 ){
        this.hoTen224=hoTen224;
        this.ngSinh224=ngSinh224;
        this.CMND224=CMND224;
    }
    public void nhapThongTin(Scanner sc)       {
        System.out.print("\t Nhap ho ten:");  
        hoTen224=sc.nextLine();
        System.out.print("\t Nhap ngay sinh:");
        String strDate=sc.nextLine();
        ngSinh224=strToDate(strDate);
        System.out.print("\t Nhap CMND:");
        CMND224=sc.nextInt();
    }   
    private Date strToDate(String strDate){
        Date date= null;
        SimpleDateFormat spf= new SimpleDateFormat("dd-MM-yyyy");
        try{
            date=spf.parse(strDate);
        } catch (ParseException e){
            System.out.println("Loi dinh dang ngay thang!!");
        }
        return date;
    }
    public void hienThiThongTin() {
    System.out.println("\tHo ten: " + hoTen224);
    System.out.println("\tNgay sinh: " + ngSinh224);
    System.out.println("\tHo ten: " + hoTen224);
    }   
    public int getCMND224(){
        return CMND224;
    }
}
