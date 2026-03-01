package Test;

import BarChart.Util;
import Koneksi.Koneksi_database;
import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import jbarcodebean.JBarcodeBean;
import net.sourceforge.jbarcodebean.model.AbstractBarcodeStrategy;
import net.sourceforge.jbarcodebean.model.Codabar;
import net.sourceforge.jbarcodebean.model.Code11;
import net.sourceforge.jbarcodebean.model.Code128;
import net.sourceforge.jbarcodebean.model.Code39;
import net.sourceforge.jbarcodebean.model.Code93;
import net.sourceforge.jbarcodebean.model.Ean13;
import net.sourceforge.jbarcodebean.model.Ean8;
import net.sourceforge.jbarcodebean.model.Interleaved25;
import net.sourceforge.jbarcodebean.model.MSI;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class halaman_produk extends javax.swing.JFrame {

    private BufferedImage image = null;

    public halaman_produk() {
        initComponents();
        setVisible(true);
        setResizable(false);
        tabelProduk();
        tanggal();
    }

    public void tanggal() {
        long millis = System.currentTimeMillis();
        Date date = new java.sql.Date(millis);
        System.out.println(date);
        String tgl = date.toString();

        Calendar c = java.util.Calendar.getInstance();
        int tanggal = c.get(Calendar.DAY_OF_MONTH),
                bulan = c.get(Calendar.MONTH),
                tahun = c.get(Calendar.YEAR);

        String txt = getNamaHari(c.get(Calendar.DAY_OF_WEEK)) + ", "
                + tanggal + " " + getNamaBulan(bulan) + " " + tahun;

        this.lbl_tanggal.setText(txt);
    }
    private Calendar kalender = Calendar.getInstance();

    public String getNamaHari(int dayOfWeek) {
        switch (kalender.get(Calendar.DAY_OF_WEEK)) {
            case Calendar.SUNDAY:
                return "Minggu";
            case Calendar.MONDAY:
                return "Senin";
            case Calendar.TUESDAY:
                return "Selasa";
            case Calendar.WEDNESDAY:
                return "Rabu";
            case Calendar.THURSDAY:
                return "Kamis";
            case Calendar.FRIDAY:
                return "Jumat";
            case Calendar.SATURDAY:
                return "Sabtu";
            default:
                return "null";
        }
    }

    public String getNamaBulan(int bulan) {
        switch (bulan) {
            case Calendar.JANUARY:
                return "Januari";
            case Calendar.FEBRUARY:
                return "Februari";
            case Calendar.MARCH:
                return "Maret";
            case Calendar.APRIL:
                return "April";
            case Calendar.MAY:
                return "Mei";
            case Calendar.JUNE:
                return "Juni";
            case Calendar.JULY:
                return "Juli";
            case Calendar.AUGUST:
                return "Agustus";
            case Calendar.SEPTEMBER:
                return "September";
            case Calendar.OCTOBER:
                return "Oktober";
            case Calendar.NOVEMBER:
                return "November";
            case Calendar.DECEMBER:
                return "Desember";
            default:
                return "null";
        }
    }

    public void tabelProduk() {
        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("id_produk");
        tbl.addColumn("nama_produk");
        tbl.addColumn("stock_produk");
        tbl.addColumn("harga_jual_per_barang");
        tbl.addColumn("harga_beli_per_barang");
        Table_Produk.setModel(tbl);
        try {
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement stat = conn.createStatement();
            ResultSet res = stat.executeQuery("select * from produk");
            while (res.next()) {
                tbl.addRow(new Object[]{
                    res.getString("id_produk"),
                    res.getString("nama_produk"),
                    res.getString("stock_produk"),
                    Util.convertToRupiah(Integer.parseInt(res.getString("harga_jual_per_barang"))),
                    Util.convertToRupiah(Integer.parseInt(res.getString("harga_beli_per_barang"))),});
                Table_Produk.setModel(tbl);

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah" + e);
        }
    }

    private void showData(String idProduk) {
        try {
            String query = "SELECT * FROM produk WHERE id_produk = '" + idProduk + "'";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement stat = conn.createStatement();
            ResultSet r = stat.executeQuery(query);

            if (r.next()) {
                this.TextField_id_produk.setText(r.getString("id_produk"));
                this.TextField_nama_produk.setText(r.getString("nama_produk"));
                this.TextField_stock_produk.setText(r.getString("stock_produk"));
                this.TextField_harga_jual.setText(r.getString("harga_jual_per_barang"));
                this.TextField_harga_beli.setText(r.getString("harga_beli_per_barang"));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println(ex.getMessage());
        }
    }

    private void bubbleSortByStockProduk(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tukar elemen jika elemen saat ini lebih besar dari elemen berikutnya
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    private int[] getStockProdukArray() {
        DefaultTableModel model = (DefaultTableModel) Table_Produk.getModel();
        int rowCount = model.getRowCount();
        int[] stockProdukArray = new int[rowCount];

        for (int i = 0; i < rowCount; i++) {
            stockProdukArray[i] = Integer.parseInt(model.getValueAt(i, 2).toString());
        }

        return stockProdukArray;
    }

    private void urutkanStokProduk() {
        int[] stockProdukArray = getStockProdukArray();
        bubbleSortByStockProduk(stockProdukArray);
        updateTableWithSortedData(stockProdukArray);
    }

    private void updateTableWithSortedData(int[] sortedStokProdukArray) {
        DefaultTableModel model = (DefaultTableModel) Table_Produk.getModel();
        int rowCount = model.getRowCount();

        // Memasukkan data yang telah diurutkan ke dalam tabel
        for (int i = 0; i < rowCount; i++) {
            model.setValueAt(sortedStokProdukArray[i], i, 2);
        }
    }

    public void cariData(String kataKunci) {
        DefaultTableModel model = (DefaultTableModel) Table_Produk.getModel();
        int rowCount = model.getRowCount();
        boolean ditemukan = false;

        for (int i = 0; i < rowCount; i++) {
            String idProduk = model.getValueAt(i, 0).toString();
            String namaProduk = model.getValueAt(i, 1).toString();
            String stockProduk = model.getValueAt(i, 2).toString();
            String hargaJual = model.getValueAt(i, 3).toString();
            String hargaBeli = model.getValueAt(i, 4).toString();

            // Cek apakah ada data yang cocok dengan kata kunci
            if (idProduk.contains(kataKunci)
                    || namaProduk.contains(kataKunci)
                    || stockProduk.contains(kataKunci)
                    || hargaJual.contains(kataKunci)
                    || hargaBeli.contains(kataKunci)) {

                // Jika cocok, tampilkan baris tersebut
                Table_Produk.setRowSelectionInterval(i, i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan");
        }
    }

    /*
    private AbstractBarcodeStrategy getCodeType(String codeType){
        AbstractBarcodeStrategy mCodeType = null;
        switch (codeType) {
            case "Code11":
                mCodeType = new Code11();
                break;
            case "Code39":
                mCodeType = new Code39();
                break;
            case "Code93":
                mCodeType = new Code93();
                break;
            case "Code128":
                mCodeType = new Code128();
                break;
            case "Codabar":
                mCodeType = new Codabar();
                break;
            case "Ean8":
                mCodeType = new Ean8();
                break;
            case "Ean13":
                mCodeType = new Ean13();
                break;
            case "Interleaved25":
                mCodeType = new Interleaved25();
                break;
            case "MSI":
                mCodeType = new MSI();
                break;
            default:
                mCodeType = null;
        }
        
        
        return mCodeType;
        
    }
    Khusus kalau ada combobox pakai ini aja
     */
    private boolean exportBarcode(BufferedImage imageBarcode) {
        JFileChooser fileChooser = new JFileChooser();
        Window window = SwingUtilities.getWindowAncestor(this);
        int action = fileChooser.showSaveDialog(window);
        if (action == JFileChooser.APPROVE_OPTION) {
            File fileBarcode = fileChooser.getSelectedFile();
            if (!fileBarcode.toString().endsWith(".png")) {
                fileBarcode = new File(fileBarcode.getAbsolutePath() + ".png");
            }
            try {
                ImageIO.write(imageBarcode, "png", fileBarcode);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Button_keluar = new javax.swing.JButton();
        Button_pengaturan = new javax.swing.JButton();
        Button_member = new javax.swing.JButton();
        Button_laporan = new javax.swing.JButton();
        Button_supplier = new javax.swing.JButton();
        Button_transaksi = new javax.swing.JButton();
        Button_produk = new javax.swing.JButton();
        Button_beranda = new javax.swing.JButton();
        Button_tambah = new javax.swing.JButton();
        Button_hapus = new javax.swing.JButton();
        Button_edit = new javax.swing.JButton();
        Button_cari = new javax.swing.JButton();
        Button_sort = new javax.swing.JButton();
        jButton1_generate = new javax.swing.JButton();
        jButton2_export = new javax.swing.JButton();
        TextField_nama_produk = new javax.swing.JTextField();
        TextField_stock_produk = new javax.swing.JTextField();
        TextField_harga_beli = new javax.swing.JTextField();
        TextField_harga_jual = new javax.swing.JTextField();
        TextField_cari = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_Produk = new javax.swing.JTable();
        lbl_tanggal = new javax.swing.JLabel();
        TextField_id_produk = new javax.swing.JTextField();
        jLabel2_barcode = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Button_keluar.setBackground(new java.awt.Color(0,0,0,0));
        Button_keluar.setBorder(null);
        Button_keluar.setBorderPainted(false);
        Button_keluar.setContentAreaFilled(false);
        Button_keluar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_keluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_keluarActionPerformed(evt);
            }
        });
        getContentPane().add(Button_keluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 740, 230, 60));

        Button_pengaturan.setBackground(new java.awt.Color(0,0,0,0));
        Button_pengaturan.setBorder(null);
        Button_pengaturan.setBorderPainted(false);
        Button_pengaturan.setContentAreaFilled(false);
        Button_pengaturan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_pengaturan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_pengaturanActionPerformed(evt);
            }
        });
        getContentPane().add(Button_pengaturan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 560, 230, 60));

        Button_member.setBackground(new java.awt.Color(0,0,0,0));
        Button_member.setBorder(null);
        Button_member.setBorderPainted(false);
        Button_member.setContentAreaFilled(false);
        Button_member.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_member.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_memberActionPerformed(evt);
            }
        });
        getContentPane().add(Button_member, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 230, 60));

        Button_laporan.setBackground(new java.awt.Color(0,0,0,0));
        Button_laporan.setBorder(null);
        Button_laporan.setBorderPainted(false);
        Button_laporan.setContentAreaFilled(false);
        Button_laporan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_laporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_laporanActionPerformed(evt);
            }
        });
        getContentPane().add(Button_laporan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 230, 60));

        Button_supplier.setBackground(new java.awt.Color(0,0,0,0));
        Button_supplier.setBorder(null);
        Button_supplier.setBorderPainted(false);
        Button_supplier.setContentAreaFilled(false);
        Button_supplier.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_supplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_supplierActionPerformed(evt);
            }
        });
        getContentPane().add(Button_supplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 230, 60));

        Button_transaksi.setBackground(new java.awt.Color(0,0,0,0));
        Button_transaksi.setBorder(null);
        Button_transaksi.setBorderPainted(false);
        Button_transaksi.setContentAreaFilled(false);
        Button_transaksi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_transaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_transaksiActionPerformed(evt);
            }
        });
        getContentPane().add(Button_transaksi, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 230, 60));

        Button_produk.setBackground(new java.awt.Color(0,0,0,0));
        Button_produk.setBorder(null);
        Button_produk.setBorderPainted(false);
        Button_produk.setContentAreaFilled(false);
        Button_produk.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_produk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_produkActionPerformed(evt);
            }
        });
        getContentPane().add(Button_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 230, 60));

        Button_beranda.setBackground(new java.awt.Color(0,0,0,0));
        Button_beranda.setBorder(null);
        Button_beranda.setBorderPainted(false);
        Button_beranda.setContentAreaFilled(false);
        Button_beranda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_beranda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_berandaActionPerformed(evt);
            }
        });
        getContentPane().add(Button_beranda, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 230, 60));

        Button_tambah.setBackground(new java.awt.Color(0,0,0,0));
        Button_tambah.setBorder(null);
        Button_tambah.setBorderPainted(false);
        Button_tambah.setContentAreaFilled(false);
        Button_tambah.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_tambahActionPerformed(evt);
            }
        });
        getContentPane().add(Button_tambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 410, 120, 50));

        Button_hapus.setBackground(new java.awt.Color(0,0,0,0));
        Button_hapus.setBorder(null);
        Button_hapus.setBorderPainted(false);
        Button_hapus.setContentAreaFilled(false);
        Button_hapus.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_hapusActionPerformed(evt);
            }
        });
        getContentPane().add(Button_hapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 420, 110, 40));

        Button_edit.setBackground(new java.awt.Color(0,0,0,0));
        Button_edit.setBorder(null);
        Button_edit.setBorderPainted(false);
        Button_edit.setContentAreaFilled(false);
        Button_edit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_editActionPerformed(evt);
            }
        });
        getContentPane().add(Button_edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 420, 120, 40));

        Button_cari.setBackground(new java.awt.Color(0,0,0,0));
        Button_cari.setBorder(null);
        Button_cari.setBorderPainted(false);
        Button_cari.setContentAreaFilled(false);
        Button_cari.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_cariActionPerformed(evt);
            }
        });
        getContentPane().add(Button_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(1330, 470, 50, 50));

        Button_sort.setBackground(new java.awt.Color(0,0,0,0));
        Button_sort.setBorder(null);
        Button_sort.setBorderPainted(false);
        Button_sort.setContentAreaFilled(false);
        Button_sort.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_sort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_sortActionPerformed(evt);
            }
        });
        getContentPane().add(Button_sort, new org.netbeans.lib.awtextra.AbsoluteConstraints(1250, 420, 120, 40));

        jButton1_generate.setBackground(new java.awt.Color(0,0,0,0));
        jButton1_generate.setBorder(null);
        jButton1_generate.setBorderPainted(false);
        jButton1_generate.setContentAreaFilled(false);
        jButton1_generate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1_generate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1_generateActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1_generate, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 120, 180, 40));

        jButton2_export.setBackground(new java.awt.Color(0,0,0,0));
        jButton2_export.setBorder(null);
        jButton2_export.setBorderPainted(false);
        jButton2_export.setContentAreaFilled(false);
        jButton2_export.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2_export.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2_exportActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2_export, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 420, 180, 40));

        TextField_nama_produk.setBackground(new java.awt.Color(0,0,0,0));
        TextField_nama_produk.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_nama_produk.setForeground(new java.awt.Color(0, 0, 0));
        TextField_nama_produk.setBorder(null);
        getContentPane().add(TextField_nama_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 200, 190, 30));

        TextField_stock_produk.setBackground(new java.awt.Color(0,0,0,0));
        TextField_stock_produk.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_stock_produk.setForeground(new java.awt.Color(0, 0, 0));
        TextField_stock_produk.setBorder(null);
        getContentPane().add(TextField_stock_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 270, 130, 30));

        TextField_harga_beli.setBackground(new java.awt.Color(0,0,0,0));
        TextField_harga_beli.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_harga_beli.setForeground(new java.awt.Color(0, 0, 0));
        TextField_harga_beli.setBorder(null);
        getContentPane().add(TextField_harga_beli, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 340, 140, 30));

        TextField_harga_jual.setBackground(new java.awt.Color(0,0,0,0));
        TextField_harga_jual.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_harga_jual.setForeground(new java.awt.Color(0, 0, 0));
        TextField_harga_jual.setBorder(null);
        TextField_harga_jual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextField_harga_jualActionPerformed(evt);
            }
        });
        getContentPane().add(TextField_harga_jual, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 410, 150, 30));

        TextField_cari.setBackground(new java.awt.Color(0,0,0,0));
        TextField_cari.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_cari.setForeground(new java.awt.Color(0, 0, 0));
        TextField_cari.setBorder(null);
        TextField_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextField_cariActionPerformed(evt);
            }
        });
        getContentPane().add(TextField_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 480, 260, 30));

        Table_Produk.setBackground(new java.awt.Color(0, 0, 0));
        Table_Produk.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        Table_Produk.setForeground(new java.awt.Color(255, 255, 255));
        Table_Produk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id produk", "Nama produk", "Stock produk", "Harga jual", "Harga Beli"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        Table_Produk.setGridColor(new java.awt.Color(102, 102, 102));
        Table_Produk.setShowGrid(true);
        Table_Produk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table_ProdukMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Table_Produk);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 530, 1070, 200));

        lbl_tanggal.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        lbl_tanggal.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(lbl_tanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 40, 300, 40));

        TextField_id_produk.setBackground(new java.awt.Color(0,0,0,0));
        TextField_id_produk.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_id_produk.setForeground(new java.awt.Color(0, 0, 0));
        TextField_id_produk.setBorder(null);
        getContentPane().add(TextField_id_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 130, 190, 30));
        getContentPane().add(jLabel2_barcode, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 170, 340, 110));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Halaman_produk.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1454, 877));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Button_keluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_keluarActionPerformed
        halaman_login halaman9 = new halaman_login();
        halaman9.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_keluarActionPerformed

    private void Button_pengaturanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_pengaturanActionPerformed
        halaman_pengaturan halaman8 = new halaman_pengaturan();
        halaman8.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_pengaturanActionPerformed

    private void Button_memberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_memberActionPerformed
        halaman_member halaman7 = new halaman_member();
        halaman7.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_memberActionPerformed

    private void Button_laporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_laporanActionPerformed
        halaman_laporan halaman6 = new halaman_laporan();
        halaman6.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_laporanActionPerformed

    private void Button_supplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_supplierActionPerformed
        halaman_supplier halaman5 = new halaman_supplier();
        halaman5.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_supplierActionPerformed

    private void Button_transaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_transaksiActionPerformed
        halaman_transaksi halaman3 = new halaman_transaksi();
        halaman3.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_transaksiActionPerformed

    private void Button_produkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_produkActionPerformed
        halaman_produk halaman10 = new halaman_produk();
        halaman10.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_produkActionPerformed

    private void Button_berandaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_berandaActionPerformed
        halaman_dashboard halaman4 = new halaman_dashboard();
        halaman4.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_berandaActionPerformed

    private void TextField_harga_jualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextField_harga_jualActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextField_harga_jualActionPerformed

    private void Button_editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_editActionPerformed
        try {
            String id_produk = this.TextField_id_produk.getText();
            String nama_produk = this.TextField_nama_produk.getText();
            int stock_produk = Integer.parseInt(this.TextField_stock_produk.getText());
            int harga_jual_per_barang = Integer.parseInt(this.TextField_harga_jual.getText());
            int harga_beli_per_barang = Integer.parseInt(this.TextField_harga_beli.getText());

            // Buat PreparedStatement untuk UPDATE
            String sql = "UPDATE produk SET nama_produk = ?, stock_produk = ?, harga_jual_per_barang = ?, harga_beli_per_barang = ? WHERE id_produk = ?";

            Connection conn = Koneksi_database.configDB();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            // Mengatur nilai parameter pada PreparedStatement
            pstmt.setString(1, nama_produk);
            pstmt.setInt(2, stock_produk);
            pstmt.setInt(3, harga_jual_per_barang);
            pstmt.setInt(4, harga_beli_per_barang);
            pstmt.setString(5, id_produk);

            // Jalankan perintah UPDATE
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                this.showData(id_produk);  // Memperbarui tampilan dengan data yang sudah diupdate
                this.tabelProduk();  // Memperbarui tampilan tabel produk
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data.");
            }

            // Membersihkan input setelah operasi selesai
            this.TextField_id_produk.setText("");
            this.TextField_nama_produk.setText("");
            this.TextField_stock_produk.setText("");
            this.TextField_harga_jual.setText("");
            this.TextField_harga_beli.setText("");

        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage());
        }
    }//GEN-LAST:event_Button_editActionPerformed

    private void Button_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_tambahActionPerformed

        String id_produk = this.TextField_id_produk.getText(),
                nama_produk = this.TextField_nama_produk.getText(),
                stock_produk = this.TextField_stock_produk.getText(),
                harga_jual_per_barang = this.TextField_harga_jual.getText(),
                harga_beli_per_barang = this.TextField_harga_beli.getText();

        try {
            String sql = "INSERT INTO produk VALUES (?, ?, ?, ?, ?)";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id_produk);
            pst.setString(2, nama_produk);
            pst.setString(3, stock_produk);
            pst.setString(4, harga_jual_per_barang);
            pst.setString(5, harga_beli_per_barang);

            // eksekusi query
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error : " + ex.getMessage());
        }
        this.TextField_id_produk.setText("");
        this.TextField_nama_produk.setText("");
        this.TextField_stock_produk.setText("");
        this.TextField_harga_jual.setText("");
        this.TextField_harga_beli.setText("");
        this.tabelProduk();
    }//GEN-LAST:event_Button_tambahActionPerformed

    private void Button_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_hapusActionPerformed
        int status;
        status = JOptionPane.showConfirmDialog(this, "Apakah anda yakin ingin menghapus data?", "Confirm", JOptionPane.YES_OPTION, JOptionPane.QUESTION_MESSAGE);
        switch (status) {
            case JOptionPane.YES_OPTION: 
            try {
                String idP = this.TextField_id_produk.getText(),
                        sql = "DELETE FROM produk WHERE id_produk = '" + idP + "'";

                Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
                Statement stat = conn.createStatement();
                // mengecek apakah data pembeli berhasil terhapus atau tidak
                if (stat.executeUpdate(sql) > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    // mengupdate tabel
                    //                this.showData(idK);
                    this.tabelProduk();
                } else {
                    JOptionPane.showMessageDialog(this, "Data gagal dihapus!");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
            this.TextField_id_produk.setText("");
            this.TextField_nama_produk.setText("");
            this.TextField_stock_produk.setText("");
            this.TextField_harga_jual.setText("");
            this.TextField_harga_beli.setText("");
            this.tabelProduk();
            break;
        }
    }//GEN-LAST:event_Button_hapusActionPerformed

    private void Button_sortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_sortActionPerformed
        urutkanStokProduk();
    }//GEN-LAST:event_Button_sortActionPerformed

    private void Button_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_cariActionPerformed
        String kataKunci = TextField_cari.getText();
        cariData(kataKunci);
    }//GEN-LAST:event_Button_cariActionPerformed

    private void TextField_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextField_cariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextField_cariActionPerformed

    private void Table_ProdukMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_ProdukMouseClicked
        this.showData(this.Table_Produk.getValueAt(this.Table_Produk.getSelectedRow(), 0).toString());
        System.out.println(this.Table_Produk.getValueAt(this.Table_Produk.getSelectedRow(), 0).toString());
    }//GEN-LAST:event_Table_ProdukMouseClicked

    private void jButton1_generateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1_generateActionPerformed
        String id = TextField_id_produk.getText().trim();
        if (id.equals("")) {
            return;
        }

        JBarcodeBean barcodeBean = new JBarcodeBean();
        //barcodeBean.setCodeType(getCodeType(jComboBox1_barcode.getSelectedItem().toString()));
        barcodeBean.setCodeType(new Ean13());
        barcodeBean.setCode(id);

        int barcodeWidth = 200;
        int barcodeHeight = 100;
        image = barcodeBean.draw(new BufferedImage(barcodeWidth, barcodeHeight, BufferedImage.TYPE_INT_BGR));

        ImageIcon iconBarcode = new ImageIcon(new ImageIcon(image).getImage().getScaledInstance(jLabel2_barcode.getWidth(), jLabel2_barcode.getHeight(), 0));
        jLabel2_barcode.setIcon(iconBarcode);
    }//GEN-LAST:event_jButton1_generateActionPerformed

    private void jButton2_exportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2_exportActionPerformed
        exportBarcode(image);
    }//GEN-LAST:event_jButton2_exportActionPerformed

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
            java.util.logging.Logger.getLogger(halaman_produk.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(halaman_produk.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(halaman_produk.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(halaman_produk.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new halaman_produk().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_beranda;
    private javax.swing.JButton Button_cari;
    private javax.swing.JButton Button_edit;
    private javax.swing.JButton Button_hapus;
    private javax.swing.JButton Button_keluar;
    private javax.swing.JButton Button_laporan;
    private javax.swing.JButton Button_member;
    private javax.swing.JButton Button_pengaturan;
    private javax.swing.JButton Button_produk;
    private javax.swing.JButton Button_sort;
    private javax.swing.JButton Button_supplier;
    private javax.swing.JButton Button_tambah;
    private javax.swing.JButton Button_transaksi;
    private javax.swing.JTable Table_Produk;
    private javax.swing.JTextField TextField_cari;
    private javax.swing.JTextField TextField_harga_beli;
    private javax.swing.JTextField TextField_harga_jual;
    private javax.swing.JTextField TextField_id_produk;
    private javax.swing.JTextField TextField_nama_produk;
    private javax.swing.JTextField TextField_stock_produk;
    private javax.swing.JButton jButton1_generate;
    private javax.swing.JButton jButton2_export;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2_barcode;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_tanggal;
    // End of variables declaration//GEN-END:variables
}
