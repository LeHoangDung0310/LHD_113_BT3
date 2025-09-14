class Bao extends TaiLieu {
    private String ngayPhatHanh;

    public Bao(String maTL, String nhaXB, int soBanPH, String ngayPhatHanh) {
        super(maTL, nhaXB, soBanPH);
        this.ngayPhatHanh = ngayPhatHanh;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngay phat hanh: " + ngayPhatHanh);
    }
}