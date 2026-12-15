package hello.banvemaybay.gui;

import hello.banvemaybay.db.DBConnection;
import hello.banvemaybay.model.Ve;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class frmDatVe extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmDatVe.class.getName());
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private javax.swing.table.DefaultTableModel model;
    String selectedMaChuyen = "";
    int selectedGiaVe = 0;

    public frmDatVe() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(241, 244, 247));
        pnlMenu.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 211, 219)));
        txtMaChuyen.setEditable(false);
        model = new javax.swing.table.DefaultTableModel(
                new Object[] { "Mã chuyến", "Loại", "Điểm đi", "Điểm đến", "Ngày đi", "Giờ đi", "Giá vé" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbChuyenDi.setModel(model);

        txtGhe.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                capNhatTongTien();
            }
        });

        loadChuyenDi();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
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
        btnChonGhe = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbLoaiPT = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtTimDiemDi = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTimDiemDen = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnDatVe = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        lblGheDaDat = new javax.swing.JLabel();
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

        btnChonGhe.setBackground(new java.awt.Color(228, 233, 238));
        btnChonGhe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnChonGhe.setForeground(new java.awt.Color(10, 19, 23));
        btnChonGhe.setText("Chọn ghế");
        btnChonGhe.addActionListener(this::btnChonGheActionPerformed);

        jLabel5.setText("Tổng tiền");

        lblTongTien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTongTien.setForeground(new java.awt.Color(0, 100, 224));
        lblTongTien.setText("0 đ");

        jLabel6.setText("Loại");

        cbLoaiPT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Máy bay", "Xe khách" }));
        cbLoaiPT.addActionListener(this::cbLoaiPTActionPerformed);

        jLabel7.setText("Điểm đi");

        jLabel8.setText("Điểm đến");

        btnSearch.setBackground(new java.awt.Color(228, 233, 238));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(10, 19, 23));
        btnSearch.setText("Tìm kiếm");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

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

        lblGheDaDat.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblGheDaDat.setForeground(new java.awt.Color(68, 85, 100));
        lblGheDaDat.setText("Ghế đã đặt: (chọn một chuyến trên bảng để xem)");

        tbChuyenDi.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {

                },
                new String[] {
                        "Mã chuyến", "Loại", "Điểm đi", "Điểm đến", "Ngày đi", "Giờ đi", "Giá vé"
                }) {
            Class[] types = new Class[] {
                    java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class,
                    java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean[] {
                    false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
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
                        .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblGheDaDat, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 720,
                                                Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING,
                                                                false)
                                                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 95,
                                                                Short.MAX_VALUE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(txtMaChuyen)
                                                        .addComponent(txtHoTen)
                                                        .addComponent(txtSdt))
                                                .addGap(24, 24, 24)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.LEADING,
                                                                        false)
                                                                        .addComponent(jLabel4,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                Short.MAX_VALUE)
                                                                        .addComponent(jLabel5,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                105, Short.MAX_VALUE))
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                .addGroup(layout.createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addGroup(layout.createSequentialGroup()
                                                                                .addComponent(txtGhe)
                                                                                .addPreferredGap(
                                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                .addComponent(btnChonGhe,
                                                                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                        90,
                                                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addComponent(lblTongTien,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                Short.MAX_VALUE)))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGap(36, 36, 36)
                                                                .addComponent(btnDatVe,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 140,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(44, 44, 44)
                                                                .addComponent(btnCancel,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 90,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(0, 0, Short.MAX_VALUE))))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel7)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtTimDiemDi)
                                                .addGap(12, 12, 12)
                                                .addComponent(jLabel8)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtTimDiemDen)
                                                .addGap(12, 12, 12)
                                                .addComponent(jLabel6)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(cbLoaiPT, javax.swing.GroupLayout.PREFERRED_SIZE, 105,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 95,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(16, 16, 16)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtMaChuyen, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4)
                                        .addComponent(txtGhe, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnChonGhe))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5)
                                        .addComponent(lblTongTien))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(txtSdt, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnDatVe)
                                        .addComponent(btnCancel))
                                .addGap(16, 16, 16)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel7)
                                        .addComponent(txtTimDiemDi, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel8)
                                        .addComponent(txtTimDiemDen, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel6)
                                        .addComponent(cbLoaiPT, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnSearch))
                                .addGap(10, 10, 10)
                                .addComponent(lblGheDaDat)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                .addGap(16, 16, 16)));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // ==================== 1. TẢI CHUYẾN ĐI & TÌM KIẾM ====================

    private void capNhatChuyenDaKhoiHanh(Connection con) throws Exception {
        String sqlAuto = "UPDATE chuyen_di SET trang_thai = 'Đã khởi hành' "
                + "WHERE trang_thai IN ('Mở bán', 'Còn vé', 'Hết vé') "
                + "AND (ngay_di < CURDATE() OR (ngay_di = CURDATE() AND gio_di <= DATE_FORMAT(NOW(), '%H:%i')))";
        PreparedStatement psAuto = con.prepareStatement(sqlAuto);
        psAuto.executeUpdate();
    }

    private void doDuLieuLenBang(ResultSet rs) throws Exception {
        while (rs.next()) {
            Date ngayDi = rs.getDate("ngay_di");
            String ngayStr = "";
            if (ngayDi != null) {
                ngayStr = sdf.format(ngayDi);
            }
            model.addRow(new Object[] {
                    rs.getString("ma_chuyen"),
                    rs.getString("loai_pt"),
                    rs.getString("diem_di"),
                    rs.getString("diem_den"),
                    ngayStr,
                    rs.getString("gio_di"),
                    rs.getInt("gia_ve")
            });
        }
    }

    private void loadChuyenDi() {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Không kết nối được CSDL! Hãy bật MySQL trong XAMPP.");
                return;
            }
            capNhatChuyenDaKhoiHanh(con);

            String sql = "SELECT cd.ma_chuyen, pt.loai_pt, td.diem_di, td.diem_den, cd.ngay_di, cd.gio_di, cd.gia_ve "
                    + "FROM chuyen_di cd "
                    + "JOIN tuyen_duong td ON cd.ma_tuyen = td.ma_tuyen "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt "
                    + "WHERE cd.trang_thai IN ('Mở bán', 'Còn vé') "
                    + "AND (cd.ngay_di > CURDATE() OR (cd.ngay_di = CURDATE() AND cd.gio_di > DATE_FORMAT(NOW(), '%H:%i'))) "
                    + "ORDER BY cd.ngay_di, cd.gio_di";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            doDuLieuLenBang(rs);
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách chuyến đi: " + e.getMessage());
        }
    }

    private void timChuyen() {
        String diemDi = txtTimDiemDi.getText().trim();
        String diemDen = txtTimDiemDen.getText().trim();
        String loai = cbLoaiPT.getSelectedItem().toString();

        if (diemDi.isEmpty() && diemDen.isEmpty() && loai.equals("Tất cả")) {
            loadChuyenDi();
            return;
        }

        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            capNhatChuyenDaKhoiHanh(con);

            String sql = "SELECT cd.ma_chuyen, pt.loai_pt, td.diem_di, td.diem_den, cd.ngay_di, cd.gio_di, cd.gia_ve "
                    + "FROM chuyen_di cd "
                    + "JOIN tuyen_duong td ON cd.ma_tuyen = td.ma_tuyen "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt "
                    + "WHERE cd.trang_thai IN ('Mở bán', 'Còn vé') "
                    + "AND (cd.ngay_di > CURDATE() OR (cd.ngay_di = CURDATE() AND cd.gio_di > DATE_FORMAT(NOW(), '%H:%i')))";

            if (!diemDi.isEmpty()) {
                sql += " AND td.diem_di LIKE ?";
            }
            if (!diemDen.isEmpty()) {
                sql += " AND td.diem_den LIKE ?";
            }
            if (!loai.equals("Tất cả")) {
                sql += " AND pt.loai_pt = ?";
            }
            sql += " ORDER BY cd.ngay_di, cd.gio_di";

            PreparedStatement ps = con.prepareStatement(sql);
            int idx = 1;
            if (!diemDi.isEmpty()) {
                ps.setString(idx++, "%" + diemDi + "%");
            }
            if (!diemDen.isEmpty()) {
                ps.setString(idx++, "%" + diemDen + "%");
            }
            if (!loai.equals("Tất cả")) {
                ps.setString(idx, loai);
            }

            ResultSet rs = ps.executeQuery();
            doDuLieuLenBang(rs);
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tìm kiếm chuyến đi: " + e.getMessage());
        }
    }

    // ==================== 2. XỬ LÝ GHẾ & TÍNH TIỀN ====================

    private ArrayList<String> tachDanhSachGhe(String input) {
        ArrayList<String> ds = new ArrayList<>();
        if (input == null || input.trim().isEmpty()) {
            return ds;
        }
        String[] arr = input.split(",");
        for (int i = 0; i < arr.length; i++) {
            String ghe = arr[i].trim().toUpperCase();
            if (!ghe.isEmpty() && !ds.contains(ghe)) {
                ds.add(ghe);
            }
        }
        return ds;
    }

    private ArrayList<String> taoDanhSachGheHopLe(int soGhe) {
        ArrayList<String> ds = new ArrayList<>();
        char[] cot = { 'A', 'B', 'C', 'D' };
        int hang = 1;
        while (ds.size() < soGhe) {
            for (int i = 0; i < cot.length && ds.size() < soGhe; i++) {
                ds.add("" + cot[i] + hang);
            }
            hang++;
        }
        return ds;
    }

    private void hienThiGheDaDat(String maChuyen) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            int tongSoGhe = 0;
            String sqlSoGhe = "SELECT pt.so_ghe FROM chuyen_di cd "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt WHERE cd.ma_chuyen = ?";
            PreparedStatement psSoGhe = con.prepareStatement(sqlSoGhe);
            psSoGhe.setString(1, maChuyen);
            ResultSet rsSoGhe = psSoGhe.executeQuery();
            if (rsSoGhe.next()) {
                tongSoGhe = rsSoGhe.getInt("so_ghe");
            }

            ArrayList<String> gheDaDat = new ArrayList<>();
            String sqlDaDat = "SELECT ghe FROM ve WHERE ma_chuyen = ? AND trang_thai <> 'Đã hủy'";
            PreparedStatement psDaDat = con.prepareStatement(sqlDaDat);
            psDaDat.setString(1, maChuyen);
            ResultSet rsDaDat = psDaDat.executeQuery();
            while (rsDaDat.next()) {
                ArrayList<String> ds = tachDanhSachGhe(rsDaDat.getString("ghe"));
                for (int i = 0; i < ds.size(); i++) {
                    if (!gheDaDat.contains(ds.get(i))) {
                        gheDaDat.add(ds.get(i));
                    }
                }
            }
            con.close();

            ArrayList<String> dsHopLe = taoDanhSachGheHopLe(tongSoGhe);
            String phamVi = dsHopLe.isEmpty() ? "" : " (Ghế hợp lệ: A1.." + dsHopLe.get(dsHopLe.size() - 1) + ")";
            int conTrong = tongSoGhe - gheDaDat.size();
            if (conTrong < 0) {
                conTrong = 0;
            }
            String daDatText = gheDaDat.isEmpty() ? "Chưa có" : String.join(", ", gheDaDat);
            lblGheDaDat.setText("Ghế đã đặt: " + daDatText + "  |  Còn trống: " + conTrong + "/" + tongSoGhe + phamVi);
        } catch (Exception e) {
            lblGheDaDat.setText("Ghế đã đặt: không tải được");
        }
    }

    private void capNhatTongTien() {
        int soGheChon = tachDanhSachGhe(txtGhe.getText()).size();
        int tong = selectedGiaVe * soGheChon;
        lblTongTien.setText(String.format("%,d đ", tong));
    }

    private void moSoDoGhe() {
        if (selectedMaChuyen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chuyến đi trên bảng trước!");
            return;
        }

        int tongSoGhe = 0;
        ArrayList<String> gheDaDat = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }
            String sqlSoGhe = "SELECT pt.so_ghe FROM chuyen_di cd "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt WHERE cd.ma_chuyen = ?";
            PreparedStatement ps1 = con.prepareStatement(sqlSoGhe);
            ps1.setString(1, selectedMaChuyen);
            ResultSet rs1 = ps1.executeQuery();
            if (rs1.next()) {
                tongSoGhe = rs1.getInt("so_ghe");
            }

            String sqlDaDat = "SELECT ghe FROM ve WHERE ma_chuyen = ? AND trang_thai <> 'Đã hủy'";
            PreparedStatement ps2 = con.prepareStatement(sqlDaDat);
            ps2.setString(1, selectedMaChuyen);
            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                ArrayList<String> ds = tachDanhSachGhe(rs2.getString("ghe"));
                for (int i = 0; i < ds.size(); i++) {
                    if (!gheDaDat.contains(ds.get(i))) {
                        gheDaDat.add(ds.get(i));
                    }
                }
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải sơ đồ ghế: " + e.getMessage());
            return;
        }

        ArrayList<String> dsHopLe = taoDanhSachGheHopLe(tongSoGhe);
        ArrayList<String> gheHienTai = tachDanhSachGhe(txtGhe.getText());
        ArrayList<String> ketQua = pnlSoDoGhe.moChonGhe(this, selectedMaChuyen, dsHopLe, gheDaDat, gheHienTai);
        if (ketQua != null) {
            txtGhe.setText(String.join(", ", ketQua));
            capNhatTongTien();
        }
    }

    // ==================== 3. CHUYỂN MÀN HÌNH MENU ====================

    private void btnMenuTuyenDuongActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuTuyenDuongActionPerformed
        new frmTuyenDuong().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuTuyenDuongActionPerformed

    private void btnMenuPhuongTienActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuPhuongTienActionPerformed
        new frmPhuongTien().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuPhuongTienActionPerformed

    private void btnMenuChuyenDiActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuChuyenDiActionPerformed
        new frmChuyenDi().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuChuyenDiActionPerformed

    private void btnMenuVeDaBanActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuVeDaBanActionPerformed
        new frmVeDaBan().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuVeDaBanActionPerformed

    private void btnMenuThongKeActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMenuThongKeActionPerformed
        new frmThongKe().setVisible(true);
        dispose();
    }// GEN-LAST:event_btnMenuThongKeActionPerformed

    // ==================== 4. SỰ KIỆN CÁC NÚT & BẢNG ====================

    private void btnDatVeActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnDatVeActionPerformed
        if (selectedMaChuyen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chuyến đi trên bảng trước!");
            return;
        }

        String hoTen = txtHoTen.getText().trim();
        String sdt = txtSdt.getText().trim();
        ArrayList<String> gheMoi = tachDanhSachGhe(txtGhe.getText());

        if (hoTen.isEmpty() || sdt.isEmpty() || gheMoi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ họ tên, số điện thoại và danh sách ghế!");
            return;
        }
        if (!sdt.matches("^0\\d{9}$")) {
            JOptionPane.showMessageDialog(this,
                    "Số điện thoại không hợp lệ! Vui lòng nhập đúng 10 chữ số bắt đầu bằng 0.");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                return;
            }

            // 1. Lấy tổng số ghế của phương tiện thuộc chuyến này
            int tongSoGhe = 0;
            String sqlSoGhe = "SELECT pt.so_ghe FROM chuyen_di cd "
                    + "JOIN phuong_tien pt ON cd.ma_pt = pt.ma_pt WHERE cd.ma_chuyen = ?";
            PreparedStatement psSoGhe = con.prepareStatement(sqlSoGhe);
            psSoGhe.setString(1, selectedMaChuyen);
            ResultSet rsSoGhe = psSoGhe.executeQuery();
            if (rsSoGhe.next()) {
                tongSoGhe = rsSoGhe.getInt("so_ghe");
            }

            // 2. Lấy các ghế đã đặt (bỏ qua vé đã hủy)
            ArrayList<String> gheDaDat = new ArrayList<>();
            String sqlDaDat = "SELECT ghe FROM ve WHERE ma_chuyen = ? AND trang_thai <> 'Đã hủy'";
            PreparedStatement psDaDat = con.prepareStatement(sqlDaDat);
            psDaDat.setString(1, selectedMaChuyen);
            ResultSet rsDaDat = psDaDat.executeQuery();
            while (rsDaDat.next()) {
                ArrayList<String> ds = tachDanhSachGhe(rsDaDat.getString("ghe"));
                for (int i = 0; i < ds.size(); i++) {
                    if (!gheDaDat.contains(ds.get(i))) {
                        gheDaDat.add(ds.get(i));
                    }
                }
            }

            // 3. Kiểm tra mã ghế hợp lệ theo so_ghe, trùng ghế và vượt quá sức chứa
            ArrayList<String> dsHopLe = taoDanhSachGheHopLe(tongSoGhe);
            String gheCuoi = dsHopLe.isEmpty() ? "" : dsHopLe.get(dsHopLe.size() - 1);
            for (int i = 0; i < gheMoi.size(); i++) {
                String g = gheMoi.get(i);
                if (!dsHopLe.contains(g)) {
                    JOptionPane.showMessageDialog(this,
                            "Ghế " + g + " không hợp lệ! Chuyến này chỉ có ghế từ A1 đến " + gheCuoi + " (" + tongSoGhe
                                    + " ghế).");
                    con.close();
                    return;
                }
                if (gheDaDat.contains(g)) {
                    JOptionPane.showMessageDialog(this, "Ghế " + g + " đã có người đặt trên chuyến này!");
                    con.close();
                    return;
                }
            }
            if (gheDaDat.size() + gheMoi.size() > tongSoGhe) {
                int conLai = tongSoGhe - gheDaDat.size();
                if (conLai < 0) {
                    conLai = 0;
                }
                JOptionPane.showMessageDialog(this, "Không đủ chỗ trống! Chuyến này chỉ còn " + conLai + " ghế.");
                con.close();
                return;
            }

            // 4. Lưu vé mới
            String maVe = "VE" + (System.currentTimeMillis() % 1000000);
            String dsGhe = String.join(", ", gheMoi);
            int tongTien = selectedGiaVe * gheMoi.size();
            Ve ve = new Ve(maVe, selectedMaChuyen, hoTen, sdt, dsGhe, LocalDate.now(), tongTien, "Đã thanh toán");

            String sqlInsert = "INSERT INTO ve(ma_ve, ma_chuyen, ho_ten, sdt, ghe, ngay_dat, tong_tien, trang_thai) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(sqlInsert);
            psInsert.setString(1, ve.getMaVe());
            psInsert.setString(2, ve.getMaChuyen());
            psInsert.setString(3, ve.getHoTen());
            psInsert.setString(4, ve.getSdt());
            psInsert.setString(5, ve.getGhe());
            psInsert.setDate(6, Date.valueOf(ve.getNgayDat()));
            psInsert.setInt(7, ve.getTongTien());
            psInsert.setString(8, ve.getTrangThai());
            psInsert.executeUpdate();

            // 5. Nếu đã kín chỗ thì tự động chuyển chuyến sang 'Hết vé'
            if (gheDaDat.size() + gheMoi.size() >= tongSoGhe) {
                PreparedStatement psHetVe = con.prepareStatement(
                        "UPDATE chuyen_di SET trang_thai = 'Hết vé' WHERE ma_chuyen = ?");
                psHetVe.setString(1, selectedMaChuyen);
                psHetVe.executeUpdate();
            }

            con.close();

            JOptionPane.showMessageDialog(this,
                    "Đặt vé thành công!\nMã vé: " + maVe
                            + "\nChuyến: " + selectedMaChuyen
                            + "\nGhế: " + dsGhe
                            + "\nTổng tiền: " + String.format("%,d đ", tongTien));
            btnCancelActionPerformed(null);
            loadChuyenDi();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi đặt vé: " + e.getMessage());
        }
    }// GEN-LAST:event_btnDatVeActionPerformed

    private void cbLoaiPTActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cbLoaiPTActionPerformed
        timChuyen();
    }// GEN-LAST:event_cbLoaiPTActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnSearchActionPerformed
        timChuyen();
    }// GEN-LAST:event_btnSearchActionPerformed

    private void btnChonGheActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnChonGheActionPerformed
        moSoDoGhe();
    }// GEN-LAST:event_btnChonGheActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnCancelActionPerformed
        txtMaChuyen.setText("");
        txtHoTen.setText("");
        txtSdt.setText("");
        txtGhe.setText("");
        txtTimDiemDi.setText("");
        txtTimDiemDen.setText("");
        cbLoaiPT.setSelectedIndex(0);
        lblTongTien.setText("0 đ");
        lblGheDaDat.setText("Ghế đã đặt: (chọn một chuyến trên bảng để xem)");
        selectedMaChuyen = "";
        selectedGiaVe = 0;
        tbChuyenDi.clearSelection();
        loadChuyenDi();
    }// GEN-LAST:event_btnCancelActionPerformed

    private void tbChuyenDiMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tbChuyenDiMouseClicked
        int row = tbChuyenDi.getSelectedRow();
        if (row == -1) {
            return;
        }
        selectedMaChuyen = model.getValueAt(row, 0).toString();
        selectedGiaVe = Integer.parseInt(model.getValueAt(row, 6).toString());
        txtMaChuyen.setText(selectedMaChuyen);
        hienThiGheDaDat(selectedMaChuyen);
        capNhatTongTien();
    }
    // GEN-LAST:event_tbChuyenDiMouseClicked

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
    private javax.swing.JButton btnChonGhe;
    private javax.swing.JButton btnDatVe;
    private javax.swing.JButton btnMenuChuyenDi;
    private javax.swing.JButton btnMenuDatVe;
    private javax.swing.JButton btnMenuPhuongTien;
    private javax.swing.JButton btnMenuThongKe;
    private javax.swing.JButton btnMenuTuyenDuong;
    private javax.swing.JButton btnMenuVeDaBan;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cbLoaiPT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblGheDaDat;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JTable tbChuyenDi;
    private javax.swing.JTextField txtGhe;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaChuyen;
    private javax.swing.JTextField txtSdt;
    private javax.swing.JTextField txtTimDiemDen;
    private javax.swing.JTextField txtTimDiemDi;
    // End of variables declaration//GEN-END:variables
}
