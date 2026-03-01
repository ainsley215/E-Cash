package Test;

import BarChart.Util;
import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Calendar;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;


public class halaman_dashboard extends javax.swing.JFrame {

    
    public halaman_dashboard() {
        initComponents();
        Label_nama.setText(halaman_login.nama_pengguna);
        BarChart();
        tanggal();
        PendapatanBulanan();
        PendapatanHarian();
    }
    
    public void BarChart() {
        long millis = System.currentTimeMillis();
        Date date = new Date(millis);
        System.out.println(date);
        String tgl = date.toString();
        try {
//            String sql = "SELECT MONTH(tanggal) AS bulan, YEAR(tanggal) AS tahun FROM transaksi_jual "
//                    + "WHERE DATE(tanggal) = '" + tgl + "'";
            String sql = "SELECT DATE_FORMAT(NOW(), '%c') AS Bulan, DATE_FORMAT(NOW(), '%Y') AS Tahun;";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                new BarChart.BarChartPendapatan().showBarChart(Panel_chart, "PENDAPATAN BULAN INI", 
                        rs.getInt("bulan"), rs.getInt("tahun"));
                
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "SALAH " + e);
        }
    }
    

  
    public void PendapatanBulanan() {
        long millis = System.currentTimeMillis();
        Date date = new Date(millis);
        String tgl = date.toString();

        try {
            String sql = "SELECT SUM(total_harga) AS total FROM tr_jual WHERE month(tanggal) = "
                    + "'" + tgl.substring(5, 7) + "' ";
                        System.out.println("SQl Pendapatan Bulanan: "+sql);

            Connection conn = Koneksi.Koneksi_database.configDB();
            Statement st = conn.createStatement();
            ResultSet res = st.executeQuery(sql);
            if (res.next()) {
                if (res.getString("total") == null) {
                    this.Label_PM_bulan_ini.setText(Util.convertToRupiah(0));
                } else {
                    this.Label_PM_bulan_ini.setText(Util.convertToRupiah(Integer.parseInt(res.getString("total"))));
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "SALAH " + e);
        }
    }
    public void PendapatanHarian() {
        long millis = System.currentTimeMillis();
        Date date = new java.sql.Date(millis);
        String tgl = date.toString();
        try {
//            String sql = "SELECT SUM(total_harga) AS total FROM tr_jual WHERE DATE(tanggal) = '" + tgl + "'";
String sql = "SELECT SUM(total) AS total FROM tr_beli WHERE month(tanggal_tr_beli) = "
                    + "'" + tgl.substring(5, 7) + "' ";
            Connection conn = Koneksi.Koneksi_database.configDB();
                        System.out.println("SQl Pendapatan harGetConnectionian : "+sql);
            
            Statement st = conn.createStatement();
            ResultSet res = st.executeQuery(sql);
            if (res.next()) {
                if (res.getString("total") == null) {
                    this.Label_PN_hari_ini.setText(Util.convertToRupiah(0));
                } else {
                    this.Label_PN_hari_ini.setText(Util.convertToRupiah(Integer.parseInt(res.getString("total"))));
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "SALAH " + e);
        }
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
        
        String txt = getNamaBulan(bulan) + " "  + tahun;
        
        this.Label_tanggal.setText(txt);
    }
     private Calendar kalender = Calendar.getInstance();
    
    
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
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
        Label_tanggal = new javax.swing.JLabel();
        Label_nama = new javax.swing.JLabel();
        Panel_chart = new javax.swing.JPanel();
        Label_PN_hari_ini = new javax.swing.JLabel();
        Label_PM_bulan_ini = new javax.swing.JLabel();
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
        getContentPane().add(Button_pengaturan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 540, 230, 60));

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
        getContentPane().add(Button_member, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 230, 60));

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
        getContentPane().add(Button_laporan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 230, 60));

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
        getContentPane().add(Button_supplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, 230, 60));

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
        getContentPane().add(Button_beranda, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 230, 60));

        Label_tanggal.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_tanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 120, 350, 30));

        Label_nama.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_nama, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 70, 350, 30));

        Panel_chart.setBackground(new java.awt.Color(0, 0, 0));
        Panel_chart.setOpaque(false);
        Panel_chart.setLayout(new java.awt.BorderLayout());
        getContentPane().add(Panel_chart, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 150, 1040, 520));
        Panel_chart.getAccessibleContext().setAccessibleName("");

        Label_PN_hari_ini.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_PN_hari_ini, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 680, 250, 30));

        Label_PM_bulan_ini.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_PM_bulan_ini, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 680, 260, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Halaman_dashboard.png"))); // NOI18N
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
            java.util.logging.Logger.getLogger(halaman_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(halaman_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(halaman_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(halaman_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new halaman_dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_beranda;
    private javax.swing.JButton Button_keluar;
    private javax.swing.JButton Button_laporan;
    private javax.swing.JButton Button_member;
    private javax.swing.JButton Button_pengaturan;
    private javax.swing.JButton Button_produk;
    private javax.swing.JButton Button_supplier;
    private javax.swing.JButton Button_transaksi;
    private javax.swing.JLabel Label_PM_bulan_ini;
    private javax.swing.JLabel Label_PN_hari_ini;
    private javax.swing.JLabel Label_nama;
    private javax.swing.JLabel Label_tanggal;
    private javax.swing.JPanel Panel_chart;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
