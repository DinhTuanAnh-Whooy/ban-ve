package hello.banvemaybay.gui;

/**
 * Quản lý dữ liệu chính: thêm / sửa / xóa chuyến bay.
 */
public class pnlChuyen extends javax.swing.JPanel {

    public pnlChuyen() {
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlForm = new javax.swing.JPanel();
        lblMa = new javax.swing.JLabel();
        txtMa = new javax.swing.JTextField();
        lblTuyen = new javax.swing.JLabel();
        cboTuyen = new javax.swing.JComboBox<>();
        lblPT = new javax.swing.JLabel();
        cboPT = new javax.swing.JComboBox<>();
        lblGioDi = new javax.swing.JLabel();
        txtGioDi = new javax.swing.JTextField();
        lblGioDen = new javax.swing.JLabel();
        txtGioDen = new javax.swing.JTextField();
        lblGia = new javax.swing.JLabel();
        txtGia = new javax.swing.JTextField();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        pnlNut = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlBang = new javax.swing.JPanel();
        scrChuyen = new javax.swing.JScrollPane();
        tblChuyen = new javax.swing.JTable();

        setBackground(new java.awt.Color(247, 244, 238));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setLayout(new java.awt.BorderLayout());

        pnlForm.setBackground(new java.awt.Color(253, 251, 247));
        pnlForm.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlForm.setLayout(new java.awt.GridBagLayout());

        lblMa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMa.setForeground(new java.awt.Color(94, 85, 74));
        lblMa.setText("Mã chuyến");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblMa, gridBagConstraints);

        txtMa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtMa, gridBagConstraints);

        lblTuyen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTuyen.setForeground(new java.awt.Color(94, 85, 74));
        lblTuyen.setText("Tuyến");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblTuyen, gridBagConstraints);

        cboTuyen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTuyen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(cboTuyen, gridBagConstraints);

        lblPT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblPT.setForeground(new java.awt.Color(94, 85, 74));
        lblPT.setText("Máy bay");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblPT, gridBagConstraints);

        cboPT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboPT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(cboPT, gridBagConstraints);

        lblGioDi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGioDi.setForeground(new java.awt.Color(94, 85, 74));
        lblGioDi.setText("Giờ đi (HH:mm)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblGioDi, gridBagConstraints);

        txtGioDi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtGioDi, gridBagConstraints);

        lblGioDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGioDen.setForeground(new java.awt.Color(94, 85, 74));
        lblGioDen.setText("Giờ đến (HH:mm)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblGioDen, gridBagConstraints);

        txtGioDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtGioDen, gridBagConstraints);

        lblGia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGia.setForeground(new java.awt.Color(94, 85, 74));
        lblGia.setText("Giá vé (đ)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblGia, gridBagConstraints);

        txtGia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(txtGia, gridBagConstraints);

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(94, 85, 74));
        lblTrangThai.setText("Trạng thái");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(lblTrangThai, gridBagConstraints);

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mở bán", "Đã đầy", "Đã khởi hành", "Hủy chuyến" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(cboTrangThai, gridBagConstraints);

        pnlNut.setBackground(new java.awt.Color(253, 251, 247));
        pnlNut.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        btnThem.setBackground(new java.awt.Color(31, 27, 22));
        btnThem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm chuyến");
        btnThem.setPreferredSize(new java.awt.Dimension(130, 36));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pnlNut.add(btnThem);

        btnSua.setBackground(new java.awt.Color(239, 233, 223));
        btnSua.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnSua.setForeground(new java.awt.Color(31, 27, 22));
        btnSua.setText("Cập nhật");
        btnSua.setPreferredSize(new java.awt.Dimension(110, 36));
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pnlNut.add(btnSua);

        btnXoa.setBackground(new java.awt.Color(220, 38, 38));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");
        btnXoa.setPreferredSize(new java.awt.Dimension(90, 36));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pnlNut.add(btnXoa);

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
        pnlNut.add(btnLamMoi);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlForm.add(pnlNut, gridBagConstraints);

        add(pnlForm, java.awt.BorderLayout.NORTH);

        pnlBang.setBackground(new java.awt.Color(247, 244, 238));
        pnlBang.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 0, 0));
        pnlBang.setLayout(new java.awt.BorderLayout());

        scrChuyen.setBackground(new java.awt.Color(253, 251, 247));

        tblChuyen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã chuyến", "Tuyến", "Máy bay", "Giờ đi", "Giờ đến", "Giá vé", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblChuyen.setRowHeight(32);
        tblChuyen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblChuyenMouseClicked(evt);
            }
        });
        scrChuyen.setViewportView(tblChuyen);

        pnlBang.add(scrChuyen, java.awt.BorderLayout.CENTER);

        add(pnlBang, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        UI.styleCard(pnlForm);
        scrChuyen.setBorder(UI.hairlineBorder());
        UI.styleTextField(txtMa);
        UI.styleTextField(txtGioDi);
        UI.styleTextField(txtGioDen);
        UI.styleTextField(txtGia);
        UI.styleComboBox(cboTuyen);
        UI.styleComboBox(cboPT);
        UI.styleComboBox(cboTrangThai);
        UI.stylePrimaryButton(btnThem);
        UI.styleSecondaryButton(btnSua);
        UI.styleDangerButton(btnXoa);
        UI.styleSecondaryButton(btnLamMoi);

        UI.styleTable(tblChuyen);
        UI.moneyColumn(tblChuyen, 5);
    }

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO: xử lý thêm chuyến
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        // TODO: xử lý cập nhật chuyến
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO: xử lý xóa chuyến
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        txtMa.setText("");
        txtGioDi.setText("");
        txtGioDen.setText("");
        txtGia.setText("");
        if (cboTuyen.getItemCount() > 0) cboTuyen.setSelectedIndex(0);
        if (cboPT.getItemCount() > 0) cboPT.setSelectedIndex(0);
        if (cboTrangThai.getItemCount() > 0) cboTrangThai.setSelectedIndex(0);
        tblChuyen.clearSelection();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void tblChuyenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblChuyenMouseClicked
        // TODO: xử lý chọn dòng chuyến
    }//GEN-LAST:event_tblChuyenMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboPT;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JComboBox<String> cboTuyen;
    private javax.swing.JLabel lblGia;
    private javax.swing.JLabel lblGioDen;
    private javax.swing.JLabel lblGioDi;
    private javax.swing.JLabel lblMa;
    private javax.swing.JLabel lblPT;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JLabel lblTuyen;
    private javax.swing.JPanel pnlBang;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlNut;
    private javax.swing.JScrollPane scrChuyen;
    private javax.swing.JTable tblChuyen;
    private javax.swing.JTextField txtGia;
    private javax.swing.JTextField txtGioDen;
    private javax.swing.JTextField txtGioDi;
    private javax.swing.JTextField txtMa;
    // End of variables declaration//GEN-END:variables
}
