package Test;

import static Koneksi.Koneksi_database.configDB;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;


public class transaksi_penjualan extends javax.swing.JFrame {

    public transaksi_penjualan(String transaksi_penjualan) {
        initComponents();
        ImageIcon img = new ImageIcon("src/Image/Modern Initial E Logo 2.png");
        this.setIconImage(img.getImage());
        jTextField_IdPro.setText(transaksi_penjualan);
        getId();
        jLabel_IdPnguna1.setText(halaman_login.idpengguna());
        tanggalSaatIni();
        TabelFormat();
        jTextField_IdPro.requestFocus();
        this.jLabel_StlDskn.setText("0");
        this.jTextField_IdM.setText(null);
        this.jLabel_StlDskn.setText("0");

    }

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
        TabelTr.getTableHeader().setBackground(new java.awt.Color(102, 153, 255));
        TabelTr.getTableHeader().setForeground(java.awt.Color.BLACK);
        TabelTr.getTableHeader().setPreferredSize(new Dimension(20, 35));
        TabelTr.setModel(model);
        lebar_tabelbarang();
        jTextField_IdPro.requestFocus();

    }

    public void totalBiaya() {
        int jumlahBaris = TabelTr.getRowCount();
        int totalBiaya = 0;
        int jumlahBarang, hargaBarang;
        for (int i = 0; i < jumlahBaris; i++) {
            jumlahBarang = Integer.parseInt(TabelTr.getValueAt(i, 4).toString());
            hargaBarang = Integer.parseInt(TabelTr.getValueAt(i, 3).toString());
            totalBiaya = totalBiaya + (jumlahBarang * hargaBarang);
        }

        String idr1 = Koneksi.Rupiah.convertToRupiah(Integer.parseInt(String.valueOf(totalBiaya)));
        jLabel_TotlBlnj.setText(idr1);

        System.out.println("TOTAL HARGAAAA = " + totalBiaya);
        this.totalhargadiambil = totalBiaya;
        totalhargabrg.setText("" + totalBiaya);
        totalhargabrg.setVisible(false);
    }
    public int hargadiskonnya;
    public int totalhargadiambil;
    

    public void loadData() {

       // String produk = jTextField_IdPro.getText();
        int totalBrgDb = 0;
        int jmlBrg = 0;
        int jmlBrg2 = Integer.parseInt(jTextField_Jml.getText());

        String sql = "SELECT * FROM produk WHERE id_produk ='" + jTextField_IdPro.getText() + "'";

        for (int i = 0; i < model.getRowCount(); i++) {
            if (jTextField_IdPro.getText().equals(String.valueOf(TabelTr.getValueAt(i, 1)))) {
                jmlBrg += Integer.parseInt(String.valueOf(TabelTr.getValueAt(i, 4)));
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
//      System.out.println("Stok = "+totalBrgDb);
        System.out.println(totalBrgDb);
        System.out.println(jmlTotal);
        if (totalBrgDb == 0) {
            JOptionPane.showMessageDialog(null, "Produk tidak tersedia!");
            System.out.println("TOTAL BARANG DI TABEL" + totalBrgDb);

        } else if (jTextField_Jml.getText().equals("0")) {
            JOptionPane.showMessageDialog(null, "Jumlah beli tidak boleh nol!");
        } else if (totalBrgDb < jmlTotal) {
            JOptionPane.showMessageDialog(null, "Stok produk tidak mencukupi!");

        } else {

            String IdPro = jTextField_IdPro.getText();
            boolean duplikasi = true;
            if (TabelTr.getRowCount() >= 1 ) {

                for (int i = 0; i < model.getRowCount(); i++) {

                    String kode = (String) model.getValueAt(i, 1);

                    if (kode.equalsIgnoreCase(IdPro)) {
                        System.out.println("KODE PRODUK = " + kode);
                        System.out.println("DUPLIKASI = " + duplikasi);

                        duplikasi = false;
                        // Modify the quantity of the last row
                        int oldQuantity = Integer.parseInt((String) model.getValueAt(i, 4));

                        int newQuantity = oldQuantity + Integer.parseInt(jTextField_Jml.getText());
                        // int hargaBaru = harga + Integer.parseInt(hargaBarang);
                        model.setValueAt(Integer.toString(newQuantity), i, 4);
                        String total = Integer.toString(newQuantity * Integer.parseInt(label_HrgaStan.getText()));
                        model.setValueAt(total, i, 5);
                    }

                }
            }//batas
            String namadanvarian = jLabel_NmPro1.getText() + " " + lbl_harga_jual_per_barang.getText() + " " + lbl_harga_beli_per_barang.getText();
            int hargafix;
            String totalhargatext = jLabel_TotlBlnj.getText();
            String totalhargaclean = totalhargatext.replaceAll("\\D+", "");
            int totalhargaint = Integer.parseInt(totalhargaclean);

            if (jLabel_StlDskn.getText().equals("0")) {
                hargafix = Integer.valueOf(totalhargaint);
            } else {
                hargafix = Integer.valueOf(jLabel_StlDskn.getText());
            }
            if (duplikasi) {
                System.out.println("HARGA FIX = " + hargafix);
                model.addRow(new Object[]{
                    jLabel_IdTrJual1.getText(),
                    jTextField_IdPro.getText(),
                    namadanvarian,
                    label_HrgaStan.getText(),
                    jTextField_Jml.getText(),
                    hargafix//ada di codingan lain untuk cara resolve nya jika ada error

                });
            }// Tambahkan row baru jika tidak ada duplikasi

            TabelTr.setModel(model);
        }
        jLabel_StlDskn.setText("0");
    }

    public void tambahTransaksi() {
        int jumlah, harga, total;

        jumlah = Integer.valueOf(jTextField_Jml.getText());
        harga = Integer.valueOf(label_HrgaStan.getText());
        total = jumlah * harga;

        jLabel_TotlBlnj.setText(String.valueOf(total));

        loadData();

        totalJumlah();
        totalBiaya();

        clear2();
        jTextField_IdPro.requestFocus();
    }

    private DefaultTableModel model;

    public void utama() {
        jLabel_IdTrJual1.setText("");
        jTextField_IdPro.setText("");
        jLabel_NmPro1.setText("");
        label_HrgaStan.setText("");
        jTextField_Jml.setText("");
        getId();
    }

    public void clear2() {
        jTextField_IdPro.setText("");
        jLabel_NmPro1.setText("");
        label_HrgaStan.setText("");
        jLabel_Stok.setText("");
        jTextField_Jml.setText("");
        jTextField_IdM.setText("");
    }

    public void totalJumlah() {
        int jumlahBaris = TabelTr.getRowCount();
        int hargaBarang = 0;
        int totalJumlah = 0;
        for (int i = 0; i < jumlahBaris; i++) {
            hargaBarang = Integer.parseInt(TabelTr.getValueAt(i, 4).toString());
            totalJumlah = totalJumlah + hargaBarang;//dapatkan harga barang
        }
        System.out.println("Barang yang dibeli = " + totalJumlah);
        System.out.println("harga barang = " + hargaBarang);
        totalbarang.setText("" + totalJumlah);
        totalbarang.setVisible(false);
    }

    public void kosong() {
        DefaultTableModel model = (DefaultTableModel) TabelTr.getModel();

        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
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

                Date date = new Date();
                SimpleDateFormat s = new SimpleDateFormat("yyyy/MM/dd");

                jLabel_TglTr.setText(s.format(date) + " " + jam + ":" + menit + ":" + detik + "");
            }
        };
        new Timer(1000, taskPerformer).start();

    }

    private void lebar_tabelbarang() {
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();

        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        TabelTr.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);
        TabelTr.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
        TabelTr.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TabelTr.getColumnModel().getColumn(5).setCellRenderer(rightRenderer);
        TabelTr.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        center.setHorizontalAlignment(JLabel.CENTER);
        TabelTr.getColumnModel().getColumn(1).setCellRenderer(center);
        TabelTr.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        ((DefaultTableCellRenderer) TabelTr.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        JTableHeader thead = TabelTr.getTableHeader();
        thead.setBackground(new Color(205, 31, 31));
        thead.setForeground(Color.BLACK);
        thead.setFont(new Font("Tahoma", Font.BOLD, 14));

        TableColumn kolom;
        TabelTr.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
        kolom = TabelTr.getColumnModel().getColumn(0);
        kolom.setPreferredWidth(40);
        kolom = TabelTr.getColumnModel().getColumn(1);
        kolom.setPreferredWidth(130);
        kolom = TabelTr.getColumnModel().getColumn(2);
        kolom.setPreferredWidth(200);
        kolom = TabelTr.getColumnModel().getColumn(3);
        kolom.setPreferredWidth(50);
        kolom = TabelTr.getColumnModel().getColumn(4);
        kolom.setPreferredWidth(50);
        kolom = TabelTr.getColumnModel().getColumn(5);
        kolom.setPreferredWidth(50);

    }

    public void getId() {
//        try {
//            String sql = "SELECT kode_tr_jual FROM transaksi_jual order by kode_tr_jual desc";
//            Connection conn = (Connection) Main.Koneksi.configDB();
//            java.sql.Statement stm = conn.createStatement();
//            java.sql.ResultSet rs = stm.executeQuery(sql);
//
//            if (rs.next()) {
//                String Idno = rs.getString("kode_tr_jual").substring(5);
//                String AN = "" + (Integer.parseInt(Idno) + 1);
//                String Nol = "";
//                if (AN.length() == 1) {
//                    Nol = "00";
//                } else if (AN.length() == 2) {
//                    Nol = "0";
//                } else if (AN.length() == 3) {
//                    Nol = "";
//                }
//                lbl_kodeTJ.setText("TRJ" + Nol + AN);
//            } else {
//                lbl_kodeTJ.setText("TRJ001");
//            }
//        } catch (Exception e) {
//            JOptionPane.showMessageDialog(null, e);
//        }
        try {
            String sql = "SELECT id_tr_jual FROM tr_jual order by id_tr_jual desc";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            java.sql.Statement stm = conn.createStatement();
            java.sql.ResultSet rs = stm.executeQuery(sql);

            if (rs.next()) {
                String idTJ = rs.getString("id_tr_jual").substring(3);
                String AN = "" + (Integer.parseInt(idTJ) + 1);
                String Nol = "";
                if (AN.length() == 1) {
                    Nol = "00";
                } else if (AN.length() == 2) {
                    Nol = "0";
                } else if (AN.length() == 3) {
                    Nol = "";

                }

                jLabel_IdTrJual1.setText("TRJ" + Nol + AN);
            } else {
                jLabel_IdTrJual1.setText("TRJ001");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR getId" + e.getMessage());
        }
    }
    private void IsMember(String kode) {
    try {
        if ("0".equals(kode)) {
            // Handle non-member scenario
            applyDiscountForNonMember();
        } else {
            String sql = "SELECT * FROM konsumen WHERE id_konsumen = ?";
            Connection conn = Koneksi.Koneksi_database.configDB();
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, kode);
            ResultSet res = stm.executeQuery();

            if (res.next()) { // Jika ditemukan konsumen dengan id yang sesuai
                applyDiscountForMember();
            } else {
                JOptionPane.showMessageDialog(this, "Member dengan ID " + kode + " tidak ditemukan.");
                
                this.jTextField_IdM.setText("");
                this.jTextField_IdM.requestFocus();
            }
        }
    } catch (SQLException e) {
        // Tangani kesalahan dengan mencetak pesan kesalahan
        e.printStackTrace();
    }
}

private void applyDiscountForMember() {
    int jumlahBaris = TabelTr.getRowCount();
    int totalBiaya = 0;
    int jumlahBarang, hargaBarang;

    for (int i = 0; i < jumlahBaris; i++) {
        jumlahBarang = Integer.parseInt(TabelTr.getValueAt(i, 4).toString());
        hargaBarang = Integer.parseInt(TabelTr.getValueAt(i, 3).toString());
        totalBiaya += (jumlahBarang * hargaBarang);
    }

    if (totalBiaya > 100000) {
        this.hargadiskonnya = (int) (totalBiaya * 0.05);
    } else if (totalBiaya > 50000) {
        this.hargadiskonnya = (int) (totalBiaya * 0.02);
    } else {
        this.hargadiskonnya = 0;
    }
    jLabel_StlDskn.setText(String.valueOf(totalBiaya - this.hargadiskonnya));
}

private void applyDiscountForNonMember() {
    int jumlahBaris = TabelTr.getRowCount();
    int totalBiaya = 0;
    int jumlahBarang, hargaBarang;

    for (int i = 0; i < jumlahBaris; i++) {
        jumlahBarang = Integer.parseInt(TabelTr.getValueAt(i, 4).toString());
        hargaBarang = Integer.parseInt(TabelTr.getValueAt(i, 3).toString());
        totalBiaya += (jumlahBarang * hargaBarang);
    }

    // Non-members do not get a discount
    this.hargadiskonnya = 0;
    jLabel_StlDskn.setText(String.valueOf(totalBiaya));
}
    

//    private void IsMember(String kode) {
//    try {
//        String sql = "SELECT * FROM konsumen WHERE id_konsumen = ?";
//        Connection conn = Koneksi.Koneksi_database.configDB();
//        PreparedStatement stm = conn.prepareStatement(sql);
//        stm.setString(1, kode);
//        ResultSet res = stm.executeQuery();
//
//        if (res.next()) { // Jika ditemukan konsumen dengan id yang sesuai
//            int jumlahBaris = TabelTr.getRowCount();
//            int totalBiaya = 0;
//            int jumlahBarang, hargaBarang;
//
//            for (int i = 0; i < jumlahBaris; i++) {
//                jumlahBarang = Integer.parseInt(TabelTr.getValueAt(i, 4).toString());
//                hargaBarang = Integer.parseInt(TabelTr.getValueAt(i, 3).toString());
//                totalBiaya += (jumlahBarang * hargaBarang);
//            }
//
//            if (totalBiaya > 100000) {
//                this.hargadiskonnya = (int) (totalBiaya * 0.05);
//            } else if (totalBiaya > 50000) {
//                this.hargadiskonnya = (int) (totalBiaya * 0.02);
//            } else {
//                this.hargadiskonnya = 0;
//            }
//            jLabel_StlDskn.setText(String.valueOf(totalBiaya - this.hargadiskonnya));
//        } else {
//            BukanMember p = new BukanMember(this, true);
//            p.setVisible(true);
//            this.jTextField_IdM.setText("");
//        }
//    } catch (SQLException e) {
//        // Tangani kesalahan dengan mencetak pesan kesalahan
//        e.printStackTrace();
//    }
//}


    public void kembaliannyaa() {
        int hargafix;

        String totalhargatext = jLabel_TotlBlnj.getText();
        String totalhargaclean = totalhargatext.replaceAll("\\D+", "");
        int totalhargaint = Integer.parseInt(totalhargaclean);
        System.out.println("ttl : " + totalhargaint);

        if (jLabel_StlDskn.getText().equals("0")) {
            hargafix = Integer.valueOf(totalhargaint);
        } else {
            hargafix = Integer.valueOf(jLabel_StlDskn.getText());
        }

        int kembaliannya = Integer.valueOf(jTextField_Tunai.getText()) - hargafix;
        String idr1 = Koneksi.Rupiah.convertToRupiah(Integer.parseInt(String.valueOf(kembaliannya)));
        jLabel_Kmblan.setText(idr1);
        String kembaliantext = jLabel_Kmblan.getText();
        if (kembaliantext.contains("-")) {
            jLabel_Kmblan.setText("Rp.0");
        }
    }
  

//    // Metode untuk menghitung total harga
//    private double hitungTotalHarga() {
//        // Implementasikan logika untuk menghitung total harga sesuai dengan kebutuhan aplikasi Anda
//        double totalHarga = 1000.0; // Contoh total harga
//        return totalHarga;
//    }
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
        jScrollPane1 = new javax.swing.JScrollPane();
        TabelTr = new javax.swing.JTable();
        jLabel_TglTr = new javax.swing.JLabel();
        label_HrgaStan = new javax.swing.JLabel();
        jLabel_Kmblan = new javax.swing.JLabel();
        jLabel_NmPro1 = new javax.swing.JLabel();
        jLabel_TotlBlnj = new javax.swing.JLabel();
        jLabel_StlDskn = new javax.swing.JLabel();
        jLabel_IdPnguna1 = new javax.swing.JLabel();
        jLabel_IdTrJual1 = new javax.swing.JLabel();
        jLabel_Stok = new javax.swing.JLabel();
        jTextField_IdM = new javax.swing.JTextField();
        jTextField_Jml = new javax.swing.JTextField();
        jTextField_IdPro = new javax.swing.JTextField();
        jTextField_Tunai = new javax.swing.JTextField();
        btn_Transaksi = new javax.swing.JButton();
        kembali = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TabelTr.setModel(new javax.swing.table.DefaultTableModel(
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
        TabelTr.setGridColor(new java.awt.Color(255, 153, 153));
        TabelTr.setSelectionBackground(new java.awt.Color(255, 153, 153));
        jScrollPane1.setViewportView(TabelTr);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(86, 330, 1000, 220));
        getContentPane().add(jLabel_TglTr, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 280, 160, 40));
        getContentPane().add(label_HrgaStan, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 280, 160, 40));
        getContentPane().add(jLabel_Kmblan, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 630, 160, 40));
        getContentPane().add(jLabel_NmPro1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 280, 160, 40));
        getContentPane().add(jLabel_TotlBlnj, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 630, 160, 30));
        getContentPane().add(jLabel_StlDskn, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 630, 150, 30));
        getContentPane().add(jLabel_IdPnguna1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 150, 160, 40));
        getContentPane().add(jLabel_IdTrJual1, new org.netbeans.lib.awtextra.AbsoluteConstraints(238, 100, 160, 30));
        getContentPane().add(jLabel_Stok, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 280, 50, 40));

        jTextField_IdM.setBackground(new java.awt.Color(0,0,0,0)
        );
        jTextField_IdM.setBorder(null);
        jTextField_IdM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_IdMActionPerformed(evt);
            }
        });
        jTextField_IdM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField_IdMKeyReleased(evt);
            }
        });
        getContentPane().add(jTextField_IdM, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 210, 160, 30));

        jTextField_Jml.setBackground(new java.awt.Color(0,0,0,0)
        );
        jTextField_Jml.setBorder(null);
        jTextField_Jml.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_JmlActionPerformed(evt);
            }
        });
        jTextField_Jml.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField_JmlKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField_JmlKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_JmlKeyTyped(evt);
            }
        });
        getContentPane().add(jTextField_Jml, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 280, 80, 30));

        jTextField_IdPro.setBackground(new java.awt.Color(0,0,0,0));
        jTextField_IdPro.setBorder(null);
        jTextField_IdPro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jTextField_IdProMouseEntered(evt);
            }
        });
        jTextField_IdPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_IdProActionPerformed(evt);
            }
        });
        jTextField_IdPro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField_IdProKeyPressed(evt);
            }
        });
        getContentPane().add(jTextField_IdPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 280, 130, 30));

        jTextField_Tunai.setBackground(new java.awt.Color(0,0,0,0)
        );
        jTextField_Tunai.setBorder(null);
        jTextField_Tunai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_TunaiActionPerformed(evt);
            }
        });
        jTextField_Tunai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField_TunaiKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField_TunaiKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_TunaiKeyTyped(evt);
            }
        });
        getContentPane().add(jTextField_Tunai, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 630, 160, 30));

        btn_Transaksi.setBorder(null);
        btn_Transaksi.setContentAreaFilled(false);
        btn_Transaksi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Transaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_TransaksiActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Transaksi, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 380, 160, 40));

        kembali.setBorder(null);
        kembali.setContentAreaFilled(false);
        kembali.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        kembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kembaliActionPerformed(evt);
            }
        });
        getContentPane().add(kembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 690, 120, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/transaksipenjualanBARUBANGET.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jLabel1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1452, 875));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField_JmlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_JmlActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_JmlActionPerformed

    private void jTextField_IdMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_IdMActionPerformed

    }//GEN-LAST:event_jTextField_IdMActionPerformed

    
    private void jTextField_IdProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_IdProActionPerformed
        String inputId = jTextField_IdPro.getText();
        if (!inputId.isEmpty()) {
        try {
            String sql = "SELECT * FROM produk WHERE id_produk = ?";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, inputId);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                
                jLabel_NmPro1.setText(rs.getString("nama_produk"));
                int stok = rs.getInt("stock_produk");
                jLabel_Stok.setText(String.valueOf(stok));
                int harga_satuan = rs.getInt("harga_jual_per_barang");
                label_HrgaStan.setText(String.valueOf(harga_satuan));
            } else {
                JOptionPane.showMessageDialog(null, "No product found with the given ID");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR jTextField_IdProActionPerformed" + e.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(null, "Please enter a product ID");
    }
    }//GEN-LAST:event_jTextField_IdProActionPerformed

//    private void printNota(Map parameter) throws SQLException {
//        try {
//            String reportPath = "src/Struk/struck.jasper");
//           Map<String, Object> pa
//            Connection connection = configDB(); // Menggunakan metode koneksi database
//            if (connection == null) {
//                throw new SQLException("Failed to establish a database connection.");
//            }
//            JasperPrint jPrint = JasperFillManager.fillReport(jasperReport, parameter, connection);
//            JasperViewer.viewReport(jPrint, false);
//        } catch (JRException ex) {
//            ex.printStackTrace();
//            JOptionPane.showMessageDialog(null, "Jasper Report Error: " + ex.getMessage());
//        }
//    }
    


    private void btn_TransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_TransaksiActionPerformed
            
        String noTransaksi = jLabel_IdTrJual1.getText();
        String kodeM = jTextField_IdM.getText();
        String kodeK = jLabel_IdPnguna1.getText();
        String tanggal = jLabel_TglTr.getText().substring(0, 10);
        String totalbrg = totalbarang.getText();
        String checkBayar = jTextField_Tunai.getText();
        int bayar = 0;
        int bayarpilih;

        String totalhargatext1 = jLabel_TotlBlnj.getText();
        String totalhargaclean1 = totalhargatext1.replaceAll("\\D+", "");
        int totalhargaint1 = Integer.parseInt(totalhargaclean1);

        if (jLabel_StlDskn.getText().equals("") || jLabel_StlDskn.getText().equals("0")) {
            bayarpilih = totalhargaint1;
        } else {
            bayarpilih = Integer.parseInt(jLabel_StlDskn.getText());
        }
        int hargafix1;

        String totalhargatext = jLabel_StlDskn.getText();
        String totalhargaclean = totalhargatext.replaceAll("\\D+", "");
        int totalhargaint = Integer.parseInt(totalhargaclean);
        if (jLabel_StlDskn.getText().equals("0")) {
            hargafix1 = totalhargaint;
        } else {
            hargafix1 = Integer.valueOf(jLabel_StlDskn.getText());
        }

        try {
            String sql = "INSERT INTO `tr_jual`(`id_tr_jual`, `id_pengguna`, `id_konsumen`, `total_item`, `total_harga`, `harga_diskon`, `bayar`, `tanggal`) VALUES "
                    + "('" + noTransaksi + "','" + kodeK + "','" + kodeM + "','" + totalbrg + "','" + totalhargaint1 + "','" + jLabel_StlDskn.getText() + "','" + bayarpilih + "','" + jLabel_TglTr.getText() + "')";
            Connection con = Koneksi.Koneksi_database.configDB();
            PreparedStatement pst = con.prepareStatement(sql);
            System.out.println("QUERY TRANSAKSI = " + sql);
            pst.executeUpdate();
            pst.close();
        } catch (Exception e) {
            System.out.println("Simpan penjualan error: " + e.getMessage());
            e.printStackTrace();
        }

        try {
            Connection c = Koneksi.Koneksi_database.configDB();
            int baris = TabelTr.getRowCount();

            for (int i = 0; i < baris; i++) {
                String sql = "INSERT INTO `detail_tr_jual` (`id_tr_jual`, `id_produk`, `nama_produk`, `jumlah`, `total_harga_jual`) VALUES "//, `harga_jual_per_barang`
                        + "('" + noTransaksi + "','" + TabelTr.getValueAt(i, 1) + "','" + TabelTr.getValueAt(i, 2) + "','" + TabelTr.getValueAt(i, 4) + "','" + TabelTr.getValueAt(i, 5) + "')";
                System.out.println("SQL DETAIL TRANS = " + sql);
                PreparedStatement p = c.prepareStatement(sql);
                p.executeUpdate();
                p.close();
            }
        } catch (Exception e) {
            System.out.println("Simpan penjualan rinci error: " + e.getMessage());
            e.printStackTrace();
        }

        // Menampilkan dialog konfirmasi untuk mencetak nota
        int option = JOptionPane.showOptionDialog(
            null, // Komponen induk dari dialog, null berarti dialog akan berada di tengah layar
            "Cetak Nota?", // Pesan yang akan ditampilkan
            "Pilihan", // Judul dialog
            JOptionPane.YES_NO_OPTION, // Jenis tombol yang akan ditampilkan (YES dan NO)
            JOptionPane.QUESTION_MESSAGE, // Jenis ikon pesan
            null, // Ikon kustom (null berarti menggunakan ikon default)
            new String[]{"Iya", "Tidak"}, // Label untuk tombol opsional
            "Iya" // Pilihan default
        );

        if (option == JOptionPane.YES_OPTION) {
            // Jika pengguna memilih "Iya", cetak nota
            try {
                String reportPath = "/Struck/struck.jasper";// /Struck/struck.jasper
                InputStream reportStream = getClass().getResourceAsStream(reportPath);
                JasperReport jasperReport = (JasperReport) JRLoader.loadObject(reportStream);

                Map<String, Object> parameters = new HashMap<>();
                parameters.put("kode", jLabel_IdTrJual1.getText());
                parameters.put("tunai", jTextField_Tunai.getText());
                parameters.put("kembalian", jLabel_Kmblan.getText());

                Connection connection = Koneksi.Koneksi_database.configDB(); // Menggunakan metode koneksi database
                JasperPrint jPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
                JasperViewer.viewReport(jPrint, false);
                
                DefaultTableModel model = (DefaultTableModel) TabelTr.getModel();
                int row = TabelTr.getSelectedRow();
                model.removeRow(row);
                totalBiaya();
                totalJumlah();
                
                this.jLabel_IdTrJual1.setText("");
                this.jTextField_IdM.setText("");
                this.totalbarang.setText("");
                this.jLabel_TotlBlnj.setText("");
                this.jTextField_IdPro.setText("");
                
                getId();
                tanggalSaatIni();
                
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error SQLException: " + e.getMessage());
            } catch (JRException ex) {
                Logger.getLogger(transaksi_penjualan.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Error JRException: " + ex.getMessage());
            }
            
        } else {
            // Jika pengguna memilih "Tidak" atau menutup dialog
            System.out.println("Pengguna memilih tidak mencetak nota.");
    }
    }//GEN-LAST:event_btn_TransaksiActionPerformed

    private void jTextField_IdProMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField_IdProMouseEntered
       /* String inputId = jTextField_IdPro.getText();
        if (!inputId.isEmpty()) {
        try {
            String sql = "SELECT * FROM produk WHERE id_produk = ?";
            Connection conn = (Connection) Koneksi.Koneksi_database.GetConnection();
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, inputId);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                jLabel_NmPro1.setText(rs.getString("id_produk"));
                int stok = rs.getInt("stok_produk");
                jLabel_Stok.setText(String.valueOf(stok));
                int harga_satuan = rs.getInt("harga_jual_per_barang");
                jLabel_HrgStan1.setText(String.valueOf(harga_satuan));
            } else {
                JOptionPane.showMessageDialog(null, "No product found with the given ID");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR " + e.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(null, "Please enter a product ID");
    }*/
    }//GEN-LAST:event_jTextField_IdProMouseEntered

    private void jTextField_JmlKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_JmlKeyPressed
      if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (jTextField_Jml.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Jumlah belanja tidak boleh kosong.");
            } else {

                tambahTransaksi();
            }
            jTextField_IdPro.requestFocus();
        }
    }//GEN-LAST:event_jTextField_JmlKeyPressed

    private void jTextField_TunaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_TunaiKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String kembaliannyaa = jLabel_Kmblan.getText();
            String noTransaksi = jLabel_IdTrJual1.getText();
            jTextField_IdM.getText();
            String kodeM = jTextField_IdM.getText();
            String kodeK = jLabel_IdPnguna1.getText();
            String tanggal = jLabel_TglTr.getText().toString().substring(0, 10);
            System.out.println("TANGGAL AJA = " + tanggal);
            String totalbrg = totalbarang.getText();
            System.out.println("TOTAL BARANG = " + totalbarang.getText());
            String grandtotal = jLabel_TotlBlnj.getText();
            String checkBayar = jTextField_Tunai.getText();
            int bayar = 0;
            int bayartanparp = Integer.parseInt(jTextField_Tunai.getText());
            int bayarpilih;

            String totalhargatext1 = jLabel_TotlBlnj.getText();
            String totalhargaclean1 = totalhargatext1.replaceAll("\\D+", "");
            int totalhargaint1 = Integer.parseInt(totalhargaclean1);
            System.out.println("tooooo : "+totalhargaint1);

            if (jLabel_StlDskn.getText().equals("") || jLabel_StlDskn.getText().equals("0")) {
                bayarpilih = totalhargaint1;
            } else {
                bayarpilih = Integer.parseInt(jLabel_StlDskn.getText());
            }
            int hargafix1;

            String totalhargatext = jLabel_TotlBlnj.getText();
            String totalhargaclean = totalhargatext.replaceAll("\\D+", "");
            int totalhargaint = Integer.parseInt(totalhargaclean);
            if (jLabel_StlDskn.getText().equals("0")) {
                hargafix1 = Integer.valueOf(totalhargaint);
            } else {
                hargafix1 = Integer.valueOf(jLabel_StlDskn.getText());
            }

            if (checkBayar.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pembayaran harus diisi.");
            } else {
                bayar = Integer.parseInt(jTextField_Tunai.getText().replace(".", "").trim());
            }

            if (bayar < hargafix1) {
                JOptionPane.showMessageDialog(this, "Jumlah pembayaran kurang dari total.");
//            } else if (checkBayar.isEmpty()) {
//                jTextField_Tunai.setText("");
            } else if (checkBayar.isEmpty()) {
                jTextField_Tunai.setText("");
                
            } else {
                
                try {
                    String sql = "INSERT INTO `tr_jual`(`id_tr_jual`, `id_pengguna`, `id_konsumen`, `total_item` , `total_harga`, `harga_diskon`, `bayar`, `tanggal`) VALUES "
                            + "('" + noTransaksi + "','" + kodeK + "','" + kodeM + "','" + totalbrg + "','" + totalhargadiambil + "','" + jLabel_StlDskn.getText() + "','" + bayarpilih + "','" + jLabel_TglTr.getText() + "')";
                    java.sql.Connection con = (Connection) Koneksi.Koneksi_database.configDB();
                    java.sql.PreparedStatement pst = con.prepareStatement(sql);
                    System.out.println("QUERYYY TRANSAKSI = " + sql);
                    System.out.println("HARGA DISKON = " + jLabel_StlDskn.getText());
                    pst.executeUpdate();
                    pst.close();
                } catch (Exception e) {
                    System.out.println("simpan penjualan error " + e.getMessage());
                }

                try {
                    Connection c = (Connection) Koneksi.Koneksi_database.configDB();
                    int baris = TabelTr.getRowCount();

                    for (int i = 0; i < baris; i++) {
                        String sql = "INSERT INTO `detail_tr_jual` (`id_tr_jual`, `id_produk`, `nama_produk`, `jumlah`, `total_harga_jual`) VALUES "
                                + "('" + TabelTr.getValueAt(i, 0) + "','" + TabelTr.getValueAt(i, 1) + "','" + TabelTr.getValueAt(i, 2) + "','" + TabelTr.getValueAt(i, 4) + "','" + TabelTr.getValueAt(i, 5) + "')";
                        System.out.println("SQL DETAIL TRANS = " + sql);
                        PreparedStatement p = c.prepareStatement(sql);
                        p.executeUpdate();
                        p.close();
                    }
                } catch (Exception e) {
                    System.out.println("simpan penjualan rinci error" + e.getMessage());
                }
                  
//                new PopUp.BerhasilTransaksiJual(this, rootPaneCheckingEnabled).setVisible(true);
//                PopUp.BerhasilTransaksiJual.lbl_kembali.setText(kembaliannyaa);
//                            PopUp.BerhasilTransaksiJual.lbl_kode.setText(noTransaksi);
//
//                PopUp.BerhasilTransaksiJual.lbl_kodeK.setText(kodeK);
//                PopUp.BerhasilTransaksiJual.lbl_tgl.setText(tanggal);
//                PopUp.BerhasilTransaksiJual.lbl_tunai.setText(checkBayar);
                
                clear2();
                utama();
                jLabel_IdTrJual1.setText(null);
                getId();
                kosong();

                getId();
                jLabel_IdPnguna1.setText(halaman_login.idpengguna());
                tanggalSaatIni();
                TabelFormat();
                jLabel_StlDskn.setText("0");
                jLabel_Kmblan.setText("Rp.0");
                jLabel_TotlBlnj.setText("Rp.0");
                jLabel_Kmblan.setBackground(java.awt.Color.WHITE);
                jTextField_IdPro.requestFocus();
                jTextField_Tunai.setText(null);

            }
        }
    }//GEN-LAST:event_jTextField_TunaiKeyPressed

    private void jTextField_TunaiKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_TunaiKeyReleased
        if (jTextField_Tunai.getText().equals("") || jTextField_Tunai.getText().equals("0")) {
            jLabel_Kmblan.setText("Rp.0");
        } else {
            kembaliannyaa();
        }
    }//GEN-LAST:event_jTextField_TunaiKeyReleased

    private void jTextField_TunaiKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_TunaiKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();}  
    }//GEN-LAST:event_jTextField_TunaiKeyTyped

    private void jTextField_JmlKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_JmlKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();}
    }//GEN-LAST:event_jTextField_JmlKeyTyped

    private void jTextField_TunaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_TunaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_TunaiActionPerformed

    private void jLabel1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel1AncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel1AncestorAdded

    private void kembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kembaliActionPerformed
         halaman_transaksi halaman12 = new halaman_transaksi();
        halaman12.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_kembaliActionPerformed

    private void jTextField_JmlKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_JmlKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_JmlKeyReleased

    private void jTextField_IdMKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_IdMKeyReleased
     if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            this.IsMember(this.jTextField_IdM.getText());

        }
    }//GEN-LAST:event_jTextField_IdMKeyReleased

    private void jTextField_IdProKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_IdProKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            try {
                String query = "SELECT * FROM produk WHERE id_produk = '" + jTextField_IdPro.getText() + "'";
                Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
                Statement stat = conn.createStatement();
                ResultSet r = stat.executeQuery(query);

                if (r.next()) {
                   
                    this.jLabel_NmPro1.setText(r.getString("nama_produk") + " " + lbl_harga_jual_per_barang.getText() + " " + lbl_harga_beli_per_barang.getText());
                    this.label_HrgaStan.setText(r.getString("harga_jual_per_barang"));
                    this.jLabel_Stok.setText(r.getString("stock_produk"));

                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                System.out.println(ex.getMessage());
            }
            jTextField_Jml.requestFocus();
        }
    }//GEN-LAST:event_jTextField_IdProKeyPressed

    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(transaksi_penjualan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(transaksi_penjualan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(transaksi_penjualan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(transaksi_penjualan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new transaksi_penjualan(null).setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TabelTr;
    private javax.swing.JButton btn_Transaksi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel_IdPnguna1;
    public static javax.swing.JLabel jLabel_IdTrJual1;
    public static javax.swing.JLabel jLabel_Kmblan;
    private javax.swing.JLabel jLabel_NmPro1;
    public static javax.swing.JLabel jLabel_StlDskn;
    private javax.swing.JLabel jLabel_Stok;
    public static javax.swing.JLabel jLabel_TglTr;
    private javax.swing.JLabel jLabel_TotlBlnj;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField_IdM;
    public static javax.swing.JTextField jTextField_IdPro;
    private javax.swing.JTextField jTextField_Jml;
    public static javax.swing.JTextField jTextField_Tunai;
    private javax.swing.JButton kembali;
    private javax.swing.JLabel label_HrgaStan;
    public static javax.swing.JLabel lbl_harga_beli_per_barang;
    public static javax.swing.JLabel lbl_harga_jual_per_barang;
    public static javax.swing.JLabel totalbarang;
    private javax.swing.JLabel totalhargabrg;
    // End of variables declaration//GEN-END:variables
}
