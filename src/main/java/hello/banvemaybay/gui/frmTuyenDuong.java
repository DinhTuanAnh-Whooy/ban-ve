package hello.banvemaybay.gui;

import hello.banvemaybay.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class frmTuyenDuong extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(frmTuyenDuong.class.getName());
    private javax.swing.table.DefaultTableModel model;
    String selectedId = "";

    public frmTuyenDuong() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(241, 244, 247));
        pnlMenu.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 211, 219)));
        model = new javax.swing.table.DefaultTableModel(
                new Object[]{"Mã tuyến", "Điểm đi", "Điểm đến", "Khoảng cách"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbTuyenDuong.setModel(model);
        loadData();
    }

    private void loadData() {
        loadData("");
    }

    private void loadData(String keyword) {
        model.setRowCount(0);

        Connection con = DBConnection.getConnection();

        if (con == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không kết nối được CSDL! Hãy bật MySQL."
            );
            return;
        }

        String sql = """
        SELECT ma_tuyen, diem_di, diem_den, khoang_cach
        FROM tuyen_duong
        WHERE ma_tuyen LIKE ?
           OR diem_di LIKE ?
           OR diem_den LIKE ?
        """;

        try (con;
                PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword.trim() + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("ma_tuyen"),
                        rs.getString("diem_di"),
                        rs.getString("diem_den"),
                        rs.getInt("khoang_cach")
                    });
                }
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Không tìm thấy tuyến đường phù hợp!"
                );
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi tải dữ liệu: " + e.getMessage()
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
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
        txtMaTuyen = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtDiemDi = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtDiemDen = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtKhoangCach = new javax.swing.JTextField();
        btnCreate = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbTuyenDuong = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý Tuyến đường");

        pnlMenu.setBackground(new java.awt.Color(255, 255, 255));
        pnlMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8));

        btnMenuTuyenDuong.setBackground(new java.awt.Color(0, 100, 224));
        btnMenuTuyenDuong.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuTuyenDuong.setForeground(new java.awt.Color(255, 255, 255));
        btnMenuTuyenDuong.setText("Tuyến đường");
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

        jLabel1.setText("Mã tuyến");

        jLabel2.setText("Điểm đi");

        jLabel3.setText("Điểm đến");

        jLabel4.setText("Khoảng cách (km)");

        btnCreate.setBackground(new java.awt.Color(0, 100, 224));
        btnCreate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCreate.setForeground(new java.awt.Color(255, 255, 255));
        btnCreate.setText("Thêm");
        btnCreate.addActionListener(this::btnCreateActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(228, 233, 238));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(10, 19, 23));
        btnUpdate.setText("Sửa");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDelete.setBackground(new java.awt.Color(227, 25, 59));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Xóa");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnCancel.setBackground(new java.awt.Color(228, 233, 238));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(10, 19, 23));
        btnCancel.setText("Hủy");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        tbTuyenDuong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã tuyến", "Điểm đi", "Điểm đến", "Khoảng cách"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbTuyenDuong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTuyenDuongMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbTuyenDuong);

        jButton1.setBackground(new java.awt.Color(228, 233, 238));
        jButton1.setText("Tìm Kiếm");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField1)
                        .addGap(18, 18, 18)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 720, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaTuyen)
                            .addComponent(txtDiemDi)
                            .addComponent(txtDiemDen)
                            .addComponent(txtKhoangCach)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addComponent(btnCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(txtMaTuyen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDiemDi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtDiemDen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtKhoangCach, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreate)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete)
                    .addComponent(btnCancel))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String keyword = jTextField1.getText().trim();

        loadData(keyword);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnMenuPhuongTienActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuPhuongTienActionPerformed
        new frmPhuongTien().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuPhuongTienActionPerformed

    private void btnMenuChuyenDiActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuChuyenDiActionPerformed
        new frmChuyenDi().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuChuyenDiActionPerformed

    private void btnMenuDatVeActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuDatVeActionPerformed
        new frmDatVe().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuDatVeActionPerformed

    private void btnMenuVeDaBanActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuVeDaBanActionPerformed
        new frmVeDaBan().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuVeDaBanActionPerformed

    private void btnMenuThongKeActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuThongKeActionPerformed
        new frmThongKe().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuThongKeActionPerformed

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnCreateActionPerformed
        String maTuyen = txtMaTuyen.getText().trim();
        String diemDi = txtDiemDi.getText().trim();
        String diemDen = txtDiemDen.getText().trim();
        String kcText = txtKhoangCach.getText().trim();

        if (maTuyen.isEmpty() || diemDi.isEmpty() || diemDen.isEmpty() || kcText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        int khoangCach;
        try {
            khoangCach = Integer.parseInt(kcText);

            if (khoangCach < 0) {
                JOptionPane.showMessageDialog(this, "Khoảng cách không được là số âm!");
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Khoảng cách phải là số nguyên!");
            return;
        }

        Connection con = DBConnection.getConnection();
        if (con == null) {
            return;
        }
        String sql = "INSERT INTO tuyen_duong(ma_tuyen, diem_di, diem_den, khoang_cach) VALUES (?, ?, ?, ?)";
        try (con; PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maTuyen);
            ps.setString(2, diemDi);
            ps.setString(3, diemDen);
            ps.setInt(4, khoangCach);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Thêm tuyến đường thành công!");
            loadData();
            btnCancelActionPerformed(null);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm tuyến (có thể trùng mã tuyến): " + e.getMessage());
        }
    }// GEN-LAST:event_btnCreateActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnUpdateActionPerformed
        if (selectedId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một tuyến đường trên bảng để sửa!");
            return;
        }

        String diemDi = txtDiemDi.getText().trim();
        String diemDen = txtDiemDen.getText().trim();
        String kcText = txtKhoangCach.getText().trim();

        if (diemDi.isEmpty() || diemDen.isEmpty() || kcText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        int khoangCach;
        try {
            khoangCach = Integer.parseInt(kcText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Khoảng cách phải là số nguyên!");
            return;
        }

        Connection con = DBConnection.getConnection();
        if (con == null) {
            return;
        }
        String sql = "UPDATE tuyen_duong SET diem_di = ?, diem_den = ?, khoang_cach = ? WHERE ma_tuyen = ?";
        try (con; PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, diemDi);
            ps.setString(2, diemDen);
            ps.setInt(3, khoangCach);
            ps.setString(4, selectedId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Cập nhật tuyến đường thành công!");
            loadData();
            btnCancelActionPerformed(null);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + e.getMessage());
        }
    }// GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnDeleteActionPerformed
        if (selectedId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một tuyến đường trên bảng để xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, "Bạn có chắc muốn xóa tuyến " + selectedId + "?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Connection con = DBConnection.getConnection();
        if (con == null) {
            return;
        }
        String sql = "DELETE FROM tuyen_duong WHERE ma_tuyen = ?";
        try (con; PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, selectedId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Xóa tuyến đường thành công!");
            loadData();
            btnCancelActionPerformed(null);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Không thể xóa tuyến này (đang có chuyến đi sử dụng)!");
        }
    }// GEN-LAST:event_btnDeleteActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnCancelActionPerformed
        txtMaTuyen.setText("");
        txtMaTuyen.setEditable(true);
        txtDiemDi.setText("");
        txtDiemDen.setText("");
        txtKhoangCach.setText("");
        selectedId = "";
        tbTuyenDuong.clearSelection();
    }// GEN-LAST:event_btnCancelActionPerformed

    private void tbTuyenDuongMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tbTuyenDuongMouseClicked
        int row = tbTuyenDuong.getSelectedRow();
        if (row == -1) {
            return;
        }
        selectedId = model.getValueAt(row, 0).toString();
        txtMaTuyen.setText(selectedId);
        txtMaTuyen.setEditable(false);
        txtDiemDi.setText(model.getValueAt(row, 1).toString());
        txtDiemDen.setText(model.getValueAt(row, 2).toString());
        txtKhoangCach.setText(model.getValueAt(row, 3).toString());
    }// GEN-LAST:event_tbTuyenDuongMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new frmTuyenDuong().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnMenuChuyenDi;
    private javax.swing.JButton btnMenuDatVe;
    private javax.swing.JButton btnMenuPhuongTien;
    private javax.swing.JButton btnMenuThongKe;
    private javax.swing.JButton btnMenuTuyenDuong;
    private javax.swing.JButton btnMenuVeDaBan;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JTable tbTuyenDuong;
    private javax.swing.JTextField txtDiemDen;
    private javax.swing.JTextField txtDiemDi;
    private javax.swing.JTextField txtKhoangCach;
    private javax.swing.JTextField txtMaTuyen;
    // End of variables declaration//GEN-END:variables
}
