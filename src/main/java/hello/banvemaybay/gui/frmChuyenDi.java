package hello.banvemaybay.gui;

import hello.banvemaybay.db.DBConnection;
import hello.banvemaybay.model.ChuyenDi;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class frmChuyenDi extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmChuyenDi.class.getName());
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private javax.swing.table.DefaultTableModel model;
    private ArrayList<String> dsMaTuyen = new ArrayList<>();
    private ArrayList<String> dsMaPT = new ArrayList<>();
    String selectedId = "";
    String selectedTrangThai = "";

    public frmChuyenDi() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(241, 244, 247));
        pnlMenu.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 211, 219)));
        model = new javax.swing.table.DefaultTableModel(
                new Object[]{"Mã chuyến", "Điểm đi", "Điểm đến", "Phương tiện", "Ngày đi", "Giờ đi", "Giá vé", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbChuyenDi.setModel(model);
        loadComboBoxes();
        loadData();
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
        cbMaTuyen = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cbMaPT = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        spnNgayDi = new javax.swing.JSpinner();
        jLabel5 = new javax.swing.JLabel();
        txtGioDi = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtGiaVe = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cbTrangThai = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cbLocLoaiPT = new javax.swing.JComboBox<>();
        btnCreate = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbChuyenDi = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý Chuyến đi (Máy bay / Xe khách)");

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

        btnMenuChuyenDi.setBackground(new java.awt.Color(0, 100, 224));
        btnMenuChuyenDi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMenuChuyenDi.setForeground(new java.awt.Color(255, 255, 255));
        btnMenuChuyenDi.setText("Chuyến đi");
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

        jLabel1.setText("Mã chuyến");

        jLabel2.setText("Tuyến đường");

        jLabel3.setText("Phương tiện");

        jLabel4.setText("Ngày đi");

        spnNgayDi.setModel(new javax.swing.SpinnerDateModel());
        spnNgayDi.setEditor(new javax.swing.JSpinner.DateEditor(spnNgayDi, "dd/MM/yyyy"));

        jLabel5.setText("Giờ đi (HH:mm)");

        jLabel6.setText("Giá vé");

        jLabel7.setText("Trạng thái");

        cbTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mở bán", "Hết vé", "Đã khởi hành", "Đã hủy" }));

        jLabel8.setText("Tìm kiếm");

        cbLocLoaiPT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Máy bay", "Xe khách" }));
        cbLocLoaiPT.addActionListener(this::cbLocLoaiPTActionPerformed);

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

        btnSearch.setBackground(new java.awt.Color(228, 233, 238));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(10, 19, 23));
        btnSearch.setText("Tìm kiếm");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnCancel.setBackground(new java.awt.Color(228, 233, 238));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(10, 19, 23));
        btnCancel.setText("Hủy");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        tbChuyenDi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã chuyến", "Điểm đi", "Điểm đến", "Phương tiện", "Ngày đi", "Giờ đi", "Giá vé", "Trạng thái"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMaChuyen)
                            .addComponent(cbMaTuyen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbMaPT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(spnNgayDi))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtGioDi)
                            .addComponent(txtGiaVe)
                            .addComponent(cbTrangThai, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtTimKiem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbLocLoaiPT, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(btnCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(txtMaChuyen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtGioDi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cbMaTuyen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(txtGiaVe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbMaPT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(cbTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(spnNgayDi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbLocLoaiPT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreate)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete)
                    .addComponent(btnSearch)
                    .addComponent(btnCancel))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // ==================== 1. TẢI DỮ LIỆU & TÌM KIẾM ====================

    private void loadComboBoxes() {
        cbMaTuyen.removeAllItems();
        cbMaPT.removeAllItems();
        dsMaTuyen.clear();
        dsMaPT.clear();
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }

            PreparedStatement ps1 = con.prepareStatement("SELECT ma_tuyen, diem_di, diem_den FROM tuyen_duong ORDER BY ma_tuyen");
            ResultSet rs1 = ps1.executeQuery();
            while (rs1.next()) {
                dsMaTuyen.add(rs1.getString("ma_tuyen"));
                cbMaTuyen.addItem(rs1.getString("diem_di") + " -> " + rs1.getString("diem_den"));
            }

            PreparedStatement ps2 = con.prepareStatement("SELECT ma_pt, loai_pt, so_hieu FROM phuong_tien ORDER BY ma_pt");
            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                dsMaPT.add(rs2.getString("ma_pt"));
                cbMaPT.addItem(rs2.getString("loai_pt") + " - " + rs2.getString("so_hieu"));
            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách tuyến/phương tiện: " + e.getMessage());
        }
    }

    private void capNhatChuyenDaKhoiHanh(Connection con) throws Exception {
        String sql = "UPDATE chuyen_di SET trang_thai = 'Đã khởi hành' "
                + "WHERE trang_thai IN ('Mở bán', 'Còn vé', 'Hết vé') "
                + "AND (ngay_di < CURDATE() OR (ngay_di = CURDATE() AND gio_di <= DATE_FORMAT(NOW(), '%H:%i')))";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.executeUpdate();
    }

    private void doDuLieuLenBang(ResultSet rs) throws Exception {
        while (rs.next()) {
            Date ngayDi = rs.getDate("ngay_di");
            String ngayStr = "";
            if (ngayDi != null) {
                ngayStr = sdf.format(ngayDi);
            }
            String phuongTien = rs.getString("loai_pt") + " - " + rs.getString("so_hieu");
            model.addRow(new Object[]{
                rs.getString("ma_chuyen"),
                rs.getString("diem_di"),
                rs.getString("diem_den"),
                phuongTien,
                ngayStr,
                rs.getString("gio_di"),
                rs.getInt("gia_ve"),
                rs.getString("trang_thai")
            });
        }
    }

    private void loadData() {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Không kết nối được CSDL! Hãy bật MySQL trong XAMPP.");
                return;
            }
            capNhatChuyenDaKhoiHanh(con);
            String sql = "SELECT cd.ma_chuyen, td.diem_di, td.diem_den, pt.loai_pt, pt.so_hieu, "
                    + "cd.ngay_di, cd.gio_di, cd.gia_ve, cd.trang_thai "
                    + "FROM chuyen_di cd "
                    + "JOIN tuyen_duong td ON cd.ma_tuyen = td.ma_tuyen "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            doDuLieuLenBang(rs);
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải chuyến đi: " + e.getMessage());
        }
    }

    private void timKiem() {
        String keyword = txtTimKiem.getText().trim();
        String loaiPT = cbLocLoaiPT.getSelectedItem().toString();

        if (keyword.isEmpty() && loaiPT.equals("Tất cả")) {
            loadData();
            return;
        }

        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            capNhatChuyenDaKhoiHanh(con);

            String sql = "SELECT cd.ma_chuyen, td.diem_di, td.diem_den, pt.loai_pt, pt.so_hieu, "
                    + "cd.ngay_di, cd.gio_di, cd.gia_ve, cd.trang_thai "
                    + "FROM chuyen_di cd "
                    + "JOIN tuyen_duong td ON cd.ma_tuyen = td.ma_tuyen "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt "
                    + "WHERE 1=1";

            if (!keyword.isEmpty()) {
                sql += " AND (cd.ma_chuyen LIKE ? OR td.diem_di LIKE ? OR td.diem_den LIKE ? OR pt.so_hieu LIKE ?)";
            }
            if (!loaiPT.equals("Tất cả")) {
                sql += " AND pt.loai_pt = ?";
            }

            PreparedStatement ps = con.prepareStatement(sql);
            int idx = 1;
            if (!keyword.isEmpty()) {
                String kw = "%" + keyword + "%";
                ps.setString(idx++, kw);
                ps.setString(idx++, kw);
                ps.setString(idx++, kw);
                ps.setString(idx++, kw);
            }
            if (!loaiPT.equals("Tất cả")) {
                ps.setString(idx, loaiPT);
            }

            ResultSet rs = ps.executeQuery();
            doDuLieuLenBang(rs);
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tìm kiếm chuyến đi: " + e.getMessage());
        }
    }

    // ==================== 2. KIỂM TRA DỮ LIỆU ĐẦU VÀO ====================

    private boolean kiemTraGioDi(String gioDi) {
        return gioDi.matches("^([01][0-9]|2[0-3]):[0-5][0-9]$");
    }

    private boolean laThoiGianQuaKhu(Date sqlDate, String gioDi) {
        LocalDate ngay = sqlDate.toLocalDate();
        LocalDate homNay = LocalDate.now();
        if (ngay.isBefore(homNay)) {
            return true;
        }
        if (ngay.isEqual(homNay)) {
            LocalTime gio = LocalTime.parse(gioDi);
            if (!gio.isAfter(LocalTime.now())) {
                return true;
            }
        }
        return false;
    }

    // ==================== 3. CHUYỂN MÀN HÌNH MENU ====================

    private void btnMenuTuyenDuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuTuyenDuongActionPerformed
        new frmTuyenDuong().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuTuyenDuongActionPerformed

    private void btnMenuPhuongTienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuPhuongTienActionPerformed
        new frmPhuongTien().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuPhuongTienActionPerformed

    private void btnMenuDatVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuDatVeActionPerformed
        new frmDatVe().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuDatVeActionPerformed

    private void btnMenuVeDaBanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuVeDaBanActionPerformed
        new frmVeDaBan().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuVeDaBanActionPerformed

    private void btnMenuThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuThongKeActionPerformed
        new frmThongKe().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuThongKeActionPerformed

    // ==================== 4. SỰ KIỆN CÁC NÚT & BẢNG ====================

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
        String maChuyen = txtMaChuyen.getText().trim();
        String gioDi = txtGioDi.getText().trim();
        String giaVeText = txtGiaVe.getText().trim();

        if (maChuyen.isEmpty() || gioDi.isEmpty() || giaVeText.isEmpty()
                || cbMaTuyen.getSelectedItem() == null || cbMaPT.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin chuyến đi!");
            return;
        }

        if (!kiemTraGioDi(gioDi)) {
            JOptionPane.showMessageDialog(this, "Giờ đi không hợp lệ! Vui lòng nhập theo dạng HH:mm (vd: 08:30).");
            return;
        }

        int giaVe;
        try {
            giaVe = Integer.parseInt(giaVeText);
            if (giaVe <= 0) {
                JOptionPane.showMessageDialog(this, "Giá vé phải lớn hơn 0!");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Giá vé phải là số nguyên!");
            return;
        }

        String maTuyen = dsMaTuyen.get(cbMaTuyen.getSelectedIndex());
        String maPt = dsMaPT.get(cbMaPT.getSelectedIndex());
        java.util.Date utilDate = (java.util.Date) spnNgayDi.getValue();
        Date sqlDate = new Date(utilDate.getTime());
        if (laThoiGianQuaKhu(sqlDate, gioDi)) {
            JOptionPane.showMessageDialog(this, "Ngày giờ khởi hành phải ở trong tương lai!");
            return;
        }
        String trangThai = cbTrangThai.getSelectedItem().toString();

        ChuyenDi cd = new ChuyenDi(maChuyen, maTuyen, maPt, sqlDate.toLocalDate(), gioDi, giaVe, trangThai);

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            String sql = "INSERT INTO chuyen_di(ma_chuyen, ma_tuyen, ma_pt, ngay_di, gio_di, gia_ve, trang_thai) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cd.getMaChuyen());
            ps.setString(2, cd.getMaTuyen());
            ps.setString(3, cd.getMaPt());
            ps.setDate(4, Date.valueOf(cd.getNgayDi()));
            ps.setString(5, cd.getGioDi());
            ps.setInt(6, cd.getGiaVe());
            ps.setString(7, cd.getTrangThai());
            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Thêm chuyến đi thành công!");
            btnCancelActionPerformed(null);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm chuyến (có thể trùng mã chuyến): " + e.getMessage());
        }
    }//GEN-LAST:event_btnCreateActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (selectedId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chuyến đi trên bảng để sửa!");
            return;
        }
        if (selectedTrangThai.equals("Đã khởi hành")) {
            JOptionPane.showMessageDialog(this, "Chuyến đã khởi hành, không thể sửa để bảo toàn lịch sử!");
            return;
        }

        String gioDi = txtGioDi.getText().trim();
        String giaVeText = txtGiaVe.getText().trim();
        if (gioDi.isEmpty() || giaVeText.isEmpty()
                || cbMaTuyen.getSelectedItem() == null || cbMaPT.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        if (!kiemTraGioDi(gioDi)) {
            JOptionPane.showMessageDialog(this, "Giờ đi không hợp lệ! Vui lòng nhập theo dạng HH:mm (vd: 08:30).");
            return;
        }

        int giaVe;
        try {
            giaVe = Integer.parseInt(giaVeText);
            if (giaVe <= 0) {
                JOptionPane.showMessageDialog(this, "Giá vé phải lớn hơn 0!");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Giá vé phải là số nguyên!");
            return;
        }

        String maTuyen = dsMaTuyen.get(cbMaTuyen.getSelectedIndex());
        String maPt = dsMaPT.get(cbMaPT.getSelectedIndex());
        java.util.Date utilDate = (java.util.Date) spnNgayDi.getValue();
        Date sqlDate = new Date(utilDate.getTime());
        if (laThoiGianQuaKhu(sqlDate, gioDi)) {
            JOptionPane.showMessageDialog(this, "Ngày giờ khởi hành phải ở trong tương lai!");
            return;
        }
        String trangThai = cbTrangThai.getSelectedItem().toString();

        ChuyenDi cd = new ChuyenDi(selectedId, maTuyen, maPt, sqlDate.toLocalDate(), gioDi, giaVe, trangThai);

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            String sql = "UPDATE chuyen_di SET ma_tuyen = ?, ma_pt = ?, ngay_di = ?, gio_di = ?, gia_ve = ?, trang_thai = ? "
                    + "WHERE ma_chuyen = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cd.getMaTuyen());
            ps.setString(2, cd.getMaPt());
            ps.setDate(3, Date.valueOf(cd.getNgayDi()));
            ps.setString(4, cd.getGioDi());
            ps.setInt(5, cd.getGiaVe());
            ps.setString(6, cd.getTrangThai());
            ps.setString(7, cd.getMaChuyen());
            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Cập nhật chuyến đi thành công!");
            btnCancelActionPerformed(null);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật chuyến đi: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (selectedId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chuyến đi trên bảng để xóa!");
            return;
        }
        if (selectedTrangThai.equals("Đã khởi hành")) {
            JOptionPane.showMessageDialog(this, "Chuyến đã khởi hành, không thể xóa để bảo toàn lịch sử!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, "Bạn có chắc muốn xóa chuyến " + selectedId + "?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            String sql = "DELETE FROM chuyen_di WHERE ma_chuyen = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, selectedId);
            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Xóa chuyến đi thành công!");
            btnCancelActionPerformed(null);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể xóa chuyến này (đã có vé được đặt)!");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        timKiem();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void cbLocLoaiPTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbLocLoaiPTActionPerformed
        timKiem();
    }//GEN-LAST:event_cbLocLoaiPTActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        txtMaChuyen.setText("");
        txtMaChuyen.setEditable(true);
        if (cbMaTuyen.getItemCount() > 0) {
            cbMaTuyen.setSelectedIndex(0);
        }
        if (cbMaPT.getItemCount() > 0) {
            cbMaPT.setSelectedIndex(0);
        }
        spnNgayDi.setValue(new java.util.Date());
        txtGioDi.setText("");
        txtGiaVe.setText("");
        cbTrangThai.setSelectedIndex(0);
        txtTimKiem.setText("");
        cbLocLoaiPT.setSelectedIndex(0);
        selectedId = "";
        selectedTrangThai = "";
        tbChuyenDi.clearSelection();
        loadData();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void tbChuyenDiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbChuyenDiMouseClicked
        int row = tbChuyenDi.getSelectedRow();
        if (row == -1) {
            return;
        }
        selectedId = model.getValueAt(row, 0).toString();
        txtMaChuyen.setText(selectedId);
        txtMaChuyen.setEditable(false);
        String tuyen = model.getValueAt(row, 1).toString() + " -> " + model.getValueAt(row, 2).toString();
        cbMaTuyen.setSelectedItem(tuyen);
        cbMaPT.setSelectedItem(model.getValueAt(row, 3).toString());
        try {
            spnNgayDi.setValue(sdf.parse(model.getValueAt(row, 4).toString()));
        } catch (Exception e) {
        }
        txtGioDi.setText(model.getValueAt(row, 5).toString());
        txtGiaVe.setText(model.getValueAt(row, 6).toString());
        selectedTrangThai = model.getValueAt(row, 7).toString();
        cbTrangThai.setSelectedItem(selectedTrangThai);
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
        java.awt.EventQueue.invokeLater(() -> new frmChuyenDi().setVisible(true));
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
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cbLocLoaiPT;
    private javax.swing.JComboBox<String> cbMaPT;
    private javax.swing.JComboBox<String> cbMaTuyen;
    private javax.swing.JComboBox<String> cbTrangThai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JSpinner spnNgayDi;
    private javax.swing.JTable tbChuyenDi;
    private javax.swing.JTextField txtGiaVe;
    private javax.swing.JTextField txtGioDi;
    private javax.swing.JTextField txtMaChuyen;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
