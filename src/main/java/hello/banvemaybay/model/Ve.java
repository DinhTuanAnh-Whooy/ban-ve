package hello.banvemaybay.model;

import java.time.LocalDate;

public class Ve {

    private String maVe;
    private String maChuyen;
    private String hoTen;
    private String sdt;
    private String ghe;
    private LocalDate ngayDat;
    private int tongTien;
    private String trangThai;

    public Ve() {
    }

    public Ve(String maVe, String maChuyen, String hoTen, String sdt,
              String ghe, LocalDate ngayDat, int tongTien, String trangThai) {
        this.maVe = maVe;
        this.maChuyen = maChuyen;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.ghe = ghe;
        this.ngayDat = ngayDat;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
    }

    public String getMaVe() { return maVe; }
    public void setMaVe(String maVe) { this.maVe = maVe; }

    public String getMaChuyen() { return maChuyen; }
    public void setMaChuyen(String maChuyen) { this.maChuyen = maChuyen; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }

    public String getGhe() { return ghe; }
    public void setGhe(String ghe) { this.ghe = ghe; }

    public LocalDate getNgayDat() { return ngayDat; }
    public void setNgayDat(LocalDate ngayDat) { this.ngayDat = ngayDat; }

    public int getTongTien() { return tongTien; }
    public void setTongTien(int tongTien) { this.tongTien = tongTien; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
