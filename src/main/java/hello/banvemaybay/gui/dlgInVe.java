package hello.banvemaybay.gui;

import javax.swing.BorderFactory;

/**
 * Xem trước và in vé điện tử.
 */
public class dlgInVe extends javax.swing.JDialog {

    public dlgInVe(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        pnlVe = new javax.swing.JPanel();
        scrVe = new javax.swing.JScrollPane();
        txaVe = new javax.swing.JTextArea();
        pnlNut = new javax.swing.JPanel();
        btnIn = new javax.swing.JButton();
        btnDong = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vé điện tử");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(31, 27, 22));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 20));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("Vé điện tử");
        pnlHeader.add(lblTieuDe, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlVe.setBackground(new java.awt.Color(253, 251, 247));
        pnlVe.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        pnlVe.setLayout(new java.awt.BorderLayout());

        scrVe.setBackground(new java.awt.Color(253, 251, 247));
        scrVe.setPreferredSize(new java.awt.Dimension(480, 380));

        txaVe.setEditable(false);
        txaVe.setBackground(new java.awt.Color(253, 251, 247));
        txaVe.setColumns(48);
        txaVe.setFont(new java.awt.Font("Monospaced", 0, 13)); // NOI18N
        txaVe.setForeground(new java.awt.Color(31, 27, 22));
        txaVe.setRows(18);
        scrVe.setViewportView(txaVe);

        pnlVe.add(scrVe, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlVe, java.awt.BorderLayout.CENTER);

        pnlNut.setBackground(new java.awt.Color(253, 251, 247));
        pnlNut.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 24, 16, 24));
        pnlNut.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 0));

        btnIn.setBackground(new java.awt.Color(212, 168, 67));
        btnIn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnIn.setForeground(new java.awt.Color(31, 27, 22));
        btnIn.setText("In vé");
        btnIn.setPreferredSize(new java.awt.Dimension(110, 40));
        btnIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInActionPerformed(evt);
            }
        });
        pnlNut.add(btnIn);

        btnDong.setBackground(new java.awt.Color(239, 233, 223));
        btnDong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnDong.setForeground(new java.awt.Color(31, 27, 22));
        btnDong.setText("Đóng");
        btnDong.setPreferredSize(new java.awt.Dimension(100, 40));
        btnDong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDongActionPerformed(evt);
            }
        });
        pnlNut.add(btnDong);

        getContentPane().add(pnlNut, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        getContentPane().setBackground(UI.BG_CARD);
        pnlNut.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UI.HAIRLINE),
            UI.pad(UI.S_12, UI.S_24, UI.S_16, UI.S_24)
        ));
        scrVe.setBorder(UI.hairlineBorder());
        txaVe.setBorder(UI.pad(UI.S_12));
        UI.styleAccentButton(btnIn);
        UI.styleSecondaryButton(btnDong);
        setLocationRelativeTo(getOwner());
    }

    private void btnInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInActionPerformed
        // TODO: xử lý in vé
    }//GEN-LAST:event_btnInActionPerformed

    private void btnDongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDongActionPerformed
        dispose();
    }//GEN-LAST:event_btnDongActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDong;
    private javax.swing.JButton btnIn;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlNut;
    private javax.swing.JPanel pnlVe;
    private javax.swing.JScrollPane scrVe;
    private javax.swing.JTextArea txaVe;
    // End of variables declaration//GEN-END:variables
}
