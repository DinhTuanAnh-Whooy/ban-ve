package hello.banvemaybay.gui;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;

public class pnlSoDoGhe extends javax.swing.JPanel {

    private ArrayList<String> gheChon = new ArrayList<>();
    private JDialog dialog;
    private boolean daXacNhan = false;

    public pnlSoDoGhe() {
        initComponents();
    }

    public pnlSoDoGhe(JDialog dialog, ArrayList<String> dsHopLe, ArrayList<String> gheDaDat, ArrayList<String> gheHienTai) {
        initComponents();
        this.dialog = dialog;
        pnlLuoi.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        for (int i = 0; i < gheHienTai.size(); i++) {
            String g = gheHienTai.get(i);
            if (dsHopLe.contains(g) && !gheDaDat.contains(g)) {
                gheChon.add(g);
            }
        }

        for (int i = 0; i < dsHopLe.size(); i++) {
            String maGhe = dsHopLe.get(i);
            JButton btn = new JButton(maGhe);

            if (gheDaDat.contains(maGhe)) {
                btn.setBackground(new Color(228, 233, 238));
                btn.setForeground(new Color(120, 130, 140));
                btn.setEnabled(false);
            } else {
                capNhatMauNut(btn, gheChon.contains(maGhe));
                btn.addActionListener(e -> {
                    if (gheChon.contains(maGhe)) {
                        gheChon.remove(maGhe);
                        capNhatMauNut(btn, false);
                    } else {
                        gheChon.add(maGhe);
                        capNhatMauNut(btn, true);
                    }
                });
            }
            pnlLuoi.add(btn);
        }
    }

    private void capNhatMauNut(JButton btn, boolean dangChon) {
        if (dangChon) {
            btn.setBackground(new Color(0, 100, 224));
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(new Color(10, 19, 23));
        }
    }

    public ArrayList<String> getGheChon() {
        return gheChon;
    }

    public boolean isDaXacNhan() {
        return daXacNhan;
    }

    public static ArrayList<String> moChonGhe(JFrame parent, String maChuyen,
            ArrayList<String> dsHopLe, ArrayList<String> gheDaDat, ArrayList<String> gheHienTai) {
        JDialog dlg = new JDialog(parent, "Sơ đồ ghế - Chuyến " + maChuyen, true);
        pnlSoDoGhe panel = new pnlSoDoGhe(dlg, dsHopLe, gheDaDat, gheHienTai);
        dlg.setContentPane(panel);
        dlg.setSize(420, 420);
        dlg.setLocationRelativeTo(parent);
        dlg.setVisible(true);

        if (panel.isDaXacNhan()) {
            return panel.getGheChon();
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblChuThich = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlLuoi = new javax.swing.JPanel();
        btnXacNhan = new javax.swing.JButton();

        setBackground(new java.awt.Color(241, 244, 247));

        lblChuThich.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblChuThich.setForeground(new java.awt.Color(68, 85, 100));
        lblChuThich.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblChuThich.setText("Trắng: Ghế trống   |   Xanh: Đang chọn   |   Xám: Đã đặt");

        pnlLuoi.setBackground(new java.awt.Color(241, 244, 247));
        pnlLuoi.setLayout(new java.awt.GridLayout(0, 4, 8, 8));
        jScrollPane1.setViewportView(pnlLuoi);

        btnXacNhan.setBackground(new java.awt.Color(0, 100, 224));
        btnXacNhan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnXacNhan.setForeground(new java.awt.Color(255, 255, 255));
        btnXacNhan.setText("Xác nhận chọn ghế");
        btnXacNhan.addActionListener(this::btnXacNhanActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChuThich, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnXacNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblChuThich)
                .addGap(10, 10, 10)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(btnXacNhan)
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnXacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXacNhanActionPerformed
        daXacNhan = true;
        if (dialog != null) {
            dialog.dispose();
        }
    }//GEN-LAST:event_btnXacNhanActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnXacNhan;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblChuThich;
    private javax.swing.JPanel pnlLuoi;
    // End of variables declaration//GEN-END:variables
}
