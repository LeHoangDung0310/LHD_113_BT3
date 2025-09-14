class TaiLieu {
    private String maTL;
    private String nhaXB;
    private int soBanPH;

    public TaiLieu(String maTL, String nhaXB, int soBanPH) {
        this.maTL = maTL;
        this.nhaXB = nhaXB;
        this.soBanPH = soBanPH;
    }

    public String getMaTL() {
        return maTL;
    }

    public void setMaTL(String maTL) {
        this.maTL = maTL;
    }

    public String getNhaXB() {
        return nhaXB;
    }

    public void setNhaXB(String nhaXB) {
        this.nhaXB = nhaXB;
    }

    public int getSoBanPH() {
        return soBanPH;
    }

    public void setSoBanPH(int soBanPH) {
        this.soBanPH = soBanPH;
    }

    public void hienThiThongTin() {
        System.out.println("Ma tai lieu: " + maTL);
        System.out.println("Nha xuat ban: " + nhaXB);
        System.out.println("So ban phat hanh: " + soBanPH);
    }
}
