package hello.banvemaybay.gui;

public class frmVeDaBan extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmVeDaBan.class.getName());
    private javax.swing.table.DefaultTableModel model;
    String selectedMaVe = "";

    public frmVeDaBan() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(241, 244, 247));
        pnlMenu.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 211, 219)));
        model = new javax.swing.table.DefaultTableModel(
                new Object[]{"Mã vé", "Mã chuyến", "Khách hàng", "SĐT", "Ghế", "Ngày đặt", "Tổng tiền", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbVeDaBan.setModel(model);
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
        txtMaVe = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnHuyVe = new javax.swing.JButton();
        btnInVe = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbVeDaBan = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý Vé đã bán");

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

        btnMenuDatVe.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuDatVe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuDatVe.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuDatVe.setText("Đặt vé");
        btnMenuDatVe.addActionListener(this::btnMenuDatVeActionPerformed);
        pnlMenu.add(btnMenuDatVe);

        btnMenuVeDaBan.setBackground(new java.awt.Color(0, 100, 224));
        btnMenuVeDaBan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuVeDaBan.setForeground(new java.awt.Color(255, 255, 255));
        btnMenuVeDaBan.setText("Vé đã bán");
        pnlMenu.add(btnMenuVeDaBan);

        btnMenuThongKe.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuThongKe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuThongKe.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuThongKe.setText("Thống kê");
        btnMenuThongKe.addActionListener(this::btnMenuThongKeActionPerformed);
        pnlMenu.add(btnMenuThongKe);

        jLabel1.setText("Mã vé");

        jLabel2.setText("Khách hàng");

        btnSearch.setBackground(new java.awt.Color(228, 233, 238));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(10, 19, 23));
        btnSearch.setText("Tìm kiếm");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnHuyVe.setBackground(new java.awt.Color(227, 25, 59));
        btnHuyVe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHuyVe.setForeground(new java.awt.Color(255, 255, 255));
        btnHuyVe.setText("Hủy vé");
        btnHuyVe.addActionListener(this::btnHuyVeActionPerformed);

        btnInVe.setBackground(new java.awt.Color(228, 233, 238));
        btnInVe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInVe.setForeground(new java.awt.Color(10, 19, 23));
        btnInVe.setText("In vé");
        btnInVe.addActionListener(this::btnInVeActionPerformed);

        btnCancel.setBackground(new java.awt.Color(228, 233, 238));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(10, 19, 23));
        btnCancel.setText("Làm mới");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        tbVeDaBan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã vé", "Mã chuyến", "Khách hàng", "SĐT", "Ghế", "Ngày đặt", "Tổng tiền", "Trạng thái"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbVeDaBan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbVeDaBanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbVeDaBan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 760, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtMaVe)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtHoTen))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(160, 160, 160)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnHuyVe, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnInVe, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(txtMaVe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSearch)
                    .addComponent(btnHuyVe)
                    .addComponent(btnInVe)
                    .addComponent(btnCancel))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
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

    private void btnMenuDatVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuDatVeActionPerformed
        new frmDatVe().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuDatVeActionPerformed

    private void btnMenuThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuThongKeActionPerformed
        new frmThongKe().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuThongKeActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnHuyVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyVeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHuyVeActionPerformed

    private void btnInVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInVeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnInVeActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        txtMaVe.setText("");
        txtHoTen.setText("");
        selectedMaVe = "";
        tbVeDaBan.clearSelection();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void tbVeDaBanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVeDaBanMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbVeDaBanMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new frmVeDaBan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnHuyVe;
    private javax.swing.JButton btnInVe;
    private javax.swing.JButton btnMenuChuyenDi;
    private javax.swing.JButton btnMenuDatVe;
    private javax.swing.JButton btnMenuPhuongTien;
    private javax.swing.JButton btnMenuThongKe;
    private javax.swing.JButton btnMenuTuyenDuong;
    private javax.swing.JButton btnMenuVeDaBan;
    private javax.swing.JButton btnSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JTable tbVeDaBan;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaVe;
    // End of variables declaration//GEN-END:variables
}
