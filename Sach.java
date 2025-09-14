class Sach extends TaiLieu {
    private String tenTacGia;
    private int soTrang;

    public Sach(String maTL, String nhaXB, int soBanPH, String tenTacGia, int soTrang) {
        super(maTL, nhaXB, soBanPH);
        this.tenTacGia = tenTacGia;
        this.soTrang = soTrang;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("TTac gia: " + tenTacGia);
        System.out.println("So trang: " + soTrang);
    }
}