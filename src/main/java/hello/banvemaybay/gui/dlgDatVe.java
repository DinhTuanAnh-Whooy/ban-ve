package hello.banvemaybay.gui;

import javax.swing.BorderFactory;

/**
 * Nhập thông tin hành khách và xác nhận đặt vé.
 */
public class dlgDatVe extends javax.swing.JDialog {

    public dlgDatVe(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlHeader = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        pnlForm = new javax.swing.JPanel();
        lblChuyenInfo = new javax.swing.JLabel();
        lblGheInfo = new javax.swing.JLabel();
        lblHoTen = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        lblSDT = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblHinhThuc = new javax.swing.JLabel();
        cboHinhThuc = new javax.swing.JComboBox<>();
        lblGhiChu = new javax.swing.JLabel();
        scrGhiChu = new javax.swing.JScrollPane();
        txaGhiChu = new javax.swing.JTextArea();
        lblTong = new javax.swing.JLabel();
        pnlNut = new javax.swing.JPanel();
        btnXacNhan = new javax.swing.JButton();
        btnQuayLai = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Đặt vé");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(31, 27, 22));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 20));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("Thông tin đặt vé");
        pnlHeader.add(lblTieuDe, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlForm.setBackground(new java.awt.Color(253, 251, 247));
        pnlForm.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 12, 24));
        pnlForm.setLayout(new java.awt.GridBagLayout());

        lblChuyenInfo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChuyenInfo.setForeground(new java.awt.Color(94, 85, 74));
        lblChuyenInfo.setText("Chuyến: ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblChuyenInfo, gridBagConstraints);

        lblGheInfo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGheInfo.setForeground(new java.awt.Color(94, 85, 74));
        lblGheInfo.setText("Ghế: ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblGheInfo, gridBagConstraints);

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHoTen.setForeground(new java.awt.Color(94, 85, 74));
        lblHoTen.setText("Họ tên hành khách");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblHoTen, gridBagConstraints);

        txtHoTen.setColumns(28);
        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtHoTen, gridBagConstraints);

        lblSDT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSDT.setForeground(new java.awt.Color(94, 85, 74));
        lblSDT.setText("Số điện thoại");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblSDT, gridBagConstraints);

        txtSDT.setColumns(28);
        txtSDT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtSDT, gridBagConstraints);

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(94, 85, 74));
        lblEmail.setText("Email");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblEmail, gridBagConstraints);

        txtEmail.setColumns(28);
        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtEmail, gridBagConstraints);

        lblHinhThuc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHinhThuc.setForeground(new java.awt.Color(94, 85, 74));
        lblHinhThuc.setText("Thanh toán");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblHinhThuc, gridBagConstraints);

        cboHinhThuc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboHinhThuc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tiền mặt", "Chuyển khoản", "Thẻ ngân hàng" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(cboHinhThuc, gridBagConstraints);

        lblGhiChu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGhiChu.setForeground(new java.awt.Color(94, 85, 74));
        lblGhiChu.setText("Ghi chú");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblGhiChu, gridBagConstraints);

        scrGhiChu.setBackground(new java.awt.Color(253, 251, 247));

        txaGhiChu.setBackground(new java.awt.Color(253, 251, 247));
        txaGhiChu.setColumns(28);
        txaGhiChu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txaGhiChu.setForeground(new java.awt.Color(31, 27, 22));
        txaGhiChu.setLineWrap(true);
        txaGhiChu.setRows(3);
        txaGhiChu.setWrapStyleWord(true);
        scrGhiChu.setViewportView(txaGhiChu);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(scrGhiChu, gridBagConstraints);

        lblTong.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTong.setForeground(new java.awt.Color(184, 144, 56));
        lblTong.setText("Tổng tiền: 0 đ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(16, 8, 4, 8);
        pnlForm.add(lblTong, gridBagConstraints);

        getContentPane().add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlNut.setBackground(new java.awt.Color(253, 251, 247));
        pnlNut.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 24, 16, 24));
        pnlNut.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 0));

        btnXacNhan.setBackground(new java.awt.Color(212, 168, 67));
        btnXacNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXacNhan.setForeground(new java.awt.Color(31, 27, 22));
        btnXacNhan.setText("Xác nhận đặt vé");
        btnXacNhan.setPreferredSize(new java.awt.Dimension(170, 42));
        btnXacNhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXacNhanActionPerformed(evt);
            }
        });
        pnlNut.add(btnXacNhan);

        btnQuayLai.setBackground(new java.awt.Color(239, 233, 223));
        btnQuayLai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnQuayLai.setForeground(new java.awt.Color(31, 27, 22));
        btnQuayLai.setText("Quay lại");
        btnQuayLai.setPreferredSize(new java.awt.Dimension(110, 42));
        btnQuayLai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuayLaiActionPerformed(evt);
            }
        });
        pnlNut.add(btnQuayLai);

        getContentPane().add(pnlNut, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        getContentPane().setBackground(UI.BG_CARD);
        pnlNut.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UI.HAIRLINE),
            UI.pad(UI.S_12, UI.S_24, UI.S_16, UI.S_24)
        ));
        scrGhiChu.setBorder(UI.hairlineBorder());
        txaGhiChu.setBorder(UI.pad(UI.S_8));

        UI.styleTextField(txtHoTen);
        UI.styleTextField(txtSDT);
        UI.styleTextField(txtEmail);
        UI.styleComboBox(cboHinhThuc);
        UI.styleAccentButton(btnXacNhan);
        UI.styleSecondaryButton(btnQuayLai);

        pack();
        setLocationRelativeTo(getOwner());
    }

    private void btnXacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXacNhanActionPerformed
        // TODO: xử lý đặt vé
        dlgInVe d = new dlgInVe((java.awt.Frame) getOwner(), true);
        dispose();
        d.setLocationRelativeTo(getOwner());
        d.setVisible(true);
    }//GEN-LAST:event_btnXacNhanActionPerformed

    private void btnQuayLaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuayLaiActionPerformed
        dispose();
    }//GEN-LAST:event_btnQuayLaiActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnQuayLai;
    private javax.swing.JButton btnXacNhan;
    private javax.swing.JComboBox<String> cboHinhThuc;
    private javax.swing.JLabel lblChuyenInfo;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGheInfo;
    private javax.swing.JLabel lblGhiChu;
    private javax.swing.JLabel lblHinhThuc;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblSDT;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JLabel lblTong;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlNut;
    private javax.swing.JScrollPane scrGhiChu;
    private javax.swing.JTextArea txaGhiChu;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtSDT;
    // End of variables declaration//GEN-END:variables
}
