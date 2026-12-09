package hello.banvemaybay.gui;

import javax.swing.BorderFactory;

/**
 * Cửa sổ chính: thanh menu, tiêu đề, 5 tab chức năng và thanh trạng thái.
 * Hỗ trợ kéo thả trực tiếp trong NetBeans GUI Builder (Design View).
 */
public class frmMain extends javax.swing.JFrame {

    public frmMain() {
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        tabMain = new javax.swing.JTabbedPane();
        pnlTrangThai = new javax.swing.JPanel();
        lblDate = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Bán vé máy bay");
        setPreferredSize(new java.awt.Dimension(1200, 760));

        pnlHeader.setBackground(new java.awt.Color(31, 27, 22));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("Bán vé máy bay");
        pnlHeader.add(lblTieuDe, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        tabMain.setBackground(new java.awt.Color(253, 251, 247));
        tabMain.setForeground(new java.awt.Color(31, 27, 22));
        tabMain.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        getContentPane().add(tabMain, java.awt.BorderLayout.CENTER);

        pnlTrangThai.setBackground(new java.awt.Color(253, 251, 247));
        pnlTrangThai.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 16));
        pnlTrangThai.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 16, 0));

        lblDate.setForeground(new java.awt.Color(123, 114, 102));
        lblDate.setText("Ngày: --/--/----");
        pnlTrangThai.add(lblDate);

        getContentPane().add(pnlTrangThai, java.awt.BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        getContentPane().setBackground(UI.BG_PAGE);
        tabMain.setBorder(UI.pad(0, UI.S_16, 0, UI.S_16));
        pnlTrangThai.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UI.HAIRLINE),
            UI.padV(UI.S_8, UI.S_16)
        ));

        tabMain.addTab("Tìm chuyến", new pnlTimChuyen());
        tabMain.addTab("Quản lý chuyến", new pnlChuyen());
        tabMain.addTab("Tuyến & máy bay", new pnlTuyenXe());
        tabMain.addTab("Vé đã bán", new pnlVeDaBan());
        tabMain.addTab("Doanh thu", new pnlThongKe());

        lblDate.setText("Ngày: " + java.time.LocalDate.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frmMain().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlTrangThai;
    private javax.swing.JTabbedPane tabMain;
    // End of variables declaration//GEN-END:variables
}
