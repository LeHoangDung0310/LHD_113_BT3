import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLySach ql = new QuanLySach();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("----- MENU -----");
            System.out.println("1. Nhap tai lieu moi");
            System.out.println("2. TTim kiem theo ma");
            System.out.println("3. TTim kiem theo loai");
            System.out.println("4. Hien thi tat ca");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ql.nhapTaiLieu();
                    break;
                case 2:
                    System.out.print("Nhap ma tai lieu: ");
                    String ma = sc.nextLine();
                    ql.timTheoMa(ma);
                    break;
                case 3:
                    System.out.print("Nhap loai (sach/tapchi/bao): ");
                    String loai = sc.nextLine();
                    ql.timTheoLoai(loai);
                    break;
                case 4:
                    ql.hienThiTatCa();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Chon sai!");
            }
        }
    }
}
