package Test;

import BarChart.Util;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.JFileChooser;



public class RPM_bulan extends javax.swing.JFrame {

    
    public RPM_bulan() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_HORIZ);
        setVisible(true);
        setResizable(false);
        tanggal();
        
    }

    public void total() {
        try {
            String sql = "SELECT SUM(total_harga_jual) as total FROM detail_tr_jual dtj "
                    + "JOIN tr_jual tj ON dtj.id_tr_jual = tj.id_tr_jual "
                    + "WHERE year(tanggal) ='"+ year.getYear() +"'";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                if( rs.getString("total") == null){
                    this.Label_pendapatan.setText(Util.convertToRupiah(0));
                } else {
                   this.Label_pendapatan.setText(Util.convertToRupiah(Integer.parseInt(rs.getString("total")))); 
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah" + e);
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
    private String getBulan(int bulan){
        switch(bulan-1){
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
        Table_tr_jual.getColumnModel().getColumn(2).setCellRenderer(rightRenderer);
        Table_tr_jual.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        ((DefaultTableCellRenderer) Table_tr_jual.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);

        JTableHeader thead = Table_tr_jual.getTableHeader();
        thead.setForeground(Color.BLACK);
        thead.setFont(new Font("Verdana", Font.BOLD, 12));

        TableColumn column;
        Table_tr_jual.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_jual.getColumnModel().getColumn(0);
        column.setPreferredWidth(420);
        Table_tr_jual.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_jual.getColumnModel().getColumn(1);
        column.setPreferredWidth(430);
        Table_tr_jual.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        column = Table_tr_jual.getColumnModel().getColumn(2);
        column.setPreferredWidth(400);
    }
    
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
        Label_pendapatan = new javax.swing.JLabel();
        Button_export_to_exel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_tr_jual = new javax.swing.JTable();
        Button_kembali = new javax.swing.JButton();
        Cari = new javax.swing.JButton();
        year = new com.toedter.calendar.JYearChooser();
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
        getContentPane().add(Button_hari, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 100, 60));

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
        getContentPane().add(Button_minggu, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 180, 160, 60));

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
        getContentPane().add(Button_bulan, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 180, 170, 60));

        Label_pendapatan.setBackground(new java.awt.Color(0,0,0,0));
        Label_pendapatan.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        getContentPane().add(Label_pendapatan, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 720, 150, 30));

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

        Table_tr_jual.setBackground(new java.awt.Color(0, 0, 0));
        Table_tr_jual.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        Table_tr_jual.setForeground(new java.awt.Color(255, 255, 255));
        Table_tr_jual.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Tahun", "Bulan", "Total per bulan"
            }
        ));
        jScrollPane1.setViewportView(Table_tr_jual);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(93, 260, 1250, 400));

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
        getContentPane().add(Button_kembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 690, 50, 50));

        Cari.setBackground(new java.awt.Color(0,0,0,1));
        Cari.setBorderPainted(false);
        Cari.setContentAreaFilled(false);
        Cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CariActionPerformed(evt);
            }
        });
        getContentPane().add(Cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(1300, 190, 40, 40));
        getContentPane().add(year, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 192, 110, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/RPM_bulan.png"))); // NOI18N
        jLabel1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jLabel1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1440, -1));

        setSize(new java.awt.Dimension(1454, 844));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Button_hariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_hariActionPerformed
        RPM_hari halaman1 = new RPM_hari();
        halaman1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_hariActionPerformed

    private void Button_mingguActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_mingguActionPerformed
        RPM_minggu halaman2 = new RPM_minggu();
        halaman2.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_mingguActionPerformed

    private void Button_bulanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_bulanActionPerformed
        RPM_bulan halaman3 = new RPM_bulan();
        halaman3.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_bulanActionPerformed

    private void jLabel1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jLabel1AncestorAdded

    }//GEN-LAST:event_jLabel1AncestorAdded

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

            RubahKeExcel(Table_tr_jual, fp);

            JOptionPane.showMessageDialog(null, "DATA BERHASIL DI EXPORT");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "GAGAL EXPORT");
        }
    }//GEN-LAST:event_Button_export_to_exelActionPerformed

    private void CariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CariActionPerformed

        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("Tahun");
        tbl.addColumn("Bulan");
        tbl.addColumn("Total Perbulan");
        Table_tr_jual.setModel(tbl);
        try {
            String sql = "SELECT SUM(total_harga) AS totalPerbulan ,  MONTH(tanggal) AS Bulan_ke , YEAR(tanggal) AS Tahun FROM tr_jual "
                    + "WHERE MONTH(tanggal) >=1 AND YEAR(tanggal) = '"+ year.getYear() +"' GROUP BY MONTH(tanggal)";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement st = conn.createStatement();
            ResultSet res = st.executeQuery(sql);
            while (res.next()) {
                tbl.addRow(new Object[]{
                    res.getString("Tahun"),
                    this.getBulan(res.getInt("Bulan_ke")),
                    Util.convertToRupiah(Integer.parseInt(res.getString("totalPerbulan")))
                });
                Table_tr_jual.setModel(tbl);
                HeaderColumn();
                total();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah " + e);
        }
    }//GEN-LAST:event_CariActionPerformed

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
            java.util.logging.Logger.getLogger(RPM_bulan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RPM_bulan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RPM_bulan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RPM_bulan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RPM_bulan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_bulan;
    private javax.swing.JButton Button_export_to_exel;
    private javax.swing.JButton Button_hari;
    private javax.swing.JButton Button_kembali;
    private javax.swing.JButton Button_minggu;
    private javax.swing.JButton Cari;
    private javax.swing.JLabel Label_pendapatan;
    private javax.swing.JTable Table_tr_jual;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JYearChooser year;
    // End of variables declaration//GEN-END:variables
}
