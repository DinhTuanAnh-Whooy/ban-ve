package hello.banvemaybay.gui;

public class frmDatVe extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmDatVe.class.getName());
    private javax.swing.table.DefaultTableModel model;
    String selectedMaChuyen = "";

    public frmDatVe() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(241, 244, 247));
        pnlMenu.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 211, 219)));
        model = new javax.swing.table.DefaultTableModel(
                new Object[]{"Mã chuyến", "Loại", "Điểm đi", "Điểm đến", "Ngày đi", "Giờ đi", "Giá vé"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbChuyenDi.setModel(model);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMenu = new javax.swing.JPanel();
        btnMenuTuyenDuong = new javax.swing.JButton();
        btnMenuPhuongTien = new javax.swing.JButton();
        btnMenuChuyenDi = new javax.swing.JButton();
        btnMenuDatVe = new javax.swing.JButton();
        btnMenuVeDaBan = new javax.swing.JButton();
        btnMenuThongKe = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtMaChuyen = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtSdt = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtGhe = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbLoaiPT = new javax.swing.JComboBox<>();
        btnDatVe = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbChuyenDi = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Đặt vé Máy bay / Xe khách");

        pnlMenu.setBackground(new java.awt.Color(255, 255, 255));
        pnlMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8));

        btnMenuTuyenDuong.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuTuyenDuong.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuTuyenDuong.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuTuyenDuong.setText("Tuyến đường");
        btnMenuTuyenDuong.addActionListener(this::btnMenuTuyenDuongActionPerformed);
        pnlMenu.add(btnMenuTuyenDuong);

        btnMenuPhuongTien.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuPhuongTien.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuPhuongTien.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuPhuongTien.setText("Phương tiện");
        btnMenuPhuongTien.addActionListener(this::btnMenuPhuongTienActionPerformed);
        pnlMenu.add(btnMenuPhuongTien);

        btnMenuChuyenDi.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuChuyenDi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuChuyenDi.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuChuyenDi.setText("Chuyến đi");
        btnMenuChuyenDi.addActionListener(this::btnMenuChuyenDiActionPerformed);
        pnlMenu.add(btnMenuChuyenDi);

        btnMenuDatVe.setBackground(new java.awt.Color(0, 100, 224));
        btnMenuDatVe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuDatVe.setForeground(new java.awt.Color(255, 255, 255));
        btnMenuDatVe.setText("Đặt vé");
        pnlMenu.add(btnMenuDatVe);

        btnMenuVeDaBan.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuVeDaBan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuVeDaBan.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuVeDaBan.setText("Vé đã bán");
        btnMenuVeDaBan.addActionListener(this::btnMenuVeDaBanActionPerformed);
        pnlMenu.add(btnMenuVeDaBan);

        btnMenuThongKe.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuThongKe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuThongKe.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuThongKe.setText("Thống kê");
        btnMenuThongKe.addActionListener(this::btnMenuThongKeActionPerformed);
        pnlMenu.add(btnMenuThongKe);

        jLabel1.setText("Mã chuyến");

        jLabel2.setText("Họ tên khách");

        jLabel3.setText("Số điện thoại");

        jLabel4.setText("Ghế (vd: A1, A2)");

        jLabel5.setText("Tổng tiền");

        lblTongTien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTongTien.setForeground(new java.awt.Color(0, 100, 224));
        lblTongTien.setText("0 đ");

        jLabel6.setText("Lọc phương tiện");

        cbLoaiPT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Máy bay", "Xe khách" }));
        cbLoaiPT.addActionListener(this::cbLoaiPTActionPerformed);

        btnDatVe.setBackground(new java.awt.Color(0, 100, 224));
        btnDatVe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDatVe.setForeground(new java.awt.Color(255, 255, 255));
        btnDatVe.setText("Xác nhận đặt vé");
        btnDatVe.addActionListener(this::btnDatVeActionPerformed);

        btnCancel.setBackground(new java.awt.Color(228, 233, 238));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(10, 19, 23));
        btnCancel.setText("Hủy");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        tbChuyenDi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã chuyến", "Loại", "Điểm đi", "Điểm đến", "Ngày đi", "Giờ đi", "Giá vé"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbChuyenDi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbChuyenDiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbChuyenDi);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 720, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaChuyen)
                            .addComponent(txtHoTen)
                            .addComponent(txtSdt))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtGhe)
                            .addComponent(lblTongTien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbLoaiPT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(220, 220, 220)
                        .addComponent(btnDatVe, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaChuyen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtGhe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(lblTongTien))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtSdt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(cbLoaiPT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDatVe)
                    .addComponent(btnCancel))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenuTuyenDuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuTuyenDuongActionPerformed
        new frmTuyenDuong().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuTuyenDuongActionPerformed

    private void btnMenuPhuongTienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuPhuongTienActionPerformed
        new frmPhuongTien().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuPhuongTienActionPerformed

    private void btnMenuChuyenDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuChuyenDiActionPerformed
        new frmChuyenDi().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuChuyenDiActionPerformed

    private void btnMenuVeDaBanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuVeDaBanActionPerformed
        new frmVeDaBan().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuVeDaBanActionPerformed

    private void btnMenuThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuThongKeActionPerformed
        new frmThongKe().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuThongKeActionPerformed

    private void btnDatVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDatVeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDatVeActionPerformed

    private void cbLoaiPTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbLoaiPTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbLoaiPTActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        txtMaChuyen.setText("");
        txtHoTen.setText("");
        txtSdt.setText("");
        txtGhe.setText("");
        lblTongTien.setText("0 đ");
        cbLoaiPT.setSelectedIndex(0);
        selectedMaChuyen = "";
        tbChuyenDi.clearSelection();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void tbChuyenDiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbChuyenDiMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbChuyenDiMouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new frmDatVe().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnDatVe;
    private javax.swing.JButton btnMenuChuyenDi;
    private javax.swing.JButton btnMenuDatVe;
    private javax.swing.JButton btnMenuPhuongTien;
    private javax.swing.JButton btnMenuThongKe;
    private javax.swing.JButton btnMenuTuyenDuong;
    private javax.swing.JButton btnMenuVeDaBan;
    private javax.swing.JComboBox<String> cbLoaiPT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JTable tbChuyenDi;
    private javax.swing.JTextField txtGhe;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaChuyen;
    private javax.swing.JTextField txtSdt;
    // End of variables declaration//GEN-END:variables
}
