package hello.banvemaybay.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 * Thống kê: thẻ tổng hợp, bảng dữ liệu và biểu đồ cột doanh thu.
 */
public class pnlThongKe extends javax.swing.JPanel {

    private BarChart chart;

    public pnlThongKe() {
        initComponents();
        postInit();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlTop = new javax.swing.JPanel();
        pnlLoc = new javax.swing.JPanel();
        lblTu = new javax.swing.JLabel();
        txtTu = new javax.swing.JTextField();
        lblDen = new javax.swing.JLabel();
        txtDen = new javax.swing.JTextField();
        lblKieu = new javax.swing.JLabel();
        cboKieu = new javax.swing.JComboBox<>();
        btnXem = new javax.swing.JButton();
        pnlTheBao = new javax.swing.JPanel();
        pnlThe = new javax.swing.JPanel();
        pnlThe1 = new javax.swing.JPanel();
        lblThe1 = new javax.swing.JLabel();
        lblSoVe = new javax.swing.JLabel();
        pnlThe2 = new javax.swing.JPanel();
        lblThe2 = new javax.swing.JLabel();
        lblDoanhThu = new javax.swing.JLabel();
        pnlThe3 = new javax.swing.JPanel();
        lblThe3 = new javax.swing.JLabel();
        lblVeHuy = new javax.swing.JLabel();
        pnlNoiDung = new javax.swing.JPanel();
        scrThongKe = new javax.swing.JScrollPane();
        tblThongKe = new javax.swing.JTable();
        pnlBieuDo = new javax.swing.JPanel();

        setBackground(new java.awt.Color(247, 244, 238));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setLayout(new java.awt.BorderLayout());

        pnlTop.setBackground(new java.awt.Color(247, 244, 238));
        pnlTop.setLayout(new java.awt.BorderLayout(0, 12));

        pnlLoc.setBackground(new java.awt.Color(253, 251, 247));
        pnlLoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlLoc.setLayout(new java.awt.GridBagLayout());

        lblTu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTu.setForeground(new java.awt.Color(94, 85, 74));
        lblTu.setText("Từ ngày");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(lblTu, gridBagConstraints);

        txtTu.setColumns(10);
        txtTu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(txtTu, gridBagConstraints);

        lblDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDen.setForeground(new java.awt.Color(94, 85, 74));
        lblDen.setText("Đến ngày");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(lblDen, gridBagConstraints);

        txtDen.setColumns(10);
        txtDen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(txtDen, gridBagConstraints);

        lblKieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKieu.setForeground(new java.awt.Color(94, 85, 74));
        lblKieu.setText("Theo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(lblKieu, gridBagConstraints);

        cboKieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboKieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Theo tuyến", "Theo ngày", "Theo máy bay" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(cboKieu, gridBagConstraints);

        btnXem.setBackground(new java.awt.Color(31, 27, 22));
        btnXem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnXem.setForeground(new java.awt.Color(255, 255, 255));
        btnXem.setText("Xem báo cáo");
        btnXem.setPreferredSize(new java.awt.Dimension(140, 36));
        btnXem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 8, 4, 8);
        pnlLoc.add(btnXem, gridBagConstraints);

        pnlTop.add(pnlLoc, java.awt.BorderLayout.NORTH);

        pnlTheBao.setBackground(new java.awt.Color(247, 244, 238));
        pnlTheBao.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 12, 0));
        pnlTheBao.setLayout(new java.awt.BorderLayout());

        pnlThe.setBackground(new java.awt.Color(247, 244, 238));
        pnlThe.setLayout(new java.awt.GridLayout(1, 3, 12, 0));

        pnlThe1.setBackground(new java.awt.Color(253, 251, 247));
        pnlThe1.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));
        pnlThe1.setLayout(new java.awt.BorderLayout(0, 8));

        lblThe1.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblThe1.setForeground(new java.awt.Color(123, 114, 102));
        lblThe1.setText("Tổng vé đã bán");
        pnlThe1.add(lblThe1, java.awt.BorderLayout.NORTH);

        lblSoVe.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        lblSoVe.setForeground(new java.awt.Color(31, 27, 22));
        lblSoVe.setText("0");
        pnlThe1.add(lblSoVe, java.awt.BorderLayout.CENTER);

        pnlThe.add(pnlThe1);

        pnlThe2.setBackground(new java.awt.Color(253, 251, 247));
        pnlThe2.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));
        pnlThe2.setLayout(new java.awt.BorderLayout(0, 8));

        lblThe2.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblThe2.setForeground(new java.awt.Color(123, 114, 102));
        lblThe2.setText("Doanh thu");
        pnlThe2.add(lblThe2, java.awt.BorderLayout.NORTH);

        lblDoanhThu.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        lblDoanhThu.setForeground(new java.awt.Color(31, 27, 22));
        lblDoanhThu.setText("0 đ");
        pnlThe2.add(lblDoanhThu, java.awt.BorderLayout.CENTER);

        pnlThe.add(pnlThe2);

        pnlThe3.setBackground(new java.awt.Color(253, 251, 247));
        pnlThe3.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));
        pnlThe3.setLayout(new java.awt.BorderLayout(0, 8));

        lblThe3.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblThe3.setForeground(new java.awt.Color(123, 114, 102));
        lblThe3.setText("Vé đã hủy");
        pnlThe3.add(lblThe3, java.awt.BorderLayout.NORTH);

        lblVeHuy.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        lblVeHuy.setForeground(new java.awt.Color(31, 27, 22));
        lblVeHuy.setText("0");
        pnlThe3.add(lblVeHuy, java.awt.BorderLayout.CENTER);

        pnlThe.add(pnlThe3);

        pnlTheBao.add(pnlThe, java.awt.BorderLayout.CENTER);

        pnlTop.add(pnlTheBao, java.awt.BorderLayout.CENTER);

        add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlNoiDung.setBackground(new java.awt.Color(247, 244, 238));
        pnlNoiDung.setLayout(new java.awt.GridLayout(1, 2, 12, 0));

        scrThongKe.setBackground(new java.awt.Color(253, 251, 247));

        tblThongKe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nhóm", "Số vé", "Doanh thu"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblThongKe.setRowHeight(32);
        scrThongKe.setViewportView(tblThongKe);

        pnlNoiDung.add(scrThongKe);

        pnlBieuDo.setBackground(new java.awt.Color(253, 251, 247));
        pnlBieuDo.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        pnlBieuDo.setLayout(new java.awt.BorderLayout());
        pnlNoiDung.add(pnlBieuDo);

        add(pnlNoiDung, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void postInit() {
        UI.styleCard(pnlLoc);
        UI.styleCard(pnlThe1);
        UI.styleCard(pnlThe2);
        UI.styleCard(pnlThe3);
        UI.styleCard(pnlBieuDo);
        scrThongKe.setBorder(UI.hairlineBorder());

        UI.styleTextField(txtTu);
        UI.styleTextField(txtDen);
        UI.styleComboBox(cboKieu);
        UI.stylePrimaryButton(btnXem);

        UI.styleTable(tblThongKe);
        UI.moneyColumn(tblThongKe, 2);
        UI.numberColumn(tblThongKe, 1);

        chart = new BarChart();
        pnlBieuDo.add(chart, BorderLayout.CENTER);
    }

    private void btnXemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXemActionPerformed
        // TODO: xử lý thống kê doanh thu
    }//GEN-LAST:event_btnXemActionPerformed

    /** Biểu đồ cột doanh thu: cột lớn nhất dùng màu accent, các cột khác màu neutral. */
    private static class BarChart extends JPanel {
        private String[] labels = new String[0];
        private long[] values = new long[0];

        BarChart() {
            setBackground(UI.BG_CARD);
        }

        void setData(String[] l, long[] v) {
            labels = l;
            values = v;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            g.setColor(UI.TEXT_MUTED);
            g.drawString("Doanh thu (triệu đồng)", UI.S_12, 20);

            int n = values.length;
            if (n == 0) return;

            long max = 1;
            int maxI = 0;
            for (int i = 0; i < n; i++) {
                if (values[i] > max) {
                    max = values[i];
                    maxI = i;
                }
            }

            int w = getWidth(), h = getHeight();
            int left = 36, right = UI.S_16, top = 36, bottom = 48;
            int slot = Math.max(1, (w - left - right) / n);
            int bw = Math.max(16, Math.min(56, slot - UI.S_16));

            g.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            g.setColor(UI.HAIRLINE);

            for (int i = 1; i <= 4; i++) {
                int y = h - bottom - (h - top - bottom) * i / 4;
                g.drawLine(left, y, w - right, y);
            }

            g.setColor(UI.TEXT_MUTED);
            for (int i = 0; i <= 4; i++) {
                long val = max * i / 4;
                String s = String.format("%.1f", val / 1_000_000.0);
                g.drawString(s, UI.S_4, h - bottom - (h - top - bottom) * i / 4 + 4);
            }

            for (int i = 0; i < n; i++) {
                int bh = (int) ((h - top - bottom) * values[i] / (double) max);
                int x = left + i * slot + (slot - bw) / 2;
                int y = h - bottom - bh;

                if (i == maxI) {
                    g.setColor(UI.ACCENT);
                } else {
                    g.setColor(new Color(UI.TEXT_PRIMARY.getRed(), UI.TEXT_PRIMARY.getGreen(), UI.TEXT_PRIMARY.getBlue(), 40));
                }
                g.fillRoundRect(x, y, bw, bh, 6, 6);

                g.setColor(UI.TEXT_PRIMARY);
                String v = String.format("%.1f", values[i] / 1_000_000.0);
                int vw = g.getFontMetrics().stringWidth(v);
                g.drawString(v, x + (bw - vw) / 2, y - 6);

                g.setColor(UI.TEXT_SECOND);
                String lb = labels[i].length() > 14 ? labels[i].substring(0, 13) + "…" : labels[i];
                int lw = g.getFontMetrics().stringWidth(lb);
                g.drawString(lb, x + (bw - lw) / 2, h - bottom + 16);
            }

            g.setColor(UI.HAIRLINE);
            g.drawLine(left, h - bottom, w - right, h - bottom);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnXem;
    private javax.swing.JComboBox<String> cboKieu;
    private javax.swing.JLabel lblDen;
    private javax.swing.JLabel lblDoanhThu;
    private javax.swing.JLabel lblKieu;
    private javax.swing.JLabel lblSoVe;
    private javax.swing.JLabel lblThe1;
    private javax.swing.JLabel lblThe2;
    private javax.swing.JLabel lblThe3;
    private javax.swing.JLabel lblTu;
    private javax.swing.JLabel lblVeHuy;
    private javax.swing.JPanel pnlBieuDo;
    private javax.swing.JPanel pnlLoc;
    private javax.swing.JPanel pnlNoiDung;
    private javax.swing.JPanel pnlThe;
    private javax.swing.JPanel pnlThe1;
    private javax.swing.JPanel pnlThe2;
    private javax.swing.JPanel pnlThe3;
    private javax.swing.JPanel pnlTheBao;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JScrollPane scrThongKe;
    private javax.swing.JTable tblThongKe;
    private javax.swing.JTextField txtDen;
    private javax.swing.JTextField txtTu;
    // End of variables declaration//GEN-END:variables
}
