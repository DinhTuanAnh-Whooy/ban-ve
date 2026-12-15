package hello.banvemaybay.gui;

import hello.banvemaybay.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;

public class frmThongKe extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmThongKe.class.getName());
    private javax.swing.table.DefaultTableModel model;

    public frmThongKe() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(241, 244, 247));
        pnlMenu.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 211, 219)));
        model = new javax.swing.table.DefaultTableModel(new Object[]{"Tuyến đường", "Số vé", "Doanh thu"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbThongKe.setModel(model);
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
        spnTuNgay = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        spnDenNgay = new javax.swing.JSpinner();
        btnThongKe = new javax.swing.JButton();
        lblTongVe = new javax.swing.JLabel();
        lblDoanhThu = new javax.swing.JLabel();
        lblVeHuy = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbThongKe = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Thống kê doanh thu");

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

        btnMenuVeDaBan.setBackground(new java.awt.Color(241, 244, 247));
        btnMenuVeDaBan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuVeDaBan.setForeground(new java.awt.Color(68, 85, 100));
        btnMenuVeDaBan.setText("Vé đã bán");
        btnMenuVeDaBan.addActionListener(this::btnMenuVeDaBanActionPerformed);
        pnlMenu.add(btnMenuVeDaBan);

        btnMenuThongKe.setBackground(new java.awt.Color(0, 100, 224));
        btnMenuThongKe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuThongKe.setForeground(new java.awt.Color(255, 255, 255));
        btnMenuThongKe.setText("Thống kê");
        pnlMenu.add(btnMenuThongKe);

        jLabel1.setText("Từ ngày");

        spnTuNgay.setModel(new javax.swing.SpinnerDateModel());
        spnTuNgay.setEditor(new javax.swing.JSpinner.DateEditor(spnTuNgay, "dd/MM/yyyy"));

        jLabel2.setText("Đến ngày");

        spnDenNgay.setModel(new javax.swing.SpinnerDateModel());
        spnDenNgay.setEditor(new javax.swing.JSpinner.DateEditor(spnDenNgay, "dd/MM/yyyy"));

        btnThongKe.setBackground(new java.awt.Color(0, 100, 224));
        btnThongKe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnThongKe.setForeground(new java.awt.Color(255, 255, 255));
        btnThongKe.setText("Thống kê");
        btnThongKe.addActionListener(this::btnThongKeActionPerformed);

        lblTongVe.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTongVe.setForeground(new java.awt.Color(0, 100, 224));
        lblTongVe.setText("Tổng vé bán: 0");

        lblDoanhThu.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDoanhThu.setForeground(new java.awt.Color(13, 134, 38));
        lblDoanhThu.setText("Tổng doanh thu: 0 đ");

        lblVeHuy.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblVeHuy.setForeground(new java.awt.Color(227, 25, 59));
        lblVeHuy.setText("Vé đã hủy: 0");

        tbThongKe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tuyến đường", "Số vé", "Doanh thu"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Long.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tbThongKe);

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
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(spnTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(spnDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTongVe, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblVeHuy, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(spnTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(spnDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThongKe))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTongVe)
                    .addComponent(lblDoanhThu)
                    .addComponent(lblVeHuy))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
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

    private void btnMenuVeDaBanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuVeDaBanActionPerformed
        new frmVeDaBan().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuVeDaBanActionPerformed

    private void btnThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThongKeActionPerformed
// 1. Lấy ngày từ 2 ô JSpinner trên giao diện
    java.util.Date tuNgayUtil = (java.util.Date) spnTuNgay.getValue();
    java.util.Date denNgayUtil = (java.util.Date) spnDenNgay.getValue();

    // Kiểm tra điều kiện ngày hợp lệ (ăn điểm kiểm tra dữ liệu đầu vào)
    if (tuNgayUtil.after(denNgayUtil)) {
        JOptionPane.showMessageDialog(this, "Từ ngày không được lớn hơn Đến ngày!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Chuyển sang định dạng ngày của SQL
    java.sql.Date tuNgaySql = new java.sql.Date(tuNgayUtil.getTime());
    java.sql.Date denNgaySql = new java.sql.Date(denNgayUtil.getTime());
    DecimalFormat df = new DecimalFormat("#,###");

    // 2. Câu SQL tính 3 con số tổng (Tổng vé, Tổng doanh thu vé không hủy, Số vé đã hủy)
    String sqlTongQuan = "SELECT "
            + "COUNT(*) AS tong_ve, "
            + "COALESCE(SUM(CASE WHEN trang_thai <> 'Đã hủy' THEN tong_tien ELSE 0 END), 0) AS doanh_thu, "
            + "COALESCE(SUM(CASE WHEN trang_thai = 'Đã hủy' THEN 1 ELSE 0 END), 0) AS ve_huy "
            + "FROM ve "
            + "WHERE DATE(ngay_dat) BETWEEN ? AND ?";

    // 3. Câu SQL nhóm theo tuyến đường đổ ra 3 cột của bảng tbThongKe
    String sqlTheoTuyen = "SELECT CONCAT(td.diem_di, ' - ', td.diem_den) AS tuyen_duong, "
            + "COUNT(v.ma_ve) AS so_ve, "
            + "COALESCE(SUM(CASE WHEN v.trang_thai <> 'Đã hủy' THEN v.tong_tien ELSE 0 END), 0) AS doanh_thu_tuyen "
            + "FROM ve v "
            + "JOIN chuyen_di cd ON v.ma_chuyen = cd.ma_chuyen "
            + "JOIN tuyen_duong td ON cd.ma_tuyen = td.ma_tuyen "
            + "WHERE DATE(v.ngay_dat) BETWEEN ? AND ? "
            + "GROUP BY td.ma_tuyen, td.diem_di, td.diem_den";

    try (Connection conn = DBConnection.getConnection()) {
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Không thể kết nối CSDL! Hãy kiểm tra XAMPP.", "Lỗi kết nối", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Chạy câu lệnh 1 cập nhật 3 JLabel
        try (PreparedStatement ps1 = conn.prepareStatement(sqlTongQuan)) {
            ps1.setDate(1, tuNgaySql);
            ps1.setDate(2, denNgaySql);
            ResultSet rs1 = ps1.executeQuery();
            if (rs1.next()) {
                lblTongVe.setText("Tổng vé bán: " + rs1.getInt("tong_ve"));
                lblDoanhThu.setText("Tổng doanh thu: " + df.format(rs1.getDouble("doanh_thu")) + " đ");
                lblVeHuy.setText("Vé đã hủy: " + rs1.getInt("ve_huy"));
            }
        }

        // Chạy câu lệnh 2 đổ vào biến 'model' của tbThongKe
        model.setRowCount(0);
        try (PreparedStatement ps2 = conn.prepareStatement(sqlTheoTuyen)) {
            ps2.setDate(1, tuNgaySql);
            ps2.setDate(2, denNgaySql);
            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                model.addRow(new Object[]{
                    rs2.getString("tuyen_duong"),
                    rs2.getInt("so_ve"),
                    rs2.getLong("doanh_thu_tuyen")
                });
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Lỗi truy vấn thống kê: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
    }    }//GEN-LAST:event_btnThongKeActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new frmThongKe().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMenuChuyenDi;
    private javax.swing.JButton btnMenuDatVe;
    private javax.swing.JButton btnMenuPhuongTien;
    private javax.swing.JButton btnMenuThongKe;
    private javax.swing.JButton btnMenuTuyenDuong;
    private javax.swing.JButton btnMenuVeDaBan;
    private javax.swing.JButton btnThongKe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDoanhThu;
    private javax.swing.JLabel lblTongVe;
    private javax.swing.JLabel lblVeHuy;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JSpinner spnDenNgay;
    private javax.swing.JSpinner spnTuNgay;
    private javax.swing.JTable tbThongKe;
    // End of variables declaration//GEN-END:variables
}
