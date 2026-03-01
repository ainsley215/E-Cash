package Test;

import Koneksi.Koneksi_database;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

public class halaman_member extends javax.swing.JFrame {

    public halaman_member() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_HORIZ);
        setVisible(true);
        setResizable(false);
        tabelKonsumen();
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

    private void showData(String idKonsumen) {
        try {
            String query = "SELECT * FROM konsumen WHERE id_konsumen = '" + idKonsumen + "'";
            Connection conn = Koneksi.Koneksi_database.configDB();
            Statement stat = conn.createStatement();
            ResultSet r = stat.executeQuery(query);

            if (r.next()) {
                this.Label_id_member.setText(r.getString("id_konsumen"));
                this.TextField_nama_member.setText(r.getString("nama_konsumen"));

                this.TextField_no_telepon.setText(r.getString("no_telp"));
                this.TextField_alamat.setText(r.getString("alamat"));

                // Ambil tanggal lahir dari database sebagai java.sql.Date
                java.sql.Date sqlDate = r.getDate("tanggal_lahir");

                // Konversi java.sql.Date ke java.util.Date
                if (sqlDate != null) {
                    java.util.Date utilDate = new java.util.Date(sqlDate.getTime());

                    // Setel tanggal lahir ke JDateChooser (tanggal_lahir)
                    TanggalLahir.setDate(utilDate);
                } else {
                    // Jika tanggal lahir null, kosongkan JDateChooser
                    TanggalLahir.setDate(null);
                }
            }

            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println(ex.getMessage());
        }
    }

    public void tabelKonsumen() {
        DefaultTableModel tbl = new DefaultTableModel();
        tbl.addColumn("id_konsumen");
        tbl.addColumn("nama_konsumen");

        tbl.addColumn("no_telp");
        tbl.addColumn("alamat");
        tbl.addColumn("tanggal_lahir");
        Table_konsumen.setModel(tbl);

        try {
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement stat = conn.createStatement();
            ResultSet res = stat.executeQuery("select * from konsumen");
            while (res.next()) {
                tbl.addRow(new Object[]{
                    res.getString("id_konsumen"),
                    res.getString("nama_konsumen"),
                    res.getString("no_telp"),
                    res.getString("alamat"),
                    res.getString("tanggal_lahir")
                });
                Table_konsumen.setModel(tbl);

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "salah" + e);
        }
    }

    private void bubbleSortByIdMember(int[] arr) {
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

    private int[] getIdKonsumenArray() {
        DefaultTableModel model = (DefaultTableModel) Table_konsumen.getModel();
        int rowCount = model.getRowCount();
        int[] IdKonsumenArray = new int[rowCount];

        // Mengambil data ID Supplier dari tabel
        for (int i = 0; i < rowCount; i++) {
            String idMemberStr = (String) model.getValueAt(i, 0); // Mendapatkan ID Supplier sebagai String dari tabel
            // Konversi string ID Supplier ke integer
            int idSupplierInt = Integer.parseInt(idMemberStr);
            IdKonsumenArray[i] = idSupplierInt;
        }

        return IdKonsumenArray;
    }

    private void urutkanIdKonsumen() {
        int[] IdMemberArray = getIdKonsumenArray();
        bubbleSortByIdMember(IdMemberArray);
        updateTableWithSortedData(IdMemberArray);
    }

    private void updateTableWithSortedData(int[] sortedIdSupplierArray) {
        DefaultTableModel model = (DefaultTableModel) Table_konsumen.getModel();
        int rowCount = model.getRowCount();

        // Memasukkan data yang telah diurutkan ke dalam tabel
        for (int i = 0; i < rowCount; i++) {
            // Mengambil nilai ID Supplier yang sudah diurutkan dari sortedIdSupplierArray
            int sortedIdSupplier = sortedIdSupplierArray[i];
            // Menyimpan nilai ID Supplier ke dalam tabel
            model.setValueAt(sortedIdSupplier, i, 0);
        }
    }

    public void cariData(String kataKunci) {
        DefaultTableModel model = (DefaultTableModel) Table_konsumen.getModel();
        int rowCount = model.getRowCount();
        boolean ditemukan = false;

        for (int i = 0; i < rowCount; i++) {
            String idKonsumen = model.getValueAt(i, 0).toString();
            String namaKonsumen = model.getValueAt(i, 1).toString();
            String noTelp = model.getValueAt(i, 2).toString();
            String alamat = model.getValueAt(i, 3).toString();
            String tanggalLahir = model.getValueAt(i, 4).toString();

            // Cek apakah ada data yang cocok dengan kata kunci
            if (idKonsumen.contains(kataKunci)
                    || namaKonsumen.contains(kataKunci)
                    || noTelp.contains(kataKunci)
                    || alamat.contains(kataKunci)
                    || tanggalLahir.contains(kataKunci)) {

                // Jika cocok, tampilkan baris tersebut
                Table_konsumen.setRowSelectionInterval(i, i);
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
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_konsumen = new javax.swing.JTable();
        TextField_no_telepon = new javax.swing.JTextField();
        TextField_nama_member = new javax.swing.JTextField();
        TextField_alamat = new javax.swing.JTextField();
        TanggalLahir = new com.toedter.calendar.JDateChooser();
        Button_edit = new javax.swing.JButton();
        Button_hapus = new javax.swing.JButton();
        Button_sort = new javax.swing.JButton();
        Button_tambah = new javax.swing.JButton();
        Button_cari = new javax.swing.JButton();
        TextField_cari = new javax.swing.JTextField();
        Label_id_member = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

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
        getContentPane().add(Button_keluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 720, 230, 60));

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
        getContentPane().add(Button_pengaturan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 520, 230, 60));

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
        getContentPane().add(Button_member, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 230, 60));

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
        getContentPane().add(Button_laporan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, 230, 60));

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
        getContentPane().add(Button_supplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 230, 60));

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
        getContentPane().add(Button_transaksi, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 230, 60));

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
        getContentPane().add(Button_produk, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 230, 60));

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
        getContentPane().add(Button_beranda, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 230, 60));

        Table_konsumen.setBackground(new java.awt.Color(0, 0, 0));
        Table_konsumen.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        Table_konsumen.setForeground(new java.awt.Color(255, 255, 255));
        Table_konsumen.setModel(new javax.swing.table.DefaultTableModel(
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
                "Id Member", "Nama Member", "No Telepon", "Alamat", "Tanggal Lahir"
            }
        ));
        Table_konsumen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table_konsumenMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Table_konsumen);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 101, 570, 610));

        TextField_no_telepon.setBackground(new java.awt.Color(0,0,0,0));
        TextField_no_telepon.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_no_telepon.setBorder(null);
        getContentPane().add(TextField_no_telepon, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 380, 150, 30));

        TextField_nama_member.setBackground(new java.awt.Color(0,0,0,0));
        TextField_nama_member.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_nama_member.setBorder(null);
        getContentPane().add(TextField_nama_member, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 160, 150, 40));

        TextField_alamat.setBackground(new java.awt.Color(0,0,0,0));
        TextField_alamat.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_alamat.setBorder(null);
        getContentPane().add(TextField_alamat, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 290, 250, 60));

        TanggalLahir.setBackground(new java.awt.Color(232, 204, 204));
        TanggalLahir.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TanggalLahir.setOpaque(false);
        getContentPane().add(TanggalLahir, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 220, 160, 40));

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
        getContentPane().add(Button_edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 630, 110, 40));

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
        getContentPane().add(Button_hapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 630, 110, 40));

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
        getContentPane().add(Button_sort, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 570, 110, 40));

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
        getContentPane().add(Button_tambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 570, 110, 40));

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
        getContentPane().add(Button_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(1330, 50, 40, 40));

        TextField_cari.setBackground(new java.awt.Color(0,0,0,0));
        TextField_cari.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_cari.setBorder(null);
        getContentPane().add(TextField_cari, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 50, 270, 30));

        Label_id_member.setBackground(new java.awt.Color(0,0,0,0));
        Label_id_member.setFont(new java.awt.Font("Cambria", 0, 18)); // NOI18N
        Label_id_member.setBorder(null);
        Label_id_member.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Label_id_memberActionPerformed(evt);
            }
        });
        getContentPane().add(Label_id_member, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 100, 150, 40));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Group 565.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 800));

        setSize(new java.awt.Dimension(1454, 831));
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

    private void Button_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_hapusActionPerformed

        int status;
        status = JOptionPane.showConfirmDialog(this, "Apakah anda yakin ingin menghapus data?", "Confirm", JOptionPane.YES_OPTION, JOptionPane.QUESTION_MESSAGE);
        switch (status) {
            case JOptionPane.YES_OPTION: 
            try {
                String idK = this.Label_id_member.getText(),
                        sql = "DELETE FROM konsumen WHERE id_konsumen = '" + idK + "'";

                Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
                Statement stat = conn.createStatement();
                // mengecek apakah data pembeli berhasil terhapus atau tidak
                if (stat.executeUpdate(sql) > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    // mengupdate tabel
                    //                this.showData(idK);
                    this.tabelKonsumen();
                } else {
                    JOptionPane.showMessageDialog(this, "Data gagal dihapus!");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
            this.Label_id_member.setText("");
            this.TextField_nama_member.setText("");
            this.TextField_alamat.setText("");
            this.TextField_no_telepon.setText("");

            this.tabelKonsumen();
            break;
        }
    }//GEN-LAST:event_Button_hapusActionPerformed

    private void Table_konsumenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_konsumenMouseClicked
        // Ambil nilai idMember dari baris yang diklik
        int selectedRow = Table_konsumen.getSelectedRow();
        String idMember = (String) Table_konsumen.getValueAt(selectedRow, 0);

        // Tampilkan detail data member berdasarkan idSupplier
        showData(idMember);
    }//GEN-LAST:event_Table_konsumenMouseClicked

    private void Button_sortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_sortActionPerformed
        urutkanIdKonsumen();
    }//GEN-LAST:event_Button_sortActionPerformed

    private void Button_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_cariActionPerformed
        String kataKunci = TextField_cari.getText();
        cariData(kataKunci);
    }//GEN-LAST:event_Button_cariActionPerformed

    private void Button_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_tambahActionPerformed
        String id_konsumen = this.Label_id_member.getText(),
                nama_konsumen = this.TextField_nama_member.getText(),
                no_telp = this.TextField_no_telepon.getText(),
                alamat = this.TextField_alamat.getText();

        java.util.Date selectedDate = TanggalLahir.getDate();
        java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());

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
        if (!nama_konsumen.matches("[a-zA-Z0-9 ]+")) {
            JOptionPane.showMessageDialog(this, "Nama member hanya boleh mengandung huruf dan angka.");
            return;
        }

        try {
            String sql = "INSERT INTO konsumen VALUES (?, ?, ?, ?, ?)";
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id_konsumen);
            pst.setString(2, nama_konsumen);

            pst.setString(3, no_telp);
            pst.setString(4, alamat);
            pst.setDate(5, sqlDate);

            // Eksekusi query untuk menambahkan data ke database
            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Data member berhasil ditambahkan!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data member.");
            }
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error : " + ex.getMessage());
        }

        // Mengosongkan field input setelah data ditambahkan
        this.Label_id_member.setText("");
        this.TextField_nama_member.setText("");

        this.TextField_no_telepon.setText("");
        this.TextField_alamat.setText("");
        this.TanggalLahir.setDate(sqlDate);
        this.tabelKonsumen();

        tabelKonsumen();
    }//GEN-LAST:event_Button_tambahActionPerformed

    private void Label_id_memberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Label_id_memberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Label_id_memberActionPerformed

    private void Button_editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_editActionPerformed
        try {
            String id_konsumen = this.Label_id_member.getText(),
                    nama_konsumen = this.TextField_nama_member.getText(),
                    no_telp = this.TextField_no_telepon.getText(),
                    alamat = this.TextField_alamat.getText();

            java.util.Date selectedDate = TanggalLahir.getDate();
            java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());

            // Buat PreparedStatement untuk UPDATE
            String sql = "UPDATE konsumen SET nama_konsumen = ?, no_telp = ?, alamat = ?, tanggal_lahir = ? WHERE id_konsumen = ?";

            Connection conn = Koneksi_database.configDB();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            // Mengatur nilai parameter pada PreparedStatement
            pstmt.setString(1, nama_konsumen);
            pstmt.setString(2, no_telp);
            pstmt.setString(3, alamat);
            pstmt.setDate(4, sqlDate);
            pstmt.setString(5, id_konsumen);

            // Jalankan perintah UPDATE
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                this.showData(id_konsumen);  // Memperbarui tampilan dengan data yang sudah diupdate
                this.tabelKonsumen();  // Memperbarui tampilan tabel produk
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data.");
            }

            // Membersihkan input setelah operasi selesai
            this.Label_id_member.setText("");
            this.TextField_nama_member.setText("");

            this.TextField_no_telepon.setText("");
            this.TextField_alamat.setText("");
            this.TanggalLahir.setDate(sqlDate);

        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage());
        
        }
    }//GEN-LAST:event_Button_editActionPerformed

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
            java.util.logging.Logger.getLogger(halaman_member.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(halaman_member.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(halaman_member.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(halaman_member.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new halaman_member().setVisible(true);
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
    private javax.swing.JTextField Label_id_member;
    private javax.swing.JTable Table_konsumen;
    private com.toedter.calendar.JDateChooser TanggalLahir;
    private javax.swing.JTextField TextField_alamat;
    private javax.swing.JTextField TextField_cari;
    private javax.swing.JTextField TextField_nama_member;
    private javax.swing.JTextField TextField_no_telepon;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
