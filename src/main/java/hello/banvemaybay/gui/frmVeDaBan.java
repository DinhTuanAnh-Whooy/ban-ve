package hello.banvemaybay.gui;

import hello.banvemaybay.db.DBConnection;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;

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
        loadDataVe("", "");
    }

    private void loadDataVe(String maVe, String hoTen) {
        model.setRowCount(0);
        String sql = "SELECT ma_ve, ma_chuyen, ho_ten, sdt, ghe, ngay_dat, tong_tien, trang_thai "
                   + "FROM ve "
                   + "WHERE ma_ve LIKE ? AND ho_ten LIKE ? "
                   + "ORDER BY ngay_dat DESC";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Không thể kết nối CSDL! Hãy kiểm tra XAMPP.", "Lỗi kết nối", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + maVe + "%");
                ps.setString(2, "%" + hoTen + "%");
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("ma_ve"),
                        rs.getString("ma_chuyen"),
                        rs.getString("ho_ten"),
                        rs.getString("sdt"),
                        rs.getString("ghe"),
                        rs.getString("ngay_dat"),
                        rs.getLong("tong_tien"),
                        rs.getString("trang_thai")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách vé: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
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
        pnlMenu.setLayout(new java.awt.FlowLayout(0, 8, 8));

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

        txtMaVe.addActionListener(this::txtMaVeActionPerformed);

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
String maVe = txtMaVe.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        loadDataVe(maVe, hoTen);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnHuyVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyVeActionPerformed
int row = tbVeDaBan.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một vé trên bảng để hủy!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maVe = tbVeDaBan.getValueAt(row, 0).toString();
        String trangThai = tbVeDaBan.getValueAt(row, 7).toString();

        // Bảo vệ dữ liệu: Không cho hủy vé đã hủy trước đó
        if (trangThai.equalsIgnoreCase("Đã hủy")) {
            JOptionPane.showMessageDialog(this, "Vé " + maVe + " đã ở trạng thái Đã hủy!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn hủy vé " + maVe + " không?",
                "Xác nhận hủy vé",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "UPDATE ve SET trang_thai = 'Đã hủy' WHERE ma_ve = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, maVe);
                int affected = ps.executeUpdate();

                if (affected > 0) {
                    JOptionPane.showMessageDialog(this, "Hủy vé " + maVe + " thành công!");
                    selectedMaVe = "";
                    loadDataVe(txtMaVe.getText().trim(), txtHoTen.getText().trim());
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi hủy vé: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnHuyVeActionPerformed

    private void btnInVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInVeActionPerformed
int row = tbVeDaBan.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một vé trên bảng để in!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DecimalFormat df = new DecimalFormat("#,###");
        String maVe = tbVeDaBan.getValueAt(row, 0).toString();
        String maChuyen = tbVeDaBan.getValueAt(row, 1).toString();
        String hoTen = tbVeDaBan.getValueAt(row, 2).toString();
        String sdt = tbVeDaBan.getValueAt(row, 3).toString();
        String ghe = tbVeDaBan.getValueAt(row, 4).toString();
        String ngayDat = tbVeDaBan.getValueAt(row, 5).toString();
        long tongTien = Long.parseLong(tbVeDaBan.getValueAt(row, 6).toString());
        String trangThai = tbVeDaBan.getValueAt(row, 7).toString();

        // Lấy thêm thông tin hành trình (Điểm đi -> Điểm đến, Ngày đi, Giờ đi, Loại PT) từ CSDL để phiếu vé đầy đủ
        String hanhTrinh = "N/A";
        String thoiGianDi = "N/A";
        String loaiPT = "N/A";

        String sqlInfo = "SELECT td.diem_di, td.diem_den, cd.ngay_di, cd.gio_di, pt.loai_pt, pt.so_hieu "
                       + "FROM chuyen_di cd "
                       + "JOIN tuyen_duong td ON cd.ma_tuyen = td.ma_tuyen "
                       + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt "
                       + "WHERE cd.ma_chuyen = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlInfo)) {
            ps.setString(1, maChuyen);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                hanhTrinh = rs.getString("diem_di") + " -> " + rs.getString("diem_den");
                thoiGianDi = rs.getString("ngay_di") + " lúc " + rs.getString("gio_di");
                loaiPT = rs.getString("loai_pt") + " (" + rs.getString("so_hieu") + ")";
            }
        } catch (SQLException e) {
            // Nếu lỗi truy vấn phụ vẫn cho in các thông tin cơ bản trên bảng
        }

        String phieuVe = "==============================================\n"
                       + "           PHIẾU VÉ HÀNH KHÁCH ĐIỆN TỬ        \n"
                       + "==============================================\n"
                       + "Mã vé         : " + maVe + "\n"
                       + "Hành khách    : " + hoTen + "\n"
                       + "Số điện thoại : " + sdt + "\n"
                       + "----------------------------------------------\n"
                       + "Mã chuyến     : " + maChuyen + "\n"
                       + "Phương tiện   : " + loaiPT + "\n"
                       + "Hành trình    : " + hanhTrinh + "\n"
                       + "Khởi hành     : " + thoiGianDi + "\n"
                       + "Vị trí ghế    : " + ghe + "\n"
                       + "----------------------------------------------\n"
                       + "Ngày đặt vé   : " + ngayDat + "\n"
                       + "Tổng tiền     : " + df.format(tongTien) + " VNĐ\n"
                       + "Trạng thái    : " + trangThai + "\n"
                       + "==============================================";

        // 1. Hiển thị phiếu vé trên hộp thoại JOptionPane
        JOptionPane.showMessageDialog(this, phieuVe, "In Phiếu Vé - " + maVe, JOptionPane.INFORMATION_MESSAGE);

        // 2. Xuất ra file .txt (xử lý ngoại lệ IOException)
        String fileName = "PhieuVe_" + maVe + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(phieuVe);
            JOptionPane.showMessageDialog(this, "Đã lưu phiếu vé ra file: " + fileName);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xuất file vé: " + e.getMessage(), "Lỗi File", JOptionPane.ERROR_MESSAGE);
        }    }//GEN-LAST:event_btnInVeActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
    txtMaVe.setText("");
        txtHoTen.setText("");
        selectedMaVe = "";
        tbVeDaBan.clearSelection();
        loadDataVe("", ""); // Nạp lại toàn bộ danh sách vé ban đầu
    }//GEN-LAST:event_btnCancelActionPerformed

    private void tbVeDaBanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVeDaBanMouseClicked
int row = tbVeDaBan.getSelectedRow();
        if (row != -1) {
            selectedMaVe = tbVeDaBan.getValueAt(row, 0).toString();
        }
    }//GEN-LAST:event_tbVeDaBanMouseClicked

    private void txtMaVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaVeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaVeActionPerformed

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
