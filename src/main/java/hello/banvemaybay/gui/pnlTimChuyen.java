package hello.banvemaybay.gui;

import javax.swing.SwingUtilities;

/**
 * Tìm chuyến theo nhiều tiêu chí, kết quả hiển thị trong JTable.
 */
public class pnlTimChuyen extends javax.swing.JPanel {

    public pnlTimChuyen() {
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlTim = new javax.swing.JPanel();
        lblLoai = new javax.swing.JLabel();
        cboLoai = new javax.swing.JComboBox<>();
        lblDi = new javax.swing.JLabel();
        cboDi = new javax.swing.JComboBox<>();
        lblDen = new javax.swing.JLabel();
        cboDen = new javax.swing.JComboBox<>();
        lblNgay = new javax.swing.JLabel();
        txtNgay = new javax.swing.JTextField();
        lblGia = new javax.swing.JLabel();
        txtGia = new javax.swing.JTextField();
        pnlNutTim = new javax.swing.JPanel();
        btnTim = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlBang = new javax.swing.JPanel();
        scrKetQua = new javax.swing.JScrollPane();
        tblKetQua = new javax.swing.JTable();
        pnlChon = new javax.swing.JPanel();
        lblGoiY = new javax.swing.JLabel();
        btnChonGhe = new javax.swing.JButton();

        setBackground(new java.awt.Color(247, 244, 238));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setLayout(new java.awt.BorderLayout());

        pnlTim.setBackground(new java.awt.Color(253, 251, 247));
        pnlTim.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlTim.setLayout(new java.awt.GridBagLayout());

        lblLoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLoai.setForeground(new java.awt.Color(94, 85, 74));
        lblLoai.setText("Loại");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(lblLoai, gridBagConstraints);

        cboLoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLoai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Máy bay" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(cboLoai, gridBagConstraints);

        lblDi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDi.setForeground(new java.awt.Color(94, 85, 74));
        lblDi.setText("Điểm đi");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(lblDi, gridBagConstraints);

        cboDi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboDi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(cboDi, gridBagConstraints);

        lblDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDen.setForeground(new java.awt.Color(94, 85, 74));
        lblDen.setText("Điểm đến");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(lblDen, gridBagConstraints);

        cboDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboDen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(cboDen, gridBagConstraints);

        lblNgay.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgay.setForeground(new java.awt.Color(94, 85, 74));
        lblNgay.setText("Ngày đi (dd/MM/yyyy)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(lblNgay, gridBagConstraints);

        txtNgay.setColumns(12);
        txtNgay.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(txtNgay, gridBagConstraints);

        lblGia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGia.setForeground(new java.awt.Color(94, 85, 74));
        lblGia.setText("Giá tối đa (đ)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(lblGia, gridBagConstraints);

        txtGia.setColumns(12);
        txtGia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(txtGia, gridBagConstraints);

        pnlNutTim.setBackground(new java.awt.Color(253, 251, 247));
        pnlNutTim.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        btnTim.setBackground(new java.awt.Color(31, 27, 22));
        btnTim.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnTim.setForeground(new java.awt.Color(255, 255, 255));
        btnTim.setText("Tìm chuyến");
        btnTim.setPreferredSize(new java.awt.Dimension(130, 36));
        btnTim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimActionPerformed(evt);
            }
        });
        pnlNutTim.add(btnTim);

        btnLamMoi.setBackground(new java.awt.Color(239, 233, 223));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(31, 27, 22));
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(110, 36));
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlNutTim.add(btnLamMoi);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlTim.add(pnlNutTim, gridBagConstraints);

        add(pnlTim, java.awt.BorderLayout.NORTH);

        pnlBang.setBackground(new java.awt.Color(247, 244, 238));
        pnlBang.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));
        pnlBang.setLayout(new java.awt.BorderLayout());

        scrKetQua.setBackground(new java.awt.Color(253, 251, 247));

        tblKetQua.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã chuyến", "Loại", "Điểm đi", "Điểm đến", "Ngày đi", "Giờ đi", "Giá vé", "Ghế trống"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblKetQua.setRowHeight(32);
        scrKetQua.setViewportView(tblKetQua);

        pnlBang.add(scrKetQua, java.awt.BorderLayout.CENTER);

        add(pnlBang, java.awt.BorderLayout.CENTER);

        pnlChon.setBackground(new java.awt.Color(247, 244, 238));
        pnlChon.setLayout(new java.awt.BorderLayout());

        lblGoiY.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGoiY.setForeground(new java.awt.Color(123, 114, 102));
        lblGoiY.setText("Chọn chuyến trong bảng rồi bấm Chọn chỗ ngồi");
        pnlChon.add(lblGoiY, java.awt.BorderLayout.WEST);

        btnChonGhe.setBackground(new java.awt.Color(212, 168, 67));
        btnChonGhe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnChonGhe.setForeground(new java.awt.Color(31, 27, 22));
        btnChonGhe.setText("Chọn chỗ ngồi");
        btnChonGhe.setPreferredSize(new java.awt.Dimension(160, 40));
        btnChonGhe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonGheActionPerformed(evt);
            }
        });
        pnlChon.add(btnChonGhe, java.awt.BorderLayout.EAST);

        add(pnlChon, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        UI.styleCard(pnlTim);
        scrKetQua.setBorder(UI.hairlineBorder());
        UI.styleComboBox(cboLoai);
        UI.styleComboBox(cboDi);
        UI.styleComboBox(cboDen);
        UI.styleTextField(txtNgay);
        UI.styleTextField(txtGia);
        UI.stylePrimaryButton(btnTim);
        UI.styleSecondaryButton(btnLamMoi);
        UI.styleAccentButton(btnChonGhe);

        UI.styleTable(tblKetQua);
        UI.moneyColumn(tblKetQua, 6);
        UI.numberColumn(tblKetQua, 7);
    }

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        // TODO: xử lý tìm chuyến
    }//GEN-LAST:event_btnTimActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        if (cboLoai.getItemCount() > 0) cboLoai.setSelectedIndex(0);
        if (cboDi.getItemCount() > 0) cboDi.setSelectedIndex(0);
        if (cboDen.getItemCount() > 0) cboDen.setSelectedIndex(0);
        txtNgay.setText("");
        txtGia.setText("");
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnChonGheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonGheActionPerformed
        dlgChonGhe d = new dlgChonGhe((java.awt.Frame) SwingUtilities.getWindowAncestor(this), true);
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }//GEN-LAST:event_btnChonGheActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChonGhe;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnTim;
    private javax.swing.JComboBox<String> cboDen;
    private javax.swing.JComboBox<String> cboDi;
    private javax.swing.JComboBox<String> cboLoai;
    private javax.swing.JLabel lblDen;
    private javax.swing.JLabel lblDi;
    private javax.swing.JLabel lblGia;
    private javax.swing.JLabel lblGoiY;
    private javax.swing.JLabel lblLoai;
    private javax.swing.JLabel lblNgay;
    private javax.swing.JPanel pnlBang;
    private javax.swing.JPanel pnlChon;
    private javax.swing.JPanel pnlNutTim;
    private javax.swing.JPanel pnlTim;
    private javax.swing.JScrollPane scrKetQua;
    private javax.swing.JTable tblKetQua;
    private javax.swing.JTextField txtGia;
    private javax.swing.JTextField txtNgay;
    // End of variables declaration//GEN-END:variables
}
