package hello.banvemaybay.gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

/**
 * Tiện ích giao diện dùng chung: bảng màu, định dạng JTable, nút bấm, hộp thoại thông báo.
 */
public final class UI {

    // ===== Color tokens (Light, Warm Graphite) =====
    public static final Color BG_PAGE       = new Color(0xF7F4EE);
    public static final Color BG_CARD       = new Color(0xFDFBF7);
    public static final Color BG_RAISED     = new Color(0xEFE9DF);
    public static final Color TEXT_PRIMARY  = new Color(0x1F1B16);
    public static final Color TEXT_SECOND   = new Color(0x5E554A);
    public static final Color TEXT_MUTED    = new Color(0x7B7266);
    public static final Color HAIRLINE      = new Color(0x1F, 0x1B, 0x16, 20);
    public static final Color ACCENT        = new Color(0xD4A843);
    public static final Color ACCENT_DARK   = new Color(0xB89038);
    public static final Color POSITIVE      = new Color(0x16A34A);
    public static final Color NEGATIVE      = new Color(0xDC2626);

    public static final Color SEAT_FREE     = new Color(0xEFE9DF);
    public static final Color SEAT_BOOKED   = new Color(0xB8B0A3);
    public static final Color SEAT_SELECTED = ACCENT;

    // ===== Radius & Spacing tokens =====
    public static final int R_KEYCAP  = 4;
    public static final int R_CONTROL = 8;
    public static final int R_CARD    = 12;

    public static final int S_4  = 4;
    public static final int S_6  = 6;
    public static final int S_8  = 8;
    public static final int S_12 = 12;
    public static final int S_16 = 16;
    public static final int S_20 = 20;
    public static final int S_24 = 24;

    private UI() { }

    public static AbstractBorder roundedBorder(int radius, Color color) {
        return new RoundedBorder(radius, color);
    }

    public static AbstractBorder hairlineBorder() {
        return new RoundedBorder(0, HAIRLINE);
    }

    public static EmptyBorder pad(int v) { return new EmptyBorder(v, v, v, v); }
    public static EmptyBorder padV(int v, int h) { return new EmptyBorder(v, h, v, h); }
    public static EmptyBorder pad(int t, int l, int b, int r) { return new EmptyBorder(t, l, b, r); }

    /** Định dạng JTable: tiêu đề neutral, dòng xen kẽ, canh phải cho cột số. */
    public static void styleTable(JTable t) {
        t.setRowHeight(32);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setAutoCreateRowSorter(true);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setSelectionBackground(ACCENT);
        t.setSelectionForeground(TEXT_PRIMARY);
        t.setBackground(BG_CARD);
        t.setForeground(TEXT_PRIMARY);
        t.setGridColor(HAIRLINE);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);

        DefaultTableCellRenderer body = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(tb, v, sel, foc, r, c);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                setBorder(UI.pad(0, 12, 0, 12));
                if (sel) {
                    setBackground(ACCENT);
                    setForeground(TEXT_PRIMARY);
                } else {
                    setBackground(r % 2 == 0 ? BG_CARD : BG_RAISED);
                    setForeground(TEXT_PRIMARY);
                }
                return this;
            }
        };
        t.setDefaultRenderer(Object.class, body);
        t.setDefaultRenderer(Number.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(tb, v, sel, foc, r, c);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                setHorizontalAlignment(SwingConstants.RIGHT);
                setBorder(UI.pad(0, 12, 0, 12));
                if (sel) {
                    setBackground(ACCENT);
                    setForeground(TEXT_PRIMARY);
                } else {
                    setBackground(r % 2 == 0 ? BG_CARD : BG_RAISED);
                    setForeground(TEXT_PRIMARY);
                }
                return this;
            }
        });

        JTableHeader h = t.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(100, 36));
        h.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        h.setBackground(BG_RAISED);
        h.setForeground(TEXT_SECOND);
        h.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, HAIRLINE));
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(tb, v, sel, foc, r, c);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(UI.pad(0, 12, 0, 12));
                setBackground(BG_RAISED);
                setForeground(TEXT_SECOND);
                return this;
            }
        });
    }

    /** Cột tiền: hiển thị "1.850.000 đ", canh phải. */
    public static void moneyColumn(JTable t, int col) {
        numberColumn(t, col);
        t.getColumnModel().getColumn(col).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(tb, v, sel, foc, r, c);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                if (v instanceof Number) {
                    setText(money(((Number) v).longValue()) + " đ");
                }
                setHorizontalAlignment(SwingConstants.RIGHT);
                setBorder(UI.pad(0, 12, 0, 12));
                if (sel) {
                    setBackground(ACCENT);
                    setForeground(TEXT_PRIMARY);
                } else {
                    setBackground(r % 2 == 0 ? BG_CARD : BG_RAISED);
                    setForeground(TEXT_PRIMARY);
                }
                return this;
            }
        });
    }

    /** Cột số: sắp xếp theo giá trị số. */
    public static void numberColumn(JTable t, int col) {
        @SuppressWarnings("unchecked")
        TableRowSorter<TableModel> s = (TableRowSorter<TableModel>) t.getRowSorter();
        if (s != null) {
            s.setComparator(col, (a, b) -> Long.compare(((Number) a).longValue(), ((Number) b).longValue()));
        }
    }

    /** 1850000 -> "1.850.000" */
    public static String money(long v) {
        return String.format("%,d", v).replace(',', '.');
    }

    public static void stylePrimaryButton(JButton b) {
        b.setBackground(TEXT_PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(roundedBorder(R_CONTROL, TEXT_PRIMARY));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleSecondaryButton(JButton b) {
        b.setBackground(BG_RAISED);
        b.setForeground(TEXT_PRIMARY);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(roundedBorder(R_CONTROL, HAIRLINE));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleDangerButton(JButton b) {
        b.setBackground(NEGATIVE);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(roundedBorder(R_CONTROL, NEGATIVE));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleAccentButton(JButton b) {
        b.setBackground(ACCENT);
        b.setForeground(TEXT_PRIMARY);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(roundedBorder(R_CONTROL, ACCENT));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleCompactButton(JButton b) {
        b.setBackground(BG_RAISED);
        b.setForeground(TEXT_PRIMARY);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(roundedBorder(R_KEYCAP, HAIRLINE));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleTextField(JTextField tf) {
        tf.setBackground(BG_CARD);
        tf.setForeground(TEXT_PRIMARY);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            roundedBorder(R_CONTROL, HAIRLINE),
            new EmptyBorder(6, 10, 6, 10)
        ));
    }

    public static void styleComboBox(JComboBox<?> cb) {
        cb.setBackground(BG_CARD);
        cb.setForeground(TEXT_PRIMARY);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cb.setBorder(roundedBorder(R_CONTROL, HAIRLINE));
        cb.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (isSelected) {
                    setBackground(ACCENT);
                    setForeground(TEXT_PRIMARY);
                } else {
                    setBackground(BG_CARD);
                    setForeground(TEXT_PRIMARY);
                }
                setBorder(UI.pad(4, 10, 4, 10));
                return this;
            }
        });
    }

    public static void styleCard(JPanel p) {
        p.setBackground(BG_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
            hairlineBorder(),
            new EmptyBorder(S_16, S_16, S_16, S_16)
        ));
    }

    public static void styleSectionHeader(JLabel l) {
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(TEXT_SECOND);
    }

    public static void stylePageTitle(JLabel l) {
        l.setFont(new Font("Segoe UI", Font.PLAIN, 28));
        l.setForeground(TEXT_PRIMARY);
    }

    public static void styleStatFigure(JLabel l) {
        l.setFont(new Font("Segoe UI", Font.PLAIN, 32));
        l.setForeground(TEXT_PRIMARY);
    }

    public static void styleStatLabel(JLabel l) {
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(TEXT_MUTED);
    }

    public static void info(Component p, String msg) {
        JOptionPane.showMessageDialog(p, msg, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void warn(Component p, String msg) {
        JOptionPane.showMessageDialog(p, msg, "Dữ liệu chưa hợp lệ", JOptionPane.WARNING_MESSAGE);
    }

    public static void error(Component p, String msg) {
        JOptionPane.showMessageDialog(p, msg, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirm(Component p, String msg) {
        return JOptionPane.showConfirmDialog(p, msg, "Xác nhận", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private static class RoundedBorder extends AbstractBorder {
        private final int radius;
        private final Color color;

        RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            if (radius > 0) {
                g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            } else {
                g2.drawRect(x, y, width - 1, height - 1);
            }
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(1, 1, 1, 1);
        }
    }
}
