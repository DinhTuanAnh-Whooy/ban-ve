package hello.banvemaybay;

import hello.banvemaybay.gui.frmChuyenDi;

/**
 * Điểm khởi chạy ứng dụng Bán vé Máy bay / Xe khách.
 */
public class BanVeMayBay {

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(() -> new frmChuyenDi().setVisible(true));
    }
}
