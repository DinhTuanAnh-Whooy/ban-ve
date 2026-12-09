package hello.banvemaybay;

import hello.banvemaybay.gui.frmMain;

/**
 * Điểm khởi chạy ứng dụng Bán vé máy bay.
 */
public class BanVeMayBay {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frmMain().setVisible(true));
    }
}
