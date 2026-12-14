package hello.banvemaybay.model;

public class PhuongTien {

    private String maPt;
    private String soHieu;
    private String loaiPt; // "Máy bay" hoặc "Xe khách"
    private int soGhe;

    public PhuongTien() {
    }

    public PhuongTien(String maPt, String soHieu, String loaiPt, int soGhe) {
        this.maPt = maPt;
        this.soHieu = soHieu;
        this.loaiPt = loaiPt;
        this.soGhe = soGhe;
    }

    public String getMaPt() { return maPt; }
    public void setMaPt(String maPt) { this.maPt = maPt; }

    public String getSoHieu() { return soHieu; }
    public void setSoHieu(String soHieu) { this.soHieu = soHieu; }

    public String getLoaiPt() { return loaiPt; }
    public void setLoaiPt(String loaiPt) { this.loaiPt = loaiPt; }

    public int getSoGhe() { return soGhe; }
    public void setSoGhe(int soGhe) { this.soGhe = soGhe; }
}
