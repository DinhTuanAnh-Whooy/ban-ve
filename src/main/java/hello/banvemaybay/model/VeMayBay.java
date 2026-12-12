package hello.banvemaybay.model;

import java.time.LocalDate;

/**
 * Đối tượng Vé máy bay / Giao dịch đặt vé (tương ứng bảng ve_may_bay).
 */
public class VeMayBay {

    private String maVe;
    private String maChuyen;
    private String hoTen;
    private String sdt;
    private String email;
    private String danhSachGhe;
    private int soLuongGhe;
    private String hinhThucTt;
    private String ghiChu;
    private LocalDate ngayDat;
    private long tongTien;
    private String trangThai;

    // Trường hiển thị bổ sung khi JOIN với chuyen_bay và tuyen_bay
    private String thongTinChuyen;

    public VeMayBay() {
    }

    public VeMayBay(String maVe, String maChuyen, String hoTen, String sdt, String email,
                    String danhSachGhe, int soLuongGhe, String hinhThucTt, String ghiChu,
                    LocalDate ngayDat, long tongTien, String trangThai) {
        this.maVe = maVe;
        this.maChuyen = maChuyen;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.email = email;
        this.danhSachGhe = danhSachGhe;
        this.soLuongGhe = soLuongGhe;
        this.hinhThucTt = hinhThucTt;
        this.ghiChu = ghiChu;
        this.ngayDat = ngayDat;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
    }

    public String getMaVe() {
        return maVe;
    }

    public void setMaVe(String maVe) {
        this.maVe = maVe;
    }

    public String getMaChuyen() {
        return maChuyen;
    }

    public void setMaChuyen(String maChuyen) {
        this.maChuyen = maChuyen;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDanhSachGhe() {
        return danhSachGhe;
    }

    public void setDanhSachGhe(String danhSachGhe) {
        this.danhSachGhe = danhSachGhe;
    }

    public int getSoLuongGhe() {
        return soLuongGhe;
    }

    public void setSoLuongGhe(int soLuongGhe) {
        this.soLuongGhe = soLuongGhe;
    }

    public String getHinhThucTt() {
        return hinhThucTt;
    }

    public void setHinhThucTt(String hinhThucTt) {
        this.hinhThucTt = hinhThucTt;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public LocalDate getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(LocalDate ngayDat) {
        this.ngayDat = ngayDat;
    }

    public long getTongTien() {
        return tongTien;
    }

    public void setTongTien(long tongTien) {
        this.tongTien = tongTien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getThongTinChuyen() {
        return thongTinChuyen;
    }

    public void setThongTinChuyen(String thongTinChuyen) {
        this.thongTinChuyen = thongTinChuyen;
    }
}
