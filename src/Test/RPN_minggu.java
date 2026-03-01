package Test;

import BarChart.Util;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;


public class RPN_minggu extends javax.swing.JFrame {

    public RPN_minggu() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_HORIZ);
        setVisible(true);
        setResizable(false);
        tanggal();
    }

    public void tanggal(){
    long millis = System.currentTimeMillis();
        Date date = new java.sql.Date(millis);
        System.out.println(date);
        String tgl = date.toString();
        
        Calendar c = java.util.Calendar.getInstance();
        int tanggal = c.get(Calendar.DAY_OF_MONTH),
            bulan = c.get(Calendar.MONTH),
            tahun = c.get(Calendar.YEAR);
        
        String txt = getNamaHari(c.get(Calendar.DAY_OF_WEEK)) + ", " +
                tanggal + " " + getNamaBulan(bulan) + " "  + tahun;
        
    }
    private Calendar kalender = Calendar.getInstance();
    
    public String getNamaHari(int dayOfWeek){
        switch(kalender.get(Calendar.DAY_OF_WEEK)){
            case Calendar.SUNDAY: return "Minggu";
            case Calendar.MONDAY: return "Senin";
            case Calendar.TUESDAY: return "Selasa";
            case Calendar.WEDNESDAY: return "Rabu";
            case Calendar.THURSDAY: return "Kamis";
            case Calendar.FRIDAY: return "Jumat";
            case Calendar.SATURDAY: return "Sabtu";
            default: return "null";
        }
    }
    
    public String getNamaBulan(int bulan){
        switch(bulan){
            case Calendar.JANUARY: return "Januari";
            case Calendar.FEBRUARY: return "Februari";
            case Calendar.MARCH: return "Maret";
            case Calendar.APRIL: return "April";
            case Calendar.MAY: return "Mei";
            case Calendar.JUNE: return "Juni";
            case Calendar.JULY: return "Juli";
            case Calendar.AUGUST: return "Agustus";
            case Calendar.SEPTEMBER: return "September";
            case Calendar.OCTOBER: return "Oktober";
            case Calendar.NOVEMBER: return "November";
            case Calendar.DECEMBER: return "Desember";
            default: return "null";
        }
    }
    
    public void HeaderColumn() {
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();

        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        Table_tr_beli.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
        Table_tr_beli.getColumnModel().getColumn(5).setCellRenderer(rightRenderer);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        ((DefaultTableCellRenderer) Table_tr_beli.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        JTableHeader thead = Table_tr_beli.getTableHeader();
        thead.setForeground(Color.BLACK);
        thead.setFont(new Font("Verdana", Font.BOLD, 12));

        TableColumn column;
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(0);
        column.setPreferredWidth(120);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(1);
        column.setPreferredWidth(100);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(2);
        column.setPreferredWidth(100);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(3);
        column.setPreferredWidth(220);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(4);
        column.setPreferredWidth(92);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(5);
        column.setPreferredWidth(120);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(6);
        column.setPreferredWidth(150);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(7);
        column.setPreferredWidth(120);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(8);
        column.setPreferredWidth(100);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(9);
        column.setPreferredWidth(180);
        Table_tr_beli.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_beli.getColumnModel().getColumn(10);
        column.setPreferredWidth(110);
    }
    
    
    
    
    
    
    
    
//    public void cariData(String kataKunci) {
//        DefaultTableModel model = (DefaultTableModel) Table_tr_beli.getModel();
//        int rowCount = model.getRowCount();
//        boolean ditemukan = false;
//
//        for (int i = 0; i < rowCount; i++) {
//            String idTransaksi = model.getValueAt(i, 0).toString();
//            String idPengguna = model.getValueAt(i, 1).toString();
//            String idSupplier = model.getValueAt(i, 3).toString();
//            String idProduk = model.getValueAt(i, 2).toString();
//            String namaProduk = model.getValueAt(i, 4).toString();
//            String jumlah = model.getValueAt(i, 5).toString();
//            String hargaSatuan = model.getValueAt(i, 6).toString();
//            String tanggal = model.getValueAt(i, 7).toString();
//
//            // Cek apakah ada data yang cocok dengan kata kunci
//            if (idTransaksi.contains(kataKunci) ||
//                idPengguna.contains(kataKunci) ||
//                idSupplier.contains(kataKunci) ||
//                idProduk.contains(kataKunci) ||
//                namaProduk.contains(kataKunci) ||
//                jumlah.contains(kataKunci) ||
//                hargaSatuan.contains(kataKunci) ||
//                tanggal.contains(kataKunci)) {
//
//                // Jika cocok, tampilkan baris tersebut
//                Table_tr_beli.setRowSelectionInterval(i, i);
//                ditemukan = true;
//                break;
//            }
//        }
//
//        if (!ditemukan) {
//            JOptionPane.showMessageDialog(null, "Data tidak ditemukan");
//        }
//    }
    
    public void RubahKeExcel(javax.swing.JTable table, File file) {
        try {
            DefaultTableModel Model_Data = (DefaultTableModel) table.getModel();
            FileWriter ObjWriter = new FileWriter(file);
            for (int i = 0; i < Model_Data.getColumnCount(); i++) {
                ObjWriter.write(Model_Data.getColumnName(i) + "\t");
            }

            ObjWriter.write("\n");

            for (int i = 0; i < Model_Data.getRowCount(); i++) {
                for (int j = 0; j < Model_Data.getColumnCount(); j++) {
                    ObjWriter.write(Model_Data.getValueAt(i, j).toString() + "\t");
                }
                ObjWriter.write("\n");
            }

            ObjWriter.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
    public void total() {
        String tampilan = "yyyy-MM-dd";
        SimpleDateFormat fm = new SimpleDateFormat(tampilan);
        String tgl1 = String.valueOf(fm.format(txt_tgl1.getDate()));
        String tgl2 = String.valueOf(fm.format(txt_tgl2.getDate()));
        
        try {
            String sql = "SELECT SUM(total_harga_beli) as total FROM detail_tr_beli dtj "
                    + "JOIN tr_beli tj ON dtj.id_tr_beli = tj.id_tr_beli "
                    + "WHERE tanggal_tr_beli BETWEEN '"+tgl1+"' AND '"+tgl2+"'";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();   
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                if( rs.getString("total") == null){
                    this.Label_pengeluaran.setText(Util.convertToRupiah(0));
                } else {
                   this.Label_pengeluaran.setText(Util.convertToRupiah(Integer.parseInt(rs.getString("total")))); 
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah" + e);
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

        Button_hari = new javax.swing.JButton();
        Button_minggu = new javax.swing.JButton();
        Button_bulan = new javax.swing.JButton();
        Button_export_to_exel = new javax.swing.JButton();
        Button_kembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_tr_beli = new javax.swing.JTable();
        Label_transaksi = new javax.swing.JLabel();
        Label_pengeluaran = new javax.swing.JLabel();
        txt_tgl1 = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        txt_tgl2 = new com.toedter.calendar.JDateChooser();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Button_hari.setBackground(new java.awt.Color(0,0,0,0));
        Button_hari.setBorder(null);
        Button_hari.setBorderPainted(false);
        Button_hari.setContentAreaFilled(false);
        Button_hari.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_hari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_hariActionPerformed(evt);
            }
        });
        getContentPane().add(Button_hari, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 90, 60));

        Button_minggu.setBackground(new java.awt.Color(0,0,0,0));
        Button_minggu.setBorder(null);
        Button_minggu.setBorderPainted(false);
        Button_minggu.setContentAreaFilled(false);
        Button_minggu.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_minggu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_mingguActionPerformed(evt);
            }
        });
        getContentPane().add(Button_minggu, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 180, 170, 60));

        Button_bulan.setBackground(new java.awt.Color(0,0,0,0));
        Button_bulan.setBorder(null);
        Button_bulan.setBorderPainted(false);
        Button_bulan.setContentAreaFilled(false);
        Button_bulan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_bulan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_bulanActionPerformed(evt);
            }
        });
        getContentPane().add(Button_bulan, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 180, 130, 60));

        Button_export_to_exel.setBackground(new java.awt.Color(0,0,0,0));
        Button_export_to_exel.setBorder(null);
        Button_export_to_exel.setBorderPainted(false);
        Button_export_to_exel.setContentAreaFilled(false);
        Button_export_to_exel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_export_to_exel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_export_to_exelActionPerformed(evt);
            }
        });
        getContentPane().add(Button_export_to_exel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 710, 240, 50));

        Button_kembali.setBackground(new java.awt.Color(0,0,0,0));
        Button_kembali.setBorder(null);
        Button_kembali.setBorderPainted(false);
        Button_kembali.setContentAreaFilled(false);
        Button_kembali.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_kembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_kembaliActionPerformed(evt);
            }
        });
        getContentPane().add(Button_kembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 710, 50, 50));

        Table_tr_beli.setBackground(new java.awt.Color(0, 0, 0));
        Table_tr_beli.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        Table_tr_beli.setForeground(new java.awt.Color(255, 255, 255));
        Table_tr_beli.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Id Transaksi", "Id Pengguna", "Id Supplier", "Id Produk", "Nama Produk", "Jumlah", "Harga Satuan"
            }
        ));
        jScrollPane1.setViewportView(Table_tr_beli);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 1230, 400));

        Label_transaksi.setBackground(new java.awt.Color(0,0,0,0));
        Label_transaksi.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_transaksi, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 720, 150, 30));

        Label_pengeluaran.setBackground(new java.awt.Color(0,0,0,0));
        Label_pengeluaran.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_pengeluaran, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 720, 150, 30));
        getContentPane().add(txt_tgl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 190, 150, 40));

        jLabel2.setFont(new java.awt.Font("sansserif", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("-");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 180, 30, -1));
        getContentPane().add(txt_tgl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 190, 150, 40));

        jButton1.setBackground(new java.awt.Color(0,0,0,1));
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1300, 190, 40, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/RPN_minggu.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1440, -1));

        setSize(new java.awt.Dimension(1454, 844));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Button_hariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_hariActionPerformed
        RPN_hari halaman1 = new RPN_hari();
        halaman1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_hariActionPerformed

    private void Button_mingguActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_mingguActionPerformed
        RPN_minggu halaman2 = new RPN_minggu();
        halaman2.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_mingguActionPerformed

    private void Button_bulanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_bulanActionPerformed
        RPN_bulan halaman3 = new RPN_bulan();
        halaman3.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_bulanActionPerformed

    private void Button_kembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_kembaliActionPerformed
        halaman_laporan halaman2 = new halaman_laporan();
        halaman2.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_kembaliActionPerformed

    private void Button_export_to_exelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_export_to_exelActionPerformed
        JFileChooser path = new JFileChooser();
        path.showOpenDialog(this);
        String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        try {
            File f = path.getSelectedFile();
            String location = f.getAbsolutePath();
            String filename = location + "_" + date + ".xls";
            JOptionPane.showMessageDialog(null, filename);
            File fp = new File(filename);

            RubahKeExcel(Table_tr_beli, fp);

            JOptionPane.showMessageDialog(null, "DATA BERHASIL DI EXPORT");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "GAGAL EXPORT");
        }
    }//GEN-LAST:event_Button_export_to_exelActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String tampilan = "yyyy-MM-dd";
        SimpleDateFormat fm = new SimpleDateFormat(tampilan);
        String tgl1 = String.valueOf(fm.format(txt_tgl1.getDate()));
        String tgl2 = String.valueOf(fm.format(txt_tgl2.getDate()));

        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("id_detail_tr_beli");
        tbl.addColumn("id_tr_beli");
        tbl.addColumn("id_produk");
        tbl.addColumn("nama_produk");
        tbl.addColumn("jumlah");
        tbl.addColumn("total_harga_beli");
        tbl.addColumn("id_pengguna");
        tbl.addColumn("nama_pengguna");
        tbl.addColumn("id_supplier");
        tbl.addColumn("nama_supplier");
        tbl.addColumn("tanggal_tr_beli");
        Table_tr_beli.setModel(tbl);
        try {
            String sql = "SELECT dtb.id_detail_tr_beli, dtb.id_tr_beli, dtb.id_produk, p.nama_produk, dtb.jumlah, dtb.total_harga_beli, tb.id_pengguna, tb.id_supplier, tb.tanggal_tr_beli, pg.nama_pengguna, s.nama_supplier " +
             "FROM detail_tr_beli dtb " +
             "INNER JOIN tr_beli tb ON dtb.id_tr_beli = tb.id_tr_beli " +
             "INNER JOIN produk p ON dtb.id_produk = p.id_produk " +
             "INNER JOIN pengguna pg ON tb.id_pengguna = pg.id_pengguna " +
             "INNER JOIN supplier s ON tb.id_supplier = s.id_supplier " +
             "WHERE tb.tanggal_tr_beli BETWEEN '"+ tgl1 +"' AND '"+ tgl2 +"'";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            java.sql.Statement stm = conn.createStatement();
            java.sql.ResultSet res = stm.executeQuery(sql);
            while (res.next()) {
                tbl.addRow(new Object[]{
                    res.getString("id_detail_tr_beli"),
                    res.getString("id_tr_beli"),
                    res.getString("id_produk"),
                    res.getString("nama_produk"),
                    res.getString("jumlah"),
                    Util.convertToRupiah(Integer.parseInt(res.getString("total_harga_beli"))),
                    res.getString("id_pengguna"),
                    res.getString("nama_pengguna"),
                    res.getString("id_supplier"),
                    res.getString("nama_supplier"),
                    res.getString("tanggal_tr_beli")
                });
                Table_tr_beli.setModel(tbl);
                total();
                HeaderColumn();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah btn_cari" + e);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(RPN_minggu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RPN_minggu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RPN_minggu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RPN_minggu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RPN_minggu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_bulan;
    private javax.swing.JButton Button_export_to_exel;
    private javax.swing.JButton Button_hari;
    private javax.swing.JButton Button_kembali;
    private javax.swing.JButton Button_minggu;
    private javax.swing.JLabel Label_pengeluaran;
    private javax.swing.JLabel Label_transaksi;
    private javax.swing.JTable Table_tr_beli;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser txt_tgl1;
    private com.toedter.calendar.JDateChooser txt_tgl2;
    // End of variables declaration//GEN-END:variables
}
