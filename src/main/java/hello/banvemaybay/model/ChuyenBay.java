package hello.banvemaybay.model;

import java.time.LocalDate;

/**
 * Đối tượng Chuyến bay (tương ứng bảng chuyen_bay).
 * Có thêm các trường hiển thị phụ khi JOIN với tuyen_bay và may_bay.
 */
public class ChuyenBay {

    private String maChuyen;
    private String maTuyen;
    private String maMb;
    private LocalDate ngayDi;
    private String gioDi;
    private String gioDen;
    private int giaVe;
    private String trangThai;

    // Các trường hiển thị bổ sung khi JOIN (không bắt buộc khi INSERT/UPDATE)
    private String diemDi;
    private String diemDen;
    private String soHieuMayBay;
    private String loaiMayBay;
    private int soGheTrong;

    public ChuyenBay() {
    }

    public ChuyenBay(String maChuyen, String maTuyen, String maMb, LocalDate ngayDi,
                     String gioDi, String gioDen, int giaVe, String trangThai) {
        this.maChuyen = maChuyen;
        this.maTuyen = maTuyen;
        this.maMb = maMb;
        this.ngayDi = ngayDi;
        this.gioDi = gioDi;
        this.gioDen = gioDen;
        this.giaVe = giaVe;
        this.trangThai = trangThai;
    }

    public String getMaChuyen() {
        return maChuyen;
    }

    public void setMaChuyen(String maChuyen) {
        this.maChuyen = maChuyen;
    }

    public String getMaTuyen() {
        return maTuyen;
    }

    public void setMaTuyen(String maTuyen) {
        this.maTuyen = maTuyen;
    }

    public String getMaMb() {
        return maMb;
    }

    public void setMaMb(String maMb) {
        this.maMb = maMb;
    }

    public LocalDate getNgayDi() {
        return ngayDi;
    }

    public void setNgayDi(LocalDate ngayDi) {
        this.ngayDi = ngayDi;
    }

    public String getGioDi() {
        return gioDi;
    }

    public void setGioDi(String gioDi) {
        this.gioDi = gioDi;
    }

    public String getGioDen() {
        return gioDen;
    }

    public void setGioDen(String gioDen) {
        this.gioDen = gioDen;
    }

    public int getGiaVe() {
        return giaVe;
    }

    public void setGiaVe(int giaVe) {
        this.giaVe = giaVe;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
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

    public String getSoHieuMayBay() {
        return soHieuMayBay;
    }

    public void setSoHieuMayBay(String soHieuMayBay) {
        this.soHieuMayBay = soHieuMayBay;
    }

    public String getLoaiMayBay() {
        return loaiMayBay;
    }

    public void setLoaiMayBay(String loaiMayBay) {
        this.loaiMayBay = loaiMayBay;
    }

    public int getSoGheTrong() {
        return soGheTrong;
    }

    public void setSoGheTrong(int soGheTrong) {
        this.soGheTrong = soGheTrong;
    }
}
