/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pos.ui;

import java.awt.print.PrinterException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pos.model.ItemKeranjang;
import pos.model.Produk;
import pos.service.PosService;
import pos.util.FormatterUtil;

public class JPenjualan extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JPenjualan.class.getName());
    private static final String KOLOM_NAMA_PRODUK = "Nama Produk";
    private static final String KOLOM_HARGA = "Harga";
    private static final String FONT_UTAMA = "Segoe UI";

    private final transient PosService posService = new PosService();
    private DefaultTableModel modelProduk;
    private DefaultTableModel modelKeranjang;
    private transient Produk produkTerpilih;

    public JPenjualan() {
        initComponents();
        setLocationRelativeTo(null);
        txtQty.setText("1");
        inisialisasiTabel();
        muatDataProduk();
    }

    private void inisialisasiTabel() {
        modelProduk = new DefaultTableModel(new Object[]{"ID", KOLOM_NAMA_PRODUK, "Harga (Rp)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblProduk.setModel(modelProduk);

        modelKeranjang = new DefaultTableModel(new Object[]{"ID", KOLOM_NAMA_PRODUK, "Qty", KOLOM_HARGA, "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblKeranjang.setModel(modelKeranjang);

        tblProduk.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tblProduk.getSelectedRow();
                produkTerpilih = posService.getProdukByIndex(row);
                if (produkTerpilih != null) {
                    lblDipilih.setText(String.format(
                        "Dipilih: %s - %s (%s)",
                        produkTerpilih.getId(),
                        produkTerpilih.getNama(),
                        FormatterUtil.formatRupiah(produkTerpilih.getHarga())
                    ));
                }
            }
        });
    }

    private void muatDataProduk() {
        modelProduk.setRowCount(0);
        for (Produk p : posService.getDaftarProduk()) {
            modelProduk.addRow(new Object[]{p.getId(), p.getNama(), (int) p.getHarga()});
        }
    }

    private void refreshKeranjang() {
        modelKeranjang.setRowCount(0);
        for (ItemKeranjang item : posService.getKeranjang()) {
            modelKeranjang.addRow(new Object[]{
                item.getProduk().getId(),
                item.getProduk().getNama(),
                item.getQty(),
                (int) item.getProduk().getHarga(),
                (int) item.getSubtotal()
            });
        }
        lblTotal.setText("Total: " + FormatterUtil.formatRupiah(posService.hitungTotal()));
        lblPoints.setText("Points: " + posService.hitungPoints());
    }

    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName()
            );
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new JPenjualan().setVisible(true));
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        javax.swing.JPanel jPanel1 = new javax.swing.JPanel();
        javax.swing.JScrollPane jScrollPane1 = new javax.swing.JScrollPane();
        tblProduk = new javax.swing.JTable();
        lblDipilih = new javax.swing.JLabel();
        javax.swing.JLabel jLabel2 = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        javax.swing.JButton btnAddToCart = new javax.swing.JButton();
        javax.swing.JPanel jPanel2 = new javax.swing.JPanel();
        javax.swing.JScrollPane jScrollPane2 = new javax.swing.JScrollPane();
        tblKeranjang = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        lblPoints = new javax.swing.JLabel();
        javax.swing.JButton btnCheckout = new javax.swing.JButton();
        javax.swing.JButton btnCetak = new javax.swing.JButton();
        javax.swing.JScrollPane jScrollPane3 = new javax.swing.JScrollPane();
        txtStruk = new javax.swing.JTextArea();
        javax.swing.JMenuBar jMenuBar1 = new javax.swing.JMenuBar();
        javax.swing.JMenu jMenu1 = new javax.swing.JMenu();
        javax.swing.JMenuItem menuExit = new javax.swing.JMenuItem();
        javax.swing.JMenu jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("POIN Off-Sales - Java Swing");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Produk"));
        jPanel1.setToolTipText("");

        tblProduk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", KOLOM_NAMA_PRODUK, KOLOM_HARGA
            }
        ));
        jScrollPane1.setViewportView(tblProduk);

        lblDipilih.setFont(new java.awt.Font(FONT_UTAMA, 1, 12));
        lblDipilih.setText("Dipilih");

        jLabel2.setFont(new java.awt.Font(FONT_UTAMA, 1, 12));
        jLabel2.setText("Qty");

        btnAddToCart.setText("Add to Cart");
        btnAddToCart.addActionListener(this::btnAddToCartActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDipilih)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAddToCart))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDipilih)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddToCart))
                .addGap(0, 90, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Keranjang"));

        tblKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", KOLOM_NAMA_PRODUK, "Qty", KOLOM_HARGA, "Subtotal"
            }
        ));
        jScrollPane2.setViewportView(tblKeranjang);

        lblTotal.setFont(new java.awt.Font(FONT_UTAMA, 1, 14));
        lblTotal.setText("TOTAL : Rp0,00");

        lblPoints.setText("Points : 0");

        btnCheckout.setText("Checkout");
        btnCheckout.addActionListener(this::btnCheckoutActionPerformed);

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(this::btnCetakActionPerformed);

        jScrollPane3.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane3.setBorder(javax.swing.BorderFactory.createTitledBorder("Struk"));

        txtStruk.setColumns(20);
        txtStruk.setRows(5);
        jScrollPane3.setViewportView(txtStruk);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(btnCetak)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(btnCheckout)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPoints)
                            .addComponent(lblTotal))
                        .addGap(82, 82, 82)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCheckout)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPoints)))
                .addGap(15, 15, 15)
                .addComponent(btnCetak)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3))
        );

        jMenu1.setText("File");

        menuExit.setText("Exit");
        menuExit.addActionListener(this::menuExitActionPerformed);
        jMenu1.add(menuExit);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Help");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }

    private void menuExitActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String hasilStruk = posService.prosesCheckout();
            txtStruk.setText(hasilStruk);
            refreshKeranjang();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Keranjang Kosong", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtStruk.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Belum ada struk untuk dicetak. Silakan Checkout terlebih dahulu.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            txtStruk.print();
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak struk: " + ex.getMessage(), "Error Print", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnAddToCartActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int qty = Integer.parseInt(txtQty.getText().trim());
            posService.tambahKeKeranjang(produkTerpilih, qty);
            refreshKeranjang();
            txtQty.setText("1");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Qty harus berupa angka bulat!", "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private javax.swing.JLabel lblDipilih;
    private javax.swing.JLabel lblPoints;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTable tblKeranjang;
    private javax.swing.JTable tblProduk;
    private javax.swing.JTextField txtQty;
    private javax.swing.JTextArea txtStruk;
}