package hello.banvemaybay.model;

import java.time.LocalDate;

public class ChuyenDi {

    private String maChuyen;
    private String maTuyen;
    private String maPt;
    private LocalDate ngayDi;
    private String gioDi;
    private int giaVe;
    private String trangThai;

    public ChuyenDi() {
    }

    public ChuyenDi(String maChuyen, String maTuyen, String maPt, LocalDate ngayDi,
                    String gioDi, int giaVe, String trangThai) {
        this.maChuyen = maChuyen;
        this.maTuyen = maTuyen;
        this.maPt = maPt;
        this.ngayDi = ngayDi;
        this.gioDi = gioDi;
        this.giaVe = giaVe;
        this.trangThai = trangThai;
    }

    public String getMaChuyen() { return maChuyen; }
    public void setMaChuyen(String maChuyen) { this.maChuyen = maChuyen; }

    public String getMaTuyen() { return maTuyen; }
    public void setMaTuyen(String maTuyen) { this.maTuyen = maTuyen; }

    public String getMaPt() { return maPt; }
    public void setMaPt(String maPt) { this.maPt = maPt; }

    public LocalDate getNgayDi() { return ngayDi; }
    public void setNgayDi(LocalDate ngayDi) { this.ngayDi = ngayDi; }

    public String getGioDi() { return gioDi; }
    public void setGioDi(String gioDi) { this.gioDi = gioDi; }

    public int getGiaVe() { return giaVe; }
    public void setGiaVe(int giaVe) { this.giaVe = giaVe; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
