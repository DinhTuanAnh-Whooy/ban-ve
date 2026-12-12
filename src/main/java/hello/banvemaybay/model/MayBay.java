package hello.banvemaybay.model;

/**
 * Đối tượng Máy bay (tương ứng bảng may_bay).
 */
public class MayBay {

    private String maMb;
    private String soHieu;
    private String loaiMb;
    private int soGhe;

    public MayBay() {
    }

    public MayBay(String maMb, String soHieu, String loaiMb, int soGhe) {
        this.maMb = maMb;
        this.soHieu = soHieu;
        this.loaiMb = loaiMb;
        this.soGhe = soGhe;
    }

    public String getMaMb() {
        return maMb;
    }

    public void setMaMb(String maMb) {
        this.maMb = maMb;
    }

    public String getSoHieu() {
        return soHieu;
    }

    public void setSoHieu(String soHieu) {
        this.soHieu = soHieu;
    }

    public String getLoaiMb() {
        return loaiMb;
    }

    public void setLoaiMb(String loaiMb) {
        this.loaiMb = loaiMb;
    }

    public int getSoGhe() {
        return soGhe;
    }

    public void setSoGhe(int soGhe) {
        this.soGhe = soGhe;
    }

    @Override
    public String toString() {
        return soHieu + " - " + loaiMb;
    }
}
