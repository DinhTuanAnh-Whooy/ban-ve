package hello.banvemaybay.model;

/**
 * Đối tượng Tuyến bay (tương ứng bảng tuyen_bay).
 */
public class TuyenBay {

    private String maTuyen;
    private String diemDi;
    private String diemDen;
    private int khoangCach;

    public TuyenBay() {
    }

    public TuyenBay(String maTuyen, String diemDi, String diemDen, int khoangCach) {
        this.maTuyen = maTuyen;
        this.diemDi = diemDi;
        this.diemDen = diemDen;
        this.khoangCach = khoangCach;
    }

    public String getMaTuyen() {
        return maTuyen;
    }

    public void setMaTuyen(String maTuyen) {
        this.maTuyen = maTuyen;
    }

    public String getDiemDi() {
        return diemDi;
    }

    public void setDiemDi(String diemDi) {
        this.diemDi = diemDi;
    }

    public String getDiemDen() {
        return diemDen;
    }

    public void setDiemDen(String diemDen) {
        this.diemDen = diemDen;
    }

    public int getKhoangCach() {
        return khoangCach;
    }

    public void setKhoangCach(int khoangCach) {
        this.khoangCach = khoangCach;
    }

    @Override
    public String toString() {
        return diemDi + " → " + diemDen;
    }
}
