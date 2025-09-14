import java.util.ArrayList;
import java.util.Scanner;

class QuanLySach {
    private ArrayList<TaiLieu> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Nhập tài liệu
    public void nhapTaiLieu() {
        System.out.println("Chon loai tai lieu (1: SSach, 2: TTap chi, 3: BBao): ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Ma tai lieu: ");
        String ma = sc.nextLine();
        System.out.print("Nha xuat ban: ");
        String nxb = sc.nextLine();
        System.out.print("So ban phat hanh: ");
        int soBan = Integer.parseInt(sc.nextLine());

        switch (loai) {
            case 1:
                System.out.print("TTen tac gia: ");
                String tg = sc.nextLine();
                System.out.print("So trang: ");
                int trang = Integer.parseInt(sc.nextLine());
                danhSach.add(new Sach(ma, nxb, soBan, tg, trang));
                break;
            case 2:
                System.out.print("So phat hanh: ");
                int soPH = Integer.parseInt(sc.nextLine());
                System.out.print("Thang phat hanh: ");
                int thangPH = Integer.parseInt(sc.nextLine());
                danhSach.add(new TapChi(ma, nxb, soBan, soPH, thangPH));
                break;
            case 3:
                System.out.print("Ngay phat hanh: ");
                String ngay = sc.nextLine();
                danhSach.add(new Bao(ma, nxb, soBan, ngay));
                break;
            default:
                System.out.println("Loai khong hop le!");
        }
    }

    // Tìm kiếm theo mã
    public void timTheoMa(String ma) {
        for (TaiLieu tl : danhSach) {
            if (tl.getMaTL().equalsIgnoreCase(ma)) {
                tl.hienThiThongTin();
                return;
            }
        }
        System.out.println("Khong tim thay tai lieu co ma: " + ma);
    }

    // Tìm kiếm theo loại
    public void timTheoLoai(String loai) {
        for (TaiLieu tl : danhSach) {
            if ((loai.equalsIgnoreCase("sach") && tl instanceof Sach) ||
                    (loai.equalsIgnoreCase("tapchi") && tl instanceof TapChi) ||
                    (loai.equalsIgnoreCase("bao") && tl instanceof Bao)) {
                tl.hienThiThongTin();
                System.out.println("----------------");
            }
        }
    }

    // Hiển thị tất cả
    public void hienThiTatCa() {
        for (TaiLieu tl : danhSach) {
            tl.hienThiThongTin();
            System.out.println("----------------");
        }
    }
}
