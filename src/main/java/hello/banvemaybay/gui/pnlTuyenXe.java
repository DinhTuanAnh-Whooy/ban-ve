package hello.banvemaybay.gui;

/**
 * Quản lý dữ liệu phụ: tuyến đường và máy bay.
 */
public class pnlTuyenXe extends javax.swing.JPanel {

    public pnlTuyenXe() {
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlHai = new javax.swing.JPanel();
        pnlTuyen = new javax.swing.JPanel();
        pnlFormTuyen = new javax.swing.JPanel();
        lblTieuDeTuyen = new javax.swing.JLabel();
        lblMaTuyen = new javax.swing.JLabel();
        txtMaTuyen = new javax.swing.JTextField();
        lblKm = new javax.swing.JLabel();
        txtKm = new javax.swing.JTextField();
        lblDiemDi = new javax.swing.JLabel();
        txtDiemDi = new javax.swing.JTextField();
        lblDiemDen = new javax.swing.JLabel();
        txtDiemDen = new javax.swing.JTextField();
        pnlNutTuyen = new javax.swing.JPanel();
        btnThemTuyen = new javax.swing.JButton();
        btnSuaTuyen = new javax.swing.JButton();
        btnXoaTuyen = new javax.swing.JButton();
        btnLamMoiTuyen = new javax.swing.JButton();
        pnlBangTuyen = new javax.swing.JPanel();
        scrTuyen = new javax.swing.JScrollPane();
        tblTuyen = new javax.swing.JTable();
        pnlPT = new javax.swing.JPanel();
        pnlFormPT = new javax.swing.JPanel();
        lblTieuDePT = new javax.swing.JLabel();
        lblMaPT = new javax.swing.JLabel();
        txtMaPT = new javax.swing.JTextField();
        lblSoHieu = new javax.swing.JLabel();
        txtSoHieu = new javax.swing.JTextField();
        lblLoaiPT = new javax.swing.JLabel();
        cboLoaiPT = new javax.swing.JComboBox<>();
        lblSoGhe = new javax.swing.JLabel();
        txtSoGhe = new javax.swing.JTextField();
        pnlNutPT = new javax.swing.JPanel();
        btnThemPT = new javax.swing.JButton();
        btnSuaPT = new javax.swing.JButton();
        btnXoaPT = new javax.swing.JButton();
        btnLamMoiPT = new javax.swing.JButton();
        pnlBangPT = new javax.swing.JPanel();
        scrPT = new javax.swing.JScrollPane();
        tblPT = new javax.swing.JTable();

        setBackground(new java.awt.Color(247, 244, 238));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setLayout(new java.awt.BorderLayout());

        pnlHai.setBackground(new java.awt.Color(247, 244, 238));
        pnlHai.setLayout(new java.awt.GridLayout(1, 2, 12, 0));

        pnlTuyen.setBackground(new java.awt.Color(247, 244, 238));
        pnlTuyen.setLayout(new java.awt.BorderLayout());

        pnlFormTuyen.setBackground(new java.awt.Color(253, 251, 247));
        pnlFormTuyen.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlFormTuyen.setLayout(new java.awt.GridBagLayout());

        lblTieuDeTuyen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTieuDeTuyen.setForeground(new java.awt.Color(94, 85, 74));
        lblTieuDeTuyen.setText("Tuyến đường");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 8, 12, 8);
        pnlFormTuyen.add(lblTieuDeTuyen, gridBagConstraints);

        lblMaTuyen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaTuyen.setForeground(new java.awt.Color(94, 85, 74));
        lblMaTuyen.setText("Mã tuyến");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(lblMaTuyen, gridBagConstraints);

        txtMaTuyen.setColumns(8);
        txtMaTuyen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(txtMaTuyen, gridBagConstraints);

        lblKm.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKm.setForeground(new java.awt.Color(94, 85, 74));
        lblKm.setText("Khoảng cách (km)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(lblKm, gridBagConstraints);

        txtKm.setColumns(8);
        txtKm.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(txtKm, gridBagConstraints);

        lblDiemDi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDiemDi.setForeground(new java.awt.Color(94, 85, 74));
        lblDiemDi.setText("Điểm đi");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(lblDiemDi, gridBagConstraints);

        txtDiemDi.setColumns(8);
        txtDiemDi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(txtDiemDi, gridBagConstraints);

        lblDiemDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDiemDen.setForeground(new java.awt.Color(94, 85, 74));
        lblDiemDen.setText("Điểm đến");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(lblDiemDen, gridBagConstraints);

        txtDiemDen.setColumns(8);
        txtDiemDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormTuyen.add(txtDiemDen, gridBagConstraints);

        pnlNutTuyen.setBackground(new java.awt.Color(253, 251, 247));
        pnlNutTuyen.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));

        btnThemTuyen.setBackground(new java.awt.Color(239, 233, 223));
        btnThemTuyen.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnThemTuyen.setForeground(new java.awt.Color(31, 27, 22));
        btnThemTuyen.setText("Thêm");
        btnThemTuyen.setPreferredSize(new java.awt.Dimension(75, 30));
        btnThemTuyen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemTuyenActionPerformed(evt);
            }
        });
        pnlNutTuyen.add(btnThemTuyen);

        btnSuaTuyen.setBackground(new java.awt.Color(239, 233, 223));
        btnSuaTuyen.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnSuaTuyen.setForeground(new java.awt.Color(31, 27, 22));
        btnSuaTuyen.setText("Sửa");
        btnSuaTuyen.setPreferredSize(new java.awt.Dimension(75, 30));
        btnSuaTuyen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaTuyenActionPerformed(evt);
            }
        });
        pnlNutTuyen.add(btnSuaTuyen);

        btnXoaTuyen.setBackground(new java.awt.Color(220, 38, 38));
        btnXoaTuyen.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnXoaTuyen.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaTuyen.setText("Xóa");
        btnXoaTuyen.setPreferredSize(new java.awt.Dimension(75, 30));
        btnXoaTuyen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaTuyenActionPerformed(evt);
            }
        });
        pnlNutTuyen.add(btnXoaTuyen);

        btnLamMoiTuyen.setBackground(new java.awt.Color(239, 233, 223));
        btnLamMoiTuyen.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnLamMoiTuyen.setForeground(new java.awt.Color(31, 27, 22));
        btnLamMoiTuyen.setText("Làm mới");
        btnLamMoiTuyen.setPreferredSize(new java.awt.Dimension(85, 30));
        btnLamMoiTuyen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiTuyenActionPerformed(evt);
            }
        });
        pnlNutTuyen.add(btnLamMoiTuyen);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(12, 8, 0, 8);
        pnlFormTuyen.add(pnlNutTuyen, gridBagConstraints);

        pnlTuyen.add(pnlFormTuyen, java.awt.BorderLayout.NORTH);

        pnlBangTuyen.setBackground(new java.awt.Color(247, 244, 238));
        pnlBangTuyen.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0));
        pnlBangTuyen.setLayout(new java.awt.BorderLayout());

        scrTuyen.setBackground(new java.awt.Color(253, 251, 247));

        tblTuyen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã tuyến", "Đi", "Đến", "Khoảng cách (km)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTuyen.setRowHeight(32);
        tblTuyen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTuyenMouseClicked(evt);
            }
        });
        scrTuyen.setViewportView(tblTuyen);

        pnlBangTuyen.add(scrTuyen, java.awt.BorderLayout.CENTER);

        pnlTuyen.add(pnlBangTuyen, java.awt.BorderLayout.CENTER);

        pnlHai.add(pnlTuyen);

        pnlPT.setBackground(new java.awt.Color(247, 244, 238));
        pnlPT.setLayout(new java.awt.BorderLayout());

        pnlFormPT.setBackground(new java.awt.Color(253, 251, 247));
        pnlFormPT.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlFormPT.setLayout(new java.awt.GridBagLayout());

        lblTieuDePT.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTieuDePT.setForeground(new java.awt.Color(94, 85, 74));
        lblTieuDePT.setText("Máy bay");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 8, 12, 8);
        pnlFormPT.add(lblTieuDePT, gridBagConstraints);

        lblMaPT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaPT.setForeground(new java.awt.Color(94, 85, 74));
        lblMaPT.setText("Mã máy bay");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(lblMaPT, gridBagConstraints);

        txtMaPT.setColumns(8);
        txtMaPT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(txtMaPT, gridBagConstraints);

        lblSoHieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoHieu.setForeground(new java.awt.Color(94, 85, 74));
        lblSoHieu.setText("Số hiệu");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(lblSoHieu, gridBagConstraints);

        txtSoHieu.setColumns(8);
        txtSoHieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(txtSoHieu, gridBagConstraints);

        lblLoaiPT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLoaiPT.setForeground(new java.awt.Color(94, 85, 74));
        lblLoaiPT.setText("Loại");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(lblLoaiPT, gridBagConstraints);

        cboLoaiPT.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLoaiPT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Airbus A320", "Airbus A321", "Airbus A330", "Boeing 737", "Boeing 777", "Boeing 787" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(cboLoaiPT, gridBagConstraints);

        lblSoGhe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoGhe.setForeground(new java.awt.Color(94, 85, 74));
        lblSoGhe.setText("Số ghế");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(lblSoGhe, gridBagConstraints);

        txtSoGhe.setColumns(8);
        txtSoGhe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlFormPT.add(txtSoGhe, gridBagConstraints);

        pnlNutPT.setBackground(new java.awt.Color(253, 251, 247));
        pnlNutPT.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));

        btnThemPT.setBackground(new java.awt.Color(239, 233, 223));
        btnThemPT.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnThemPT.setForeground(new java.awt.Color(31, 27, 22));
        btnThemPT.setText("Thêm");
        btnThemPT.setPreferredSize(new java.awt.Dimension(75, 30));
        btnThemPT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemPTActionPerformed(evt);
            }
        });
        pnlNutPT.add(btnThemPT);

        btnSuaPT.setBackground(new java.awt.Color(239, 233, 223));
        btnSuaPT.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnSuaPT.setForeground(new java.awt.Color(31, 27, 22));
        btnSuaPT.setText("Sửa");
        btnSuaPT.setPreferredSize(new java.awt.Dimension(75, 30));
        btnSuaPT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaPTActionPerformed(evt);
            }
        });
        pnlNutPT.add(btnSuaPT);

        btnXoaPT.setBackground(new java.awt.Color(220, 38, 38));
        btnXoaPT.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnXoaPT.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaPT.setText("Xóa");
        btnXoaPT.setPreferredSize(new java.awt.Dimension(75, 30));
        btnXoaPT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaPTActionPerformed(evt);
            }
        });
        pnlNutPT.add(btnXoaPT);

        btnLamMoiPT.setBackground(new java.awt.Color(239, 233, 223));
        btnLamMoiPT.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btnLamMoiPT.setForeground(new java.awt.Color(31, 27, 22));
        btnLamMoiPT.setText("Làm mới");
        btnLamMoiPT.setPreferredSize(new java.awt.Dimension(85, 30));
        btnLamMoiPT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiPTActionPerformed(evt);
            }
        });
        pnlNutPT.add(btnLamMoiPT);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(12, 8, 0, 8);
        pnlFormPT.add(pnlNutPT, gridBagConstraints);

        pnlPT.add(pnlFormPT, java.awt.BorderLayout.NORTH);

        pnlBangPT.setBackground(new java.awt.Color(247, 244, 238));
        pnlBangPT.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0));
        pnlBangPT.setLayout(new java.awt.BorderLayout());

        scrPT.setBackground(new java.awt.Color(253, 251, 247));

        tblPT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã MB", "Số hiệu", "Loại", "Số ghế"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPT.setRowHeight(32);
        tblPT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPTMouseClicked(evt);
            }
        });
        scrPT.setViewportView(tblPT);

        pnlBangPT.add(scrPT, java.awt.BorderLayout.CENTER);

        pnlPT.add(pnlBangPT, java.awt.BorderLayout.CENTER);

        pnlHai.add(pnlPT);

        add(pnlHai, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        UI.styleCard(pnlFormTuyen);
        UI.styleCard(pnlFormPT);
        scrTuyen.setBorder(UI.hairlineBorder());
        scrPT.setBorder(UI.hairlineBorder());

        UI.styleTextField(txtMaTuyen);
        UI.styleTextField(txtKm);
        UI.styleTextField(txtDiemDi);
        UI.styleTextField(txtDiemDen);
        UI.styleCompactButton(btnThemTuyen);
        UI.styleCompactButton(btnSuaTuyen);
        UI.styleDangerButton(btnXoaTuyen);
        UI.styleCompactButton(btnLamMoiTuyen);

        UI.styleTextField(txtMaPT);
        UI.styleTextField(txtSoHieu);
        UI.styleComboBox(cboLoaiPT);
        UI.styleTextField(txtSoGhe);
        UI.styleCompactButton(btnThemPT);
        UI.styleCompactButton(btnSuaPT);
        UI.styleDangerButton(btnXoaPT);
        UI.styleCompactButton(btnLamMoiPT);

        UI.styleTable(tblTuyen);
        UI.styleTable(tblPT);
        UI.numberColumn(tblTuyen, 3);
        UI.numberColumn(tblPT, 3);
    }

    private void btnThemTuyenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemTuyenActionPerformed
        // TODO: xử lý thêm tuyến
    }//GEN-LAST:event_btnThemTuyenActionPerformed

    private void btnSuaTuyenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaTuyenActionPerformed
        // TODO: xử lý sửa tuyến
    }//GEN-LAST:event_btnSuaTuyenActionPerformed

    private void btnXoaTuyenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaTuyenActionPerformed
        // TODO: xử lý xóa tuyến
    }//GEN-LAST:event_btnXoaTuyenActionPerformed

    private void btnLamMoiTuyenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiTuyenActionPerformed
        txtMaTuyen.setText("");
        txtDiemDi.setText("");
        txtDiemDen.setText("");
        txtKm.setText("");
        tblTuyen.clearSelection();
    }//GEN-LAST:event_btnLamMoiTuyenActionPerformed

    private void tblTuyenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTuyenMouseClicked
        // TODO: xử lý chọn dòng tuyến
    }//GEN-LAST:event_tblTuyenMouseClicked

    private void btnThemPTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemPTActionPerformed
        // TODO: xử lý thêm máy bay
    }//GEN-LAST:event_btnThemPTActionPerformed

    private void btnSuaPTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaPTActionPerformed
        // TODO: xử lý sửa máy bay
    }//GEN-LAST:event_btnSuaPTActionPerformed

    private void btnXoaPTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaPTActionPerformed
        // TODO: xử lý xóa máy bay
    }//GEN-LAST:event_btnXoaPTActionPerformed

    private void btnLamMoiPTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiPTActionPerformed
        txtMaPT.setText("");
        txtSoHieu.setText("");
        txtSoGhe.setText("");
        if (cboLoaiPT.getItemCount() > 0) cboLoaiPT.setSelectedIndex(0);
        tblPT.clearSelection();
    }//GEN-LAST:event_btnLamMoiPTActionPerformed

    private void tblPTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPTMouseClicked
        // TODO: xử lý chọn dòng máy bay
    }//GEN-LAST:event_tblPTMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoiPT;
    private javax.swing.JButton btnLamMoiTuyen;
    private javax.swing.JButton btnSuaPT;
    private javax.swing.JButton btnSuaTuyen;
    private javax.swing.JButton btnThemPT;
    private javax.swing.JButton btnThemTuyen;
    private javax.swing.JButton btnXoaPT;
    private javax.swing.JButton btnXoaTuyen;
    private javax.swing.JComboBox<String> cboLoaiPT;
    private javax.swing.JLabel lblDiemDen;
    private javax.swing.JLabel lblDiemDi;
    private javax.swing.JLabel lblKm;
    private javax.swing.JLabel lblLoaiPT;
    private javax.swing.JLabel lblMaPT;
    private javax.swing.JLabel lblMaTuyen;
    private javax.swing.JLabel lblSoGhe;
    private javax.swing.JLabel lblSoHieu;
    private javax.swing.JLabel lblTieuDePT;
    private javax.swing.JLabel lblTieuDeTuyen;
    private javax.swing.JPanel pnlBangPT;
    private javax.swing.JPanel pnlBangTuyen;
    private javax.swing.JPanel pnlFormPT;
    private javax.swing.JPanel pnlFormTuyen;
    private javax.swing.JPanel pnlHai;
    private javax.swing.JPanel pnlNutPT;
    private javax.swing.JPanel pnlNutTuyen;
    private javax.swing.JPanel pnlPT;
    private javax.swing.JPanel pnlTuyen;
    private javax.swing.JScrollPane scrPT;
    private javax.swing.JScrollPane scrTuyen;
    private javax.swing.JTable tblPT;
    private javax.swing.JTable tblTuyen;
    private javax.swing.JTextField txtDiemDen;
    private javax.swing.JTextField txtDiemDi;
    private javax.swing.JTextField txtKm;
    private javax.swing.JTextField txtMaPT;
    private javax.swing.JTextField txtMaTuyen;
    private javax.swing.JTextField txtSoGhe;
    private javax.swing.JTextField txtSoHieu;
    // End of variables declaration//GEN-END:variables
}
