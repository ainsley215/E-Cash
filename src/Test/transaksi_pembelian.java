 package Test;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

public class transaksi_pembelian extends javax.swing.JFrame {

    public transaksi_pembelian() {
        initComponents();
//        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
//        setExtendedState(JFrame.MAXIMIZED_HORIZ);
//        setVisible(true);
//        setResizable(false);
        label_id_pengguna.setText(halaman_login.idpengguna());
        id_produk.requestFocus();
        TabelFormat();

        tanggalSaatIni();
        getId();
        id_supplier();

    }

    private DefaultTableModel model;

    public void TabelFormat() {

        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int col) {
                if (col == 3) { //columnIndex: the column you want to make it editable
                    return true;
                } else {
                    return false;
                }
            }
        };

        model.addColumn("Id Tr");
        model.addColumn("Id Produk");
        model.addColumn("Nama Produk");
        model.addColumn("Harga");
        model.addColumn("Jumlah");
        model.addColumn("Total Harga");
        tabel_beli.getTableHeader().setBackground(new java.awt.Color(102, 153, 255));
        tabel_beli.getTableHeader().setForeground(java.awt.Color.BLACK);
        tabel_beli.getTableHeader().setPreferredSize(new Dimension(20, 35));
        tabel_beli.setModel(model);
        lebar_tabelbarang();
        id_produk.requestFocus();

    }

    public void tanggalSaatIni() {
        ActionListener taskPerformer = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String nol_jam = "", nol_menit = "", nol_detik = "";
                java.util.Date dateTime = new java.util.Date();
                int nilai_jam = dateTime.getHours();
                int nilai_menit = dateTime.getMinutes();
                int nilai_detik = dateTime.getSeconds();

                if (nilai_jam <= 9) {
                    nol_jam = "";
                }
                if (nilai_menit <= 9) {
                    nol_jam = "";
                }
                if (nilai_detik <= 9) {
                    nol_jam = "";
                }

                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);

                java.util.Date date = new java.util.Date();
                SimpleDateFormat s = new SimpleDateFormat("yyyy/MM/dd");

                label_tanggal.setText(s.format(date) + " " + jam + ":" + menit + ":" + detik + "");
            }
        };
        new Timer(1000, taskPerformer).start();

    }

    private void lebar_tabelbarang() {
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();

        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        tabel_beli.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);
        tabel_beli.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
        tabel_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tabel_beli.getColumnModel().getColumn(5).setCellRenderer(rightRenderer);
        tabel_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        center.setHorizontalAlignment(JLabel.CENTER);
        tabel_beli.getColumnModel().getColumn(1).setCellRenderer(center);
        tabel_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        ((DefaultTableCellRenderer) tabel_beli.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        JTableHeader thead = tabel_beli.getTableHeader();
        thead.setBackground(new Color(205, 31, 31));
        thead.setForeground(Color.BLACK);
        thead.setFont(new Font("Tahoma", Font.BOLD, 14));

        TableColumn kolom;
        tabel_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
        kolom = tabel_beli.getColumnModel().getColumn(0);
        kolom.setPreferredWidth(40);
        kolom = tabel_beli.getColumnModel().getColumn(1);
        kolom.setPreferredWidth(130);
        kolom = tabel_beli.getColumnModel().getColumn(2);
        kolom.setPreferredWidth(200);
        kolom = tabel_beli.getColumnModel().getColumn(3);
        kolom.setPreferredWidth(50);
        kolom = tabel_beli.getColumnModel().getColumn(4);
        kolom.setPreferredWidth(50);
        kolom = tabel_beli.getColumnModel().getColumn(5);
        kolom.setPreferredWidth(50);

    }

    public void getId() {
        try {
            String sql = "SELECT id_tr_beli FROM tr_beli ORDER BY id_tr_beli DESC";
            Connection conn = Koneksi.Koneksi_database.configDB(); // Remove the (Connection) casting
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);

            if (rs.next()) {
                String idTB = rs.getString("id_tr_beli").substring(3);
                String AN = "" + (Integer.parseInt(idTB) + 1);
                String Nol = "";
                if (AN.length() == 1) {
                    Nol = "00";
                } else if (AN.length() == 2) {
                    Nol = "0";
                } else if (AN.length() == 3) {
                    Nol = "";
                }

                label_id_tr.setText("TRB" + Nol + AN);
            } else {
                label_id_tr.setText("TRB001");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR getId: " + e.getMessage());
        }
    }

    public void id_supplier() {
        try {
            String sql = "SELECT id_supplier, nama_supplier FROM supplier ORDER BY id_supplier DESC";
            id_supplier.addItem("Pilih id dan nama");
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            java.sql.Statement stm = conn.createStatement();
            java.sql.ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String supplierItem = rs.getString("id_supplier") + " - " + rs.getString("nama_supplier");
                id_supplier.addItem(supplierItem);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR " + e.getMessage());
        }
    }

//    private String getHargaBarangFromProduk(String idProduk) {
//        String hargaBarang = "";
//        try {
//            String query = "SELECT harga_beli_per_barang FROM produk WHERE id_produk = ?";
//            try (Connection conn = Koneksi.Koneksi_database.configDB(); PreparedStatement stat = conn.prepareStatement(query)) {
//                stat.setString(1, idProduk);
//                ResultSet r = stat.executeQuery();
//                if (r.next()) {
//                    hargaBarang = String.valueOf(r.getInt("harga_beli"));
//                } else {
//                    JOptionPane.showMessageDialog(null, "Product not found");
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//                System.out.println(ex.getMessage());
//            }
//        } catch (NumberFormatException ex) {
//            ex.printStackTrace();
//            JOptionPane.showMessageDialog(null, "Invalid product ID value");
//        }
//        return hargaBarang;
//    }
    public void totalBiaya() {
        int jumlahBaris = tabel_beli.getRowCount();
        int totalBiaya = 0;
        int jumlahBarang, hargaBarang;
        for (int i = 0; i < jumlahBaris; i++) {
            jumlahBarang = Integer.parseInt(tabel_beli.getValueAt(i, 4).toString());
            hargaBarang = Integer.parseInt(tabel_beli.getValueAt(i, 3).toString());
            totalBiaya = totalBiaya + (jumlahBarang * hargaBarang);
        }

        String idr1 = Koneksi.Rupiah.convertToRupiah(Integer.parseInt(String.valueOf(totalBiaya)));
        label_total.setText(idr1);

        System.out.println("TOTAL HARGAAAA = " + totalBiaya);
        this.totalhargadiambil = totalBiaya;
        totalhargabrg.setText("" + totalBiaya);
        totalhargabrg.setVisible(false);
    }

    public int totalhargadiambil;

    public void tambahTransaksi() {
        int jumlah1, harga, total;

        jumlah1 = Integer.valueOf(jumlah.getText());
        harga = Integer.valueOf(total_harga_beli_satuan.getText());
        total = jumlah1 * harga;

        label_total.setText(String.valueOf(total));

        loadData();

        totalBiaya();
        totalJumlah();
        this.id_produk.setText("");
        this.nama_produk.setText("");
        this.jumlah.setText("");
        this.total_harga_beli_satuan.setText("");
        id_produk.requestFocus();
    }

    public void totalJumlah() {
        int jumlahBaris = tabel_beli.getRowCount();
        int hargaBarang = 0;
        int totalJumlah = 0;
        for (int i = 0; i < jumlahBaris; i++) {
            hargaBarang = Integer.parseInt(tabel_beli.getValueAt(i, 4).toString());
            totalJumlah = totalJumlah + hargaBarang;//dapatkan harga barang
        }
        System.out.println("Barang yang dibeli = " + totalJumlah);
        System.out.println("harga barang = " + hargaBarang);
        totalbarang.setText("" + totalJumlah);
        totalbarang.setVisible(false);
    }

    public void loadData() {

        int totalBrgDb = 0;
        int jmlBrg = 0;
        int jmlBrg2 = Integer.parseInt(jumlah.getText());

        String sql = "SELECT * FROM produk WHERE id_produk ='" + id_produk.getText() + "'";

        for (int i = 0; i < model.getRowCount(); i++) {
            if (id_produk.getText().equals(String.valueOf(tabel_beli.getValueAt(i, 1)))) {
                jmlBrg += Integer.parseInt(String.valueOf(tabel_beli.getValueAt(i, 4)));
            }
        }
        int jmlTotal = jmlBrg + jmlBrg2;

        try {
            java.sql.Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            java.sql.PreparedStatement stm = conn.prepareStatement(sql);
            java.sql.ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                totalBrgDb = Integer.parseInt(rs.getString(3));
            }

        } catch (Exception e) {
            e.getMessage();
        }

        System.out.println(totalBrgDb);
        System.out.println(jmlTotal);
        if (totalBrgDb == 0) {
            JOptionPane.showMessageDialog(null, "Produk tidak tersedia!");
            System.out.println("TOTAL BARANG DI TABEL" + totalBrgDb);

        } else if (jumlah.getText().equals("0")) {
            JOptionPane.showMessageDialog(null, "Jumlah beli tidak boleh nol!");
        } else if (totalBrgDb < jmlTotal) {
            JOptionPane.showMessageDialog(null, "Stok produk tidak mencukupi!");

        } else {

            String IdPro = id_produk.getText();
            boolean duplikasi = true;
            if (tabel_beli.getRowCount() >= 1) {

                for (int i = 0; i < model.getRowCount(); i++) {

                    String kode = (String) model.getValueAt(i, 1);

                    if (kode.equalsIgnoreCase(IdPro)) {
                        System.out.println("KODE PRODUK = " + kode);
                        System.out.println("DUPLIKASI = " + duplikasi);

                        duplikasi = false;
                        // Modify the quantity of the last row
                        int oldQuantity = Integer.parseInt((String) model.getValueAt(i, 4));

                        int newQuantity = oldQuantity + Integer.parseInt(jumlah.getText());
                        // int hargaBaru = harga + Integer.parseInt(hargaBarang);
                        model.setValueAt(Integer.toString(newQuantity), i, 4);
                        String total = Integer.toString(newQuantity * Integer.parseInt(total_harga_beli_satuan.getText()));
                        model.setValueAt(total, i, 5);
                    }

                }
            }//batas

            String namadanvarian = nama_produk.getText() + " " + lbl_harga_beli_per_barang.getText();
            int hargafix = Integer.parseInt(total_harga_beli_satuan.getText());

            if (duplikasi) {
                model.addRow(new Object[]{
                    label_id_tr.getText(),
                    id_produk.getText(),
                    namadanvarian,
                    total_harga_beli_satuan.getText(),
                    jumlah.getText(),
                    hargafix
                });
            }// Tambahkan row baru jika tidak ada duplikasi

            tabel_beli.setModel(model);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbl_harga_jual_per_barang = new javax.swing.JLabel();
        totalhargabrg = new javax.swing.JLabel();
        totalbarang = new javax.swing.JLabel();
        lbl_harga_beli_per_barang = new javax.swing.JLabel();
        kembali = new javax.swing.JButton();
        label_id_tr = new javax.swing.JLabel();
        label_id_pengguna = new javax.swing.JLabel();
        label_tanggal = new javax.swing.JLabel();
        id_supplier = new javax.swing.JComboBox<>();
        label_total = new javax.swing.JLabel();
        nama_produk = new javax.swing.JTextField();
        jumlah = new javax.swing.JTextField();
        total_harga_beli_satuan = new javax.swing.JTextField();
        id_produk = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabel_beli = new javax.swing.JTable();
        simpan = new javax.swing.JButton();
        hapus = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        kembali.setBorder(null);
        kembali.setContentAreaFilled(false);
        kembali.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        kembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kembaliActionPerformed(evt);
            }
        });
        getContentPane().add(kembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 660, 80, 40));

        label_id_tr.setBackground(new java.awt.Color(0,0,0,0));
        label_id_tr.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        getContentPane().add(label_id_tr, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 150, 40));

        label_id_pengguna.setBackground(new java.awt.Color(0,0,0,0));
        label_id_pengguna.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        getContentPane().add(label_id_pengguna, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 190, 150, 40));

        label_tanggal.setBackground(new java.awt.Color(0,0,0,0));
        label_tanggal.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        getContentPane().add(label_tanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 330, 150, 30));

        id_supplier.setBackground(new java.awt.Color(0,0,0,0));
        id_supplier.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        id_supplier.setBorder(null);
        id_supplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_supplierActionPerformed(evt);
            }
        });
        getContentPane().add(id_supplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 170, 40));

        label_total.setBackground(new java.awt.Color(0,0,0,0));
        label_total.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        getContentPane().add(label_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 410, 150, 30));

        nama_produk.setBackground(new java.awt.Color(0,0,0,0));
        nama_produk.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        nama_produk.setBorder(null);
        getContentPane().add(nama_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 550, 150, 30));

        jumlah.setBackground(new java.awt.Color(0,0,0,0));
        jumlah.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        jumlah.setBorder(null);
        jumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jumlahActionPerformed(evt);
            }
        });
        jumlah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jumlahKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jumlahKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jumlahKeyTyped(evt);
            }
        });
        getContentPane().add(jumlah, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 550, 150, 30));

        total_harga_beli_satuan.setBackground(new java.awt.Color(0,0,0,0));
        total_harga_beli_satuan.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        total_harga_beli_satuan.setBorder(null);
        getContentPane().add(total_harga_beli_satuan, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 550, 150, 30));

        id_produk.setBackground(new java.awt.Color(0,0,0,0));
        id_produk.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        id_produk.setBorder(null);
        id_produk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_produkActionPerformed(evt);
            }
        });
        id_produk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                id_produkKeyPressed(evt);
            }
        });
        getContentPane().add(id_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(303, 542, 150, 40));

        tabel_beli.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabel_beli);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 120, 880, 330));

        simpan.setBackground(new java.awt.Color(0,0,0,0));
        simpan.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        simpan.setBorder(null);
        simpan.setBorderPainted(false);
        simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                simpanActionPerformed(evt);
            }
        });
        simpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                simpanKeyPressed(evt);
            }
        });
        getContentPane().add(simpan, new org.netbeans.lib.awtextra.AbsoluteConstraints(1200, 260, 120, 40));

        hapus.setBackground(new java.awt.Color(0,0,0,0));
        hapus.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        hapus.setBorder(null);
        hapus.setBorderPainted(false);
        hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hapusActionPerformed(evt);
            }
        });
        getContentPane().add(hapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(1200, 330, 120, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Group 564 (1).png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1440, 830));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kembaliActionPerformed
        halaman_transaksi halaman12 = new halaman_transaksi();
        halaman12.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_kembaliActionPerformed

    private void simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanActionPerformed
        if (id_supplier.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Pilih id dan nama supplier");
            return;
        }

        String noTransaksi = label_id_tr.getText();
        String kodeP = label_id_pengguna.getText();
        String kodeS = id_supplier.getSelectedItem().toString().split(" - ")[0];
        String tanggal = label_tanggal.getText().substring(0, 10);
        String totalS = label_total.getText();
        String idProduk = id_produk.getText();
        String namaProduk = nama_produk.getText();
        String jumlahStr = jumlah.getText();
        String totalHargaBeliStr = total_harga_beli_satuan.getText();

        String totalhargatext1 = label_total.getText();
        String totalhargaclean1 = totalhargatext1.replaceAll("\\D+", "");
        int totalhargaint1 = Integer.parseInt(totalhargaclean1);

        try {
            String sql = "INSERT INTO `tr_beli`(`id_tr_beli`, `id_pengguna`, `id_supplier`, `tanggal_tr_beli`, `total`) VALUES "
                    + "('" + noTransaksi + "','" + kodeP + "','" + kodeS + "','" + tanggal + "','" + totalhargaint1 + "')";
            Connection con = Koneksi.Koneksi_database.configDB();
            PreparedStatement pst = con.prepareStatement(sql);
            System.out.println("QUERY TRANSAKSI = " + sql);
            pst.executeUpdate();
            pst.close();
        } catch (Exception e) {
            System.out.println("Simpan pembelian error: " + e.getMessage());
            e.printStackTrace();
        }

        try {
            Connection c = Koneksi.Koneksi_database.configDB();
            int baris = tabel_beli.getRowCount();

            for (int i = 0; i < baris; i++) {
                String sql = "INSERT INTO `detail_tr_beli` (`id_tr_beli`, `id_produk`, `nama_produk`, `jumlah`, `total_harga_beli`) VALUES "//, `harga_jual_per_barang`
                        + "('" + noTransaksi + "','" + tabel_beli.getValueAt(i, 1) + "','" + tabel_beli.getValueAt(i, 2) + "','" + tabel_beli.getValueAt(i, 4) + "','" + tabel_beli.getValueAt(i, 5) + "')";
                System.out.println("SQL DETAIL TRANS = " + sql);
                PreparedStatement p = c.prepareStatement(sql);
                p.executeUpdate();
                p.close();
                JOptionPane.showMessageDialog(rootPane, "Data berhasil disimpan!");

                this.label_id_tr.setText("");
                this.label_id_pengguna.setText("");
                this.id_supplier.setSelectedIndex(0);
                this.label_total.setText("");
                tanggalSaatIni();
                getId();
//                TabelFormat();
            }

        } catch (Exception e) {
            System.out.println("Simpan pembelian rinci error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_simpanActionPerformed

    private void id_supplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_supplierActionPerformed
        id_supplier.getSelectedItem().equals(" ");
        try {
            String sql = "SELECT id_supplier, nama_supplier FROM supplier WHERE id_supplier = '" + id_supplier.getSelectedItem() + "'";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            java.sql.Statement stm = conn.createStatement();
            java.sql.ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String supplierItem = rs.getString("id_supplier") + " - " + rs.getString("nama_supplier");
                id_supplier.addItem(supplierItem);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR " + e.getMessage());
        }
    }//GEN-LAST:event_id_supplierActionPerformed

    private void hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hapusActionPerformed
        int status;
        status = JOptionPane.showConfirmDialog(this, "Apakah anda yakin ingin menghapus data?", "Confirm", JOptionPane.YES_OPTION, JOptionPane.QUESTION_MESSAGE);
        switch (status) {
            case JOptionPane.YES_OPTION: 
        try {
                String idTJ = this.label_id_tr.getText(),
                        sql = "DELETE FROM tr_beli WHERE id_tr_beli = '" + idTJ + "'";

                Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
                Statement stat = conn.createStatement();
                if (stat.executeUpdate(sql) > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    this.TabelFormat();
                } else {
                    JOptionPane.showMessageDialog(this, "Data gagal dihapus!");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
            this.id_supplier.setSelectedIndex(0);
            this.label_id_pengguna.setText("");
            this.label_tanggal.setText("");
            this.label_total.setText("0");
            this.label_id_tr.setText("");

            this.id_produk.setText("");
            this.nama_produk.setText("");
            this.jumlah.setText("");
            this.total_harga_beli_satuan.setText("0");
            this.TabelFormat();
            tanggalSaatIni();
            getId();
            break;
        }
    }//GEN-LAST:event_hapusActionPerformed

    private void id_produkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_produkActionPerformed
        String inputId = id_produk.getText().toString();
        if (!inputId.isEmpty()) {
            try {
                String sql = "SELECT produk.harga_beli_per_barang, produk.nama_produk, detail_tr_beli.total_harga_beli "
                        + "FROM produk "
                        + "JOIN detail_tr_beli ON produk.id_produk = detail_tr_beli.id_produk "
                        + "WHERE produk.id_produk = ?";
                Connection conn = Koneksi.Koneksi_database.configDB();
                PreparedStatement stm = conn.prepareStatement(sql);
                stm.setString(1, inputId);
                ResultSet rs = stm.executeQuery();
                if (rs.next()) {
                    // Di sini,  bisa menetapkan nilai ke komponen GUI atau melakukan apa pun yang diperlukan
                    // Misalnya, menetapkan nilai ke komponen 'nama_produk'
                    nama_produk.setText(rs.getString("nama_produk"));
                    int harga_satuan = rs.getInt("harga_beli_per_barang");
                    total_harga_beli_satuan.setText(String.valueOf(harga_satuan));
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "ERROR jTextField_IdProActionPerformed" + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please enter a product ID");
        }
    }//GEN-LAST:event_id_produkActionPerformed

    private void id_produkKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_id_produkKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            try {
                String query = "SELECT * FROM produk WHERE id_produk = '" + id_produk.getText() + "'";
                Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
                Statement stat = conn.createStatement();
                ResultSet r = stat.executeQuery(query);

                if (r.next()) {

                    this.nama_produk.setText(r.getString("nama_produk"));
                    this.total_harga_beli_satuan.setText(r.getString("harga_jual_per_barang"));
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                System.out.println(ex.getMessage());
            }
            jumlah.requestFocus();
        }
    }//GEN-LAST:event_id_produkKeyPressed

    private void jumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jumlahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jumlahActionPerformed

    private void jumlahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jumlahKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (jumlah.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Jumlah belanja tidak boleh kosong.");
            } else {

                tambahTransaksi();
            }
            id_produk.requestFocus();
        }
    }//GEN-LAST:event_jumlahKeyPressed

    private void jumlahKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jumlahKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_jumlahKeyTyped

    private void simpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_simpanKeyPressed

    }//GEN-LAST:event_simpanKeyPressed

    private void jumlahKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jumlahKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jumlahKeyReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(transaksi_pembelian.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(transaksi_pembelian.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(transaksi_pembelian.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(transaksi_pembelian.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new transaksi_pembelian().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton hapus;
    private javax.swing.JTextField id_produk;
    private javax.swing.JComboBox<String> id_supplier;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jumlah;
    private javax.swing.JButton kembali;
    private javax.swing.JLabel label_id_pengguna;
    private javax.swing.JLabel label_id_tr;
    private javax.swing.JLabel label_tanggal;
    private javax.swing.JLabel label_total;
    public static javax.swing.JLabel lbl_harga_beli_per_barang;
    public static javax.swing.JLabel lbl_harga_jual_per_barang;
    private javax.swing.JTextField nama_produk;
    private javax.swing.JButton simpan;
    private javax.swing.JTable tabel_beli;
    private javax.swing.JTextField total_harga_beli_satuan;
    public static javax.swing.JLabel totalbarang;
    private javax.swing.JLabel totalhargabrg;
    // End of variables declaration//GEN-END:variables
}
