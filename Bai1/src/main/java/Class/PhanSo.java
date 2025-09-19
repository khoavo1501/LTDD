package Class;
import java.util.Scanner;

public class PhanSo {
    //Thuộc tính (bao đóng)
    private int tuSo224;
    private int mauSo224;
    
    
    //Phương thức
    //Hàm khởi tạo không đối
    public PhanSo(){
        tuSo224 = 0;
        mauSo224 = 1;
    }
    
    //Hàm khởi tạo có đối
    public PhanSo(int tuSo224,int mauSo224){
        this.tuSo224 = tuSo224;
        this.mauSo224 = mauSo224;
    }
    public void NhapPS(Scanner sc){
        int a224;
        int b224;
        do{
            System.out.println("\nNhap vao tu so: ");
            a224 = sc.nextInt();
            
            System.out.println("\nNhap vao mau so: ");
            b224 = sc.nextInt();
            
            //Check
            if(b224 == 0){
                System.out.println("\nLoi! Mau so khong duoc bang 0.Nhap lai!");
            }else{
                tuSo224 = a224;
                mauSo224 =b224;
            }
        }
        while(b224 == 0);
    }
       public void Xuat(){
        if(tuSo224 * mauSo224 < 0){
            System.out.println("\t-" +Math.abs(tuSo224) + "/" +Math.abs(mauSo224));
        }else{
            System.out.println("\t"+Math.abs(tuSo224) + "/" +Math.abs(mauSo224));
        }
       }
       
       //Hàm cộng
       public PhanSo CongPS(PhanSo ps2){
           int a224 = tuSo224*ps2.mauSo224 + ps2.tuSo224*mauSo224;
           int b224 = mauSo224 * ps2.mauSo224;
           
           return new PhanSo(a224,b224);
       }
       
       //Hàm nhân
       public PhanSo NhanPS(PhanSo ps2){
           int a224 = tuSo224*ps2.tuSo224;
           int b224 = mauSo224*ps2.mauSo224;
           
           return new PhanSo(a224,b224);
       }
       
       //Hàm chia 
       public PhanSo ChiaPS(PhanSo ps2){
           int a224 = tuSo224*ps2.mauSo224;
           int b224 = mauSo224*ps2.tuSo224;
           
           return new PhanSo(a224,b224);
       }
       
       //Hàm tìm USCLN
       private int timUSCLN(int a224 , int b224){
           int r224 = a224%b224;
           
           while(r224!=0){
               a224=b224;
               b224=r224;
               r224=a224%b224;
           }
           return b224;
       }
       
       //Hàm kiểm tra phân số tối giản hay chưa
       public boolean kiemTraToiGian(){
           if(timUSCLN(tuSo224,mauSo224) == 1){
               return true;
           }
           return false;
       }
       
       //Hàm tối giản 
       public void toiGianPS(){
           int x224 = timUSCLN(tuSo224,mauSo224);
           
           tuSo224/=x224;
           mauSo224/=x224;
       }
    }

