package Test;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

public class halaman_supplier extends javax.swing.JFrame {

    halaman_supplier() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_HORIZ);
        setVisible(true);
        setResizable(false);
        id_supplier();
        tabelSupplier();
        tanggal();
    }

    public void tanggal() {
        long millis = System.currentTimeMillis();
        java.sql.Date date = new java.sql.Date(millis);
        System.out.println(date);
        String tgl = date.toString();
        //txt_tgl.setText(tgl);

        java.util.Calendar c = java.util.Calendar.getInstance();
        int tanggal = c.get(Calendar.DAY_OF_MONTH),
                bulan = c.get(Calendar.MONTH),
                tahun = c.get(Calendar.YEAR);

        String txt = getNamaHari(c.get(Calendar.DAY_OF_WEEK)) + ", "
                + tanggal + " " + getNamaBulan(bulan) + " " + tahun;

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

    public void tabelSupplier() {
        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("id_supplier");
        tbl.addColumn("nama_supplier");
        tbl.addColumn("no_telp");
        tbl.addColumn("alamat");
        Table_supplier.setModel(tbl);

        try {
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement stat = conn.createStatement();
            ResultSet res = stat.executeQuery("select * from supplier");
            while (res.next()) {
                tbl.addRow(new Object[]{
                    res.getString("id_supplier"),
                    res.getString("nama_supplier"),
                    res.getString("no_telp"),
                    res.getString("alamat")
                });
                Table_supplier.setModel(tbl);

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah" + e);
        }
    }

    private void showData(String idSupplier) {
        try {
            String query = "SELECT * FROM supplier WHERE id_supplier = '" + idSupplier + "'";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement stat = conn.createStatement();
            ResultSet r = stat.executeQuery(query);

            if (r.next()) {
                this.TextField_id_supplier.setText(r.getString("id_supplier"));
                this.TextField_nama_supplier.setText(r.getString("nama_supplier"));
                this.TextField_no_telp.setText(r.getString("no_telp"));
                this.TextField_alamat.setText(r.getString("alamat"));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println(ex.getMessage());
        }
    }

    public void id_supplier() {
        try {
            String sql = "SELECT id_supplier FROM supplier order by id_supplier desc";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);

            if (rs.next()) {
                String idS = rs.getString("id_supplier").substring(2);
                String AN = "" + (Integer.parseInt(idS) + 1);
                String Nol = "";
                if (AN.length() == 1) {
                    Nol = "0";
//                } else if (AN.length() == 2) {
//                    Nol = "0";
                } else if (AN.length() == 3) {
                    Nol = "";

                }

                TextField_id_supplier.setText("SP" + Nol + AN);
            } else {
                TextField_id_supplier.setText("SP01");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR " + e.getMessage());
        }
    }

    private void bubbleSortByIdSupplier(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    private int[] getIdSuplierArray() {
        DefaultTableModel model = (DefaultTableModel) Table_supplier.getModel();
        int rowCount = model.getRowCount();
        int[] IdSupplierArray = new int[rowCount];

        // Mengambil data ID Supplier dari tabel
        for (int i = 0; i < rowCount; i++) {
            String idSupplierStr = (String) model.getValueAt(i, 0); // Mendapatkan ID Supplier sebagai String dari tabel
            // Konversi string ID Supplier ke integer
            int idSupplierInt = Integer.parseInt(idSupplierStr);
            IdSupplierArray[i] = idSupplierInt;
        }

        return IdSupplierArray;
    }

    private void urutkanIdSupplier() {
        int[] IdSupplierkArray = getIdSuplierArray();
        bubbleSortByIdSupplier(IdSupplierkArray);
        updateTableWithSortedData(IdSupplierkArray);
    }

    private void updateTableWithSortedData(int[] sortedIdSupplierArray) {
        DefaultTableModel model = (DefaultTableModel) Table_supplier.getModel();
        int rowCount = model.getRowCount();

        // Memasukkan data yang telah diurutkan ke dalam tabel
        for (int i = 0; i < rowCount; i++) {
            // Mengambil nilai ID Supplier yang sudah diurutkan dari sortedIdSupplierArray
            int sortedIdSupplier = sortedIdSupplierArray[i];
            // Menyimpan nilai ID Supplier ke dalam tabel
            model.setValueAt(sortedIdSupplier, i, 0);
        }
    }

    /*
    private void sequentialSearchByNamaSupplier(String target) {
        DefaultTableModel model = (DefaultTableModel) Table_supplier.getModel();
        int rowCount = model.getRowCount();
        boolean found = false;

        for (int i = 0; i < rowCount; i++) {
            String namaSupplier = model.getValueAt(i, 1).toString();
            if (namaSupplier.equalsIgnoreCase(target)) {
                // Jika nama supplier cocok dengan target, tampilkan barisnya
                Table_supplier.setRowSelectionInterval(i, i);
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Produk tidak ditemukan.");
        }
    }
     */
    public void cariData(String kataKunci) {
        DefaultTableModel model = (DefaultTableModel) Table_supplier.getModel();
        int rowCount = model.getRowCount();
        boolean ditemukan = false;

        for (int i = 0; i < rowCount; i++) {
            String idSupplier = model.getValueAt(i, 0).toString();
            String namaSupplier = model.getValueAt(i, 1).toString();
            String noTelp = model.getValueAt(i, 2).toString();
            String alamat = model.getValueAt(i, 3).toString();

            // Cek apakah ada data yang cocok dengan kata kunci
            if (idSupplier.contains(kataKunci)
                    || namaSupplier.contains(kataKunci)
                    || noTelp.contains(kataKunci)
                    || alamat.contains(kataKunci)) {

                // Jika cocok, tampilkan baris tersebut
                Table_supplier.setRowSelectionInterval(i, i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan");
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
        Button_cari = new javax.swing.JButton();
        Button_hapus = new javax.swing.JButton();
        Button_edit = new javax.swing.JButton();
        Button_tambah = new javax.swing.JButton();
        Button_sort = new javax.swing.JButton();
        Button_clean = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_supplier = new javax.swing.JTable();
        TextField_cari = new javax.swing.JTextField();
        TextField_no_telp = new javax.swing.JTextField();
        TextField_id_supplier = new javax.swing.JTextField();
        TextField_alamat = new javax.swing.JTextField();
        TextField_nama_supplier = new javax.swing.JTextField();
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
        getContentPane().add(Button_pengaturan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 550, 230, 60));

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
        getContentPane().add(Button_member, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 480, 230, 60));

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
        getContentPane().add(Button_beranda, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 230, 60));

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
        getContentPane().add(Button_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 130, 40, 40));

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
        getContentPane().add(Button_hapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 630, 120, 40));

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
        getContentPane().add(Button_edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 630, 120, 40));

        Button_tambah.setBackground(new java.awt.Color(0,0,0,0));
        Button_tambah.setBorder(null);
        Button_tambah.setBorderPainted(false);
        Button_tambah.setContentAreaFilled(false);
        Button_tambah.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_tambah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Button_tambahMouseClicked(evt);
            }
        });
        Button_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_tambahActionPerformed(evt);
            }
        });
        getContentPane().add(Button_tambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 630, 120, 40));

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
        getContentPane().add(Button_sort, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 690, 120, 50));

        Button_clean.setBackground(new java.awt.Color(0,0,0,0));
        Button_clean.setBorder(null);
        Button_clean.setBorderPainted(false);
        Button_clean.setContentAreaFilled(false);
        Button_clean.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_clean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_cleanActionPerformed(evt);
            }
        });
        getContentPane().add(Button_clean, new org.netbeans.lib.awtextra.AbsoluteConstraints(444, 630, 120, 40));

        Table_supplier.setBackground(new java.awt.Color(0, 0, 0));
        Table_supplier.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        Table_supplier.setForeground(new java.awt.Color(255, 255, 255));
        Table_supplier.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Id Supplier", "Nama Supplier", "No.Telepon", "Alamat"
            }
        ));
        Table_supplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table_supplierMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Table_supplier);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 190, 1060, 300));

        TextField_cari.setBackground(new java.awt.Color(0,0,0,0));
        TextField_cari.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        TextField_cari.setForeground(new java.awt.Color(0, 0, 0));
        TextField_cari.setBorder(null);
        getContentPane().add(TextField_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(321, 130, 250, 30));

        TextField_no_telp.setBackground(new java.awt.Color(0,0,0,0));
        TextField_no_telp.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_no_telp.setForeground(new java.awt.Color(0, 0, 0));
        TextField_no_telp.setBorder(null);
        getContentPane().add(TextField_no_telp, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 550, 160, 30));

        TextField_id_supplier.setBackground(new java.awt.Color(0,0,0,0));
        TextField_id_supplier.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_id_supplier.setForeground(new java.awt.Color(0, 0, 0));
        TextField_id_supplier.setBorder(null);
        TextField_id_supplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextField_id_supplierActionPerformed(evt);
            }
        });
        getContentPane().add(TextField_id_supplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 550, 150, 30));

        TextField_alamat.setBackground(new java.awt.Color(0,0,0,0));
        TextField_alamat.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_alamat.setForeground(new java.awt.Color(0, 0, 0));
        TextField_alamat.setBorder(null);
        getContentPane().add(TextField_alamat, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 550, 160, 30));

        TextField_nama_supplier.setBackground(new java.awt.Color(0,0,0,0));
        TextField_nama_supplier.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_nama_supplier.setForeground(new java.awt.Color(0, 0, 0));
        TextField_nama_supplier.setBorder(null);
        getContentPane().add(TextField_nama_supplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 550, 150, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Halaman_supplier.png"))); // NOI18N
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

    private void TextField_id_supplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextField_id_supplierActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextField_id_supplierActionPerformed

    private void Button_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_tambahActionPerformed
        String id_supplier = this.TextField_id_supplier.getText(),
                nama_supplier = this.TextField_nama_supplier.getText(),
                no_telp = this.TextField_no_telp.getText(),
                alamat = this.TextField_alamat.getText();

        // Validasi panjang nomor telepon
        if (no_telp.length() > 13) {
            JOptionPane.showMessageDialog(this, "Nomor telepon tidak boleh lebih dari 13 karakter.");
            return;
        }

        // Validasi nomor telepon harus diawali dengan +62
        if (!no_telp.startsWith("+62")) {
            JOptionPane.showMessageDialog(this, "Nomor telepon harus dimulai dengan +62.");
            return;
        }

        // Melakukan validasi nama supplier (hanya huruf dan angka)
        if (!nama_supplier.matches("[a-zA-Z0-9 ]+")) {
            JOptionPane.showMessageDialog(this, "Nama supplier hanya boleh mengandung huruf dan angka.");
            return;
        }

        try {
            String sql = "INSERT INTO supplier VALUES (?, ?, ?, ?)";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id_supplier);
            pst.setString(2, nama_supplier);
            pst.setString(3, no_telp);
            pst.setString(4, alamat);

            // Eksekusi query untuk menambahkan data ke database
            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Data supplier berhasil ditambahkan!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data supplier.");
            }
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error : " + ex.getMessage());
        }
        // Mengosongkan field input setelah data ditambahkan
        this.TextField_id_supplier.setText("");
        this.TextField_nama_supplier.setText("");
        this.TextField_no_telp.setText("");
        this.TextField_alamat.setText("");
        this.tabelSupplier();

        // Memperbarui tabel supplier setelah data ditambahkan
        tabelSupplier(); // Jika ini merupakan method untuk meng-update tampilan tabel supplier
        id_supplier(); // Apakah ini untuk meng-generate ID supplier baru? ** idk
    }//GEN-LAST:event_Button_tambahActionPerformed

    private void Button_tambahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Button_tambahMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Button_tambahMouseClicked

    private void Button_cleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_cleanActionPerformed
        this.TextField_nama_supplier.setText("");
        this.TextField_no_telp.setText("");
        this.TextField_alamat.setText("");
        id_supplier();
        tabelSupplier();
    }//GEN-LAST:event_Button_cleanActionPerformed

    private void Button_editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_editActionPerformed

        if (this.TextField_no_telp.getText().length() > 13) {
            JOptionPane.showMessageDialog(this, "No telp tidak boleh lebih dari 13");
            return;
        }
        try {
            String id_supplier = this.TextField_id_supplier.getText(),
                    nama_supplier = this.TextField_nama_supplier.getText(),
                    no_telp = this.TextField_no_telp.getText(),
                    alamat = this.TextField_alamat.getText(),
                    sql = String.format("UPDATE supplier SET nama_supplier= '%s', no_telp= '%s', alamat = '%s' WHERE id_supplier = '%s'", nama_supplier, no_telp, alamat, id_supplier);

            System.out.println("ID Supplier : " + id_supplier);

            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();;
            Statement stat = conn.createStatement();
            stat.executeUpdate(sql);
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
            this.showData(id_supplier);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        this.TextField_id_supplier.setText("");
        this.TextField_nama_supplier.setText("");
        this.TextField_no_telp.setText("");
        this.TextField_alamat.setText("");
        this.tabelSupplier();
        id_supplier();
    }//GEN-LAST:event_Button_editActionPerformed

    private void Button_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_hapusActionPerformed
        int status;
        status = JOptionPane.showConfirmDialog(this, "Apakah anda yakin ingin menghapus data?", "Confirm", JOptionPane.YES_OPTION, JOptionPane.QUESTION_MESSAGE);
        switch (status) {
            case JOptionPane.YES_OPTION: 
                try {
                String id_supplier = this.TextField_id_supplier.getText(),
                        sql = "DELETE FROM supplier WHERE id_supplier = '" + id_supplier + "'";

                Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
                Statement stat = conn.createStatement();
                // mengecek apakah data pembeli berhasil terhapus atau tidak
                if (stat.executeUpdate(sql) > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    // mengupdate tabel
                    //                this.showData(idK);
                    this.tabelSupplier();
                } else {
                    JOptionPane.showMessageDialog(this, "Data gagal dihapus!");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
            this.TextField_id_supplier.setText("");
            this.TextField_nama_supplier.setText("");
            this.TextField_no_telp.setText("");
            this.TextField_alamat.setText("");
            this.tabelSupplier();
            id_supplier();
            break;
        }
    }//GEN-LAST:event_Button_hapusActionPerformed

    private void Button_sortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_sortActionPerformed
        urutkanIdSupplier();
    }//GEN-LAST:event_Button_sortActionPerformed

    private void Button_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_cariActionPerformed
        /*
        String target = TextField_cari.getText().trim();
        if (!target.isEmpty()) {
            sequentialSearchByNamaSupplier(target);
        } else {
            JOptionPane.showMessageDialog(this, "Masukkan nama produk untuk mencari.");
        }
         */

        String kataKunci = TextField_cari.getText();
        cariData(kataKunci);
    }//GEN-LAST:event_Button_cariActionPerformed

    private void Table_supplierMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_supplierMouseClicked
        this.showData(this.Table_supplier.getValueAt(this.Table_supplier.getSelectedRow(), 0).toString());
        System.out.println(this.Table_supplier.getValueAt(this.Table_supplier.getSelectedRow(), 0).toString());
    }//GEN-LAST:event_Table_supplierMouseClicked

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
            java.util.logging.Logger.getLogger(halaman_supplier.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(halaman_supplier.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(halaman_supplier.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(halaman_supplier.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new halaman_supplier().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_beranda;
    private javax.swing.JButton Button_cari;
    private javax.swing.JButton Button_clean;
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
    private javax.swing.JTable Table_supplier;
    private javax.swing.JTextField TextField_alamat;
    private javax.swing.JTextField TextField_cari;
    private javax.swing.JTextField TextField_id_supplier;
    private javax.swing.JTextField TextField_nama_supplier;
    private javax.swing.JTextField TextField_no_telp;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
