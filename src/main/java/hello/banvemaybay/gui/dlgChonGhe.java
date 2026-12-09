package hello.banvemaybay.gui;

import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * Chọn chỗ ngồi trên sơ đồ ghế.
 */
public class dlgChonGhe extends javax.swing.JDialog {

    public dlgChonGhe(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblChuyen = new javax.swing.JLabel();
        pnlSoDoGhe = new javax.swing.JPanel();
        pnlSouth = new javax.swing.JPanel();
        pnlChuThich = new javax.swing.JPanel();
        lblLegTrong = new javax.swing.JLabel();
        lblLegChon = new javax.swing.JLabel();
        lblLegDat = new javax.swing.JLabel();
        pnlHanhDong = new javax.swing.JPanel();
        lblGheChon = new javax.swing.JLabel();
        lblTong = new javax.swing.JLabel();
        btnTiepTuc = new javax.swing.JButton();
        btnHuy = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Chọn chỗ ngồi");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(31, 27, 22));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 20));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblChuyen.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lblChuyen.setForeground(new java.awt.Color(255, 255, 255));
        lblChuyen.setText("Chuyến: ");
        pnlHeader.add(lblChuyen, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlSoDoGhe.setBackground(new java.awt.Color(253, 251, 247));
        pnlSoDoGhe.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        pnlSoDoGhe.setLayout(new java.awt.GridLayout(8, 5, 8, 8));
        getContentPane().add(pnlSoDoGhe, java.awt.BorderLayout.CENTER);

        pnlSouth.setBackground(new java.awt.Color(253, 251, 247));
        pnlSouth.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 24, 16, 24));
        pnlSouth.setLayout(new java.awt.BorderLayout(0, 12));

        pnlChuThich.setBackground(new java.awt.Color(253, 251, 247));
        pnlChuThich.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 16, 0));

        lblLegTrong.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblLegTrong.setForeground(new java.awt.Color(94, 85, 74));
        lblLegTrong.setText("● Trống");
        pnlChuThich.add(lblLegTrong);

        lblLegChon.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLegChon.setForeground(new java.awt.Color(184, 144, 56));
        lblLegChon.setText("● Đang chọn");
        pnlChuThich.add(lblLegChon);

        lblLegDat.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblLegDat.setForeground(new java.awt.Color(184, 176, 163));
        lblLegDat.setText("● Đã đặt");
        pnlChuThich.add(lblLegDat);

        pnlSouth.add(pnlChuThich, java.awt.BorderLayout.NORTH);

        pnlHanhDong.setBackground(new java.awt.Color(253, 251, 247));
        pnlHanhDong.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 16, 0));

        lblGheChon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGheChon.setForeground(new java.awt.Color(31, 27, 22));
        lblGheChon.setText("Ghế đã chọn: (chưa chọn)");
        pnlHanhDong.add(lblGheChon);

        lblTong.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTong.setForeground(new java.awt.Color(184, 144, 56));
        lblTong.setText("Tạm tính: 0 đ");
        pnlHanhDong.add(lblTong);

        btnTiepTuc.setBackground(new java.awt.Color(212, 168, 67));
        btnTiepTuc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnTiepTuc.setForeground(new java.awt.Color(31, 27, 22));
        btnTiepTuc.setText("Tiếp tục");
        btnTiepTuc.setPreferredSize(new java.awt.Dimension(120, 40));
        btnTiepTuc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTiepTucActionPerformed(evt);
            }
        });
        pnlHanhDong.add(btnTiepTuc);

        btnHuy.setBackground(new java.awt.Color(239, 233, 223));
        btnHuy.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnHuy.setForeground(new java.awt.Color(31, 27, 22));
        btnHuy.setText("Hủy");
        btnHuy.setPreferredSize(new java.awt.Dimension(90, 40));
        btnHuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyActionPerformed(evt);
            }
        });
        pnlHanhDong.add(btnHuy);

        pnlSouth.add(pnlHanhDong, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlSouth, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        getContentPane().setBackground(UI.BG_CARD);
        pnlSouth.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UI.HAIRLINE),
            UI.pad(UI.S_12, UI.S_24, UI.S_16, UI.S_24)
        ));
        UI.styleAccentButton(btnTiepTuc);
        UI.styleSecondaryButton(btnHuy);

        String[] cols = {"A", "B", null, "C", "D"};
        for (int r = 1; r <= 8; r++) {
            for (String c : cols) {
                if (c == null) {
                    pnlSoDoGhe.add(new JLabel());
                    continue;
                }
                final String id = c + r;
                final JButton b = new JButton(id);
                b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                b.setPreferredSize(new Dimension(56, 40));
                b.setFocusPainted(false);
                b.setOpaque(true);
                b.setBorder(UI.roundedBorder(UI.R_CONTROL, UI.HAIRLINE));
                b.setBackground(UI.SEAT_FREE);
                b.setForeground(UI.TEXT_PRIMARY);
                b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
                pnlSoDoGhe.add(b);
            }
        }
        pack();
        setLocationRelativeTo(getOwner());
    }

    private void btnTiepTucActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTiepTucActionPerformed
        // TODO: xử lý chọn ghế
        dlgDatVe d = new dlgDatVe((java.awt.Frame) getOwner(), true);
        dispose();
        d.setLocationRelativeTo(getOwner());
        d.setVisible(true);
    }//GEN-LAST:event_btnTiepTucActionPerformed

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        dispose();
    }//GEN-LAST:event_btnHuyActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnTiepTuc;
    private javax.swing.JLabel lblChuyen;
    private javax.swing.JLabel lblGheChon;
    private javax.swing.JLabel lblLegChon;
    private javax.swing.JLabel lblLegDat;
    private javax.swing.JLabel lblLegTrong;
    private javax.swing.JLabel lblTong;
    private javax.swing.JPanel pnlChuThich;
    private javax.swing.JPanel pnlHanhDong;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlSoDoGhe;
    private javax.swing.JPanel pnlSouth;
    // End of variables declaration//GEN-END:variables
}
