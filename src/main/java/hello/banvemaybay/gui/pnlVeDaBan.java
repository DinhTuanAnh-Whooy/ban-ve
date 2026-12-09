package hello.banvemaybay.gui;

import javax.swing.SwingUtilities;

/**
 * Theo dõi giao dịch: danh sách vé đã bán, lọc, hủy vé, in lại vé.
 */
public class pnlVeDaBan extends javax.swing.JPanel {

    public pnlVeDaBan() {
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlLoc = new javax.swing.JPanel();
        lblMaVe = new javax.swing.JLabel();
        txtMaVe = new javax.swing.JTextField();
        lblKhach = new javax.swing.JLabel();
        txtKhach = new javax.swing.JTextField();
        lblTT = new javax.swing.JLabel();
        cboTT = new javax.swing.JComboBox<>();
        pnlNutLoc = new javax.swing.JPanel();
        btnLoc = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlBang = new javax.swing.JPanel();
        scrVe = new javax.swing.JScrollPane();
        tblVe = new javax.swing.JTable();
        pnlHanhDong = new javax.swing.JPanel();
        btnHuyVe = new javax.swing.JButton();
        btnInLai = new javax.swing.JButton();
        btnXuatExcel = new javax.swing.JButton();

        setBackground(new java.awt.Color(247, 244, 238));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setLayout(new java.awt.BorderLayout());

        pnlLoc.setBackground(new java.awt.Color(253, 251, 247));
        pnlLoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlLoc.setLayout(new java.awt.GridBagLayout());

        lblMaVe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaVe.setForeground(new java.awt.Color(94, 85, 74));
        lblMaVe.setText("Mã vé");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(lblMaVe, gridBagConstraints);

        txtMaVe.setColumns(14);
        txtMaVe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(txtMaVe, gridBagConstraints);

        lblKhach.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKhach.setForeground(new java.awt.Color(94, 85, 74));
        lblKhach.setText("Khách hàng");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(lblKhach, gridBagConstraints);

        txtKhach.setColumns(16);
        txtKhach.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(txtKhach, gridBagConstraints);

        lblTT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTT.setForeground(new java.awt.Color(94, 85, 74));
        lblTT.setText("Trạng thái");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(lblTT, gridBagConstraints);

        cboTT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Đã thanh toán", "Đã hủy" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(cboTT, gridBagConstraints);

        pnlNutLoc.setBackground(new java.awt.Color(253, 251, 247));
        pnlNutLoc.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        btnLoc.setBackground(new java.awt.Color(31, 27, 22));
        btnLoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnLoc.setForeground(new java.awt.Color(255, 255, 255));
        btnLoc.setText("Lọc");
        btnLoc.setPreferredSize(new java.awt.Dimension(90, 36));
        btnLoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocActionPerformed(evt);
            }
        });
        pnlNutLoc.add(btnLoc);

        btnLamMoi.setBackground(new java.awt.Color(239, 233, 223));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(31, 27, 22));
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(100, 36));
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlNutLoc.add(btnLamMoi);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(pnlNutLoc, gridBagConstraints);

        add(pnlLoc, java.awt.BorderLayout.NORTH);

        pnlBang.setBackground(new java.awt.Color(247, 244, 238));
        pnlBang.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));
        pnlBang.setLayout(new java.awt.BorderLayout());

        scrVe.setBackground(new java.awt.Color(253, 251, 247));

        tblVe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã vé", "Khách hàng", "SĐT", "Chuyến", "Ghế", "Ngày đặt", "Giá", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblVe.setRowHeight(32);
        scrVe.setViewportView(tblVe);

        pnlBang.add(scrVe, java.awt.BorderLayout.CENTER);

        add(pnlBang, java.awt.BorderLayout.CENTER);

        pnlHanhDong.setBackground(new java.awt.Color(247, 244, 238));
        pnlHanhDong.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        btnHuyVe.setBackground(new java.awt.Color(220, 38, 38));
        btnHuyVe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnHuyVe.setForeground(new java.awt.Color(255, 255, 255));
        btnHuyVe.setText("Hủy vé");
        btnHuyVe.setPreferredSize(new java.awt.Dimension(100, 36));
        btnHuyVe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyVeActionPerformed(evt);
            }
        });
        pnlHanhDong.add(btnHuyVe);

        btnInLai.setBackground(new java.awt.Color(212, 168, 67));
        btnInLai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnInLai.setForeground(new java.awt.Color(31, 27, 22));
        btnInLai.setText("In lại vé");
        btnInLai.setPreferredSize(new java.awt.Dimension(110, 36));
        btnInLai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInLaiActionPerformed(evt);
            }
        });
        pnlHanhDong.add(btnInLai);

        btnXuatExcel.setBackground(new java.awt.Color(239, 233, 223));
        btnXuatExcel.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXuatExcel.setForeground(new java.awt.Color(31, 27, 22));
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.setPreferredSize(new java.awt.Dimension(115, 36));
        btnXuatExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatExcelActionPerformed(evt);
            }
        });
        pnlHanhDong.add(btnXuatExcel);

        add(pnlHanhDong, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        UI.styleCard(pnlLoc);
        scrVe.setBorder(UI.hairlineBorder());
        UI.styleTextField(txtMaVe);
        UI.styleTextField(txtKhach);
        UI.styleComboBox(cboTT);
        UI.stylePrimaryButton(btnLoc);
        UI.styleSecondaryButton(btnLamMoi);
        UI.styleDangerButton(btnHuyVe);
        UI.styleAccentButton(btnInLai);
        UI.styleSecondaryButton(btnXuatExcel);

        UI.styleTable(tblVe);
        UI.moneyColumn(tblVe, 6);
    }

    private void btnLocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocActionPerformed
        // TODO: xử lý lọc vé đã bán
    }//GEN-LAST:event_btnLocActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        txtMaVe.setText("");
        txtKhach.setText("");
        if (cboTT.getItemCount() > 0) cboTT.setSelectedIndex(0);
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnHuyVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyVeActionPerformed
        // TODO: xử lý hủy vé
    }//GEN-LAST:event_btnHuyVeActionPerformed

    private void btnInLaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInLaiActionPerformed
        dlgInVe d = new dlgInVe((java.awt.Frame) SwingUtilities.getWindowAncestor(this), true);
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }//GEN-LAST:event_btnInLaiActionPerformed

    private void btnXuatExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatExcelActionPerformed
        // TODO: xử lý xuất Excel
    }//GEN-LAST:event_btnXuatExcelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHuyVe;
    private javax.swing.JButton btnInLai;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnLoc;
    private javax.swing.JButton btnXuatExcel;
    private javax.swing.JComboBox<String> cboTT;
    private javax.swing.JLabel lblKhach;
    private javax.swing.JLabel lblMaVe;
    private javax.swing.JLabel lblTT;
    private javax.swing.JPanel pnlBang;
    private javax.swing.JPanel pnlHanhDong;
    private javax.swing.JPanel pnlLoc;
    private javax.swing.JPanel pnlNutLoc;
    private javax.swing.JScrollPane scrVe;
    private javax.swing.JTable tblVe;
    private javax.swing.JTextField txtKhach;
    private javax.swing.JTextField txtMaVe;
    // End of variables declaration//GEN-END:variables
}
