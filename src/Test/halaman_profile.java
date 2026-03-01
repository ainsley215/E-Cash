package Test;


import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class halaman_profile extends javax.swing.JFrame {

    
    public halaman_profile() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_HORIZ);
        setVisible(true);
        setResizable(false);
        ShowData();
    }
    
    private void ShowData(){
        Label_id_pengguna.setText(halaman_login.id_pengguna);
        TextField_nama_pengguna.setText(halaman_login.nama_pengguna);
        TextField_no_telp.setText(halaman_login.no_telp);
        TextField_alamat.setText(halaman_login.alamat);
        TextField_username.setText(halaman_login.username);
    }
    
//    private void showConfirmPasswordDialog() {
//         JPasswordField passwordField = new JPasswordField(10);
//
//        int option = JOptionPane.showConfirmDialog(rootPane, 
//            new Object[] {"Masukkan ulang password Anda:", passwordField}, 
//            "Konfirmasi password", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
//
//        if (option == JOptionPane.OK_OPTION) {
//            char[] passwordChars = passwordField.getPassword();
//            String password = new String(passwordChars);
//
//            // Verifikasi password dari database
//            if (verifyPasswordFromDatabase(halaman_login.username, password)) {
//            // Lakukan penyimpanan data di sini
//                saveData();
//            } else {
//                JOptionPane.showMessageDialog(rootPane, "Password yang Anda masukkan salah! Data tidak disimpan.", "Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }
//
//    // Method untuk memverifikasi password dari database
//    private boolean verifyPasswordFromDatabase(String username, String password) {
//        try (Connection conn = Koneksi.Koneksi_database.configDB()) {
//            String sql = "SELECT password FROM pengguna WHERE username = ?";
//            PreparedStatement statement = conn.prepareStatement(sql);
//            statement.setString(1, username);
//            ResultSet result = statement.executeQuery();
//
//            if (result.next()) {
//                String storedPassword = result.getString("password");
//                // Bandingkan password yang dimasukkan dengan password dari database
//                return storedPassword.equals(password);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    // Method untuk menyimpan data ke database
//    private void saveData() {
//        
//        String id_pengguna = this.Label_id_pengguna.getText(),
//        nama_pengguna = this.TextField_nama_pengguna.getText(),
//        no_telp = this.TextField_no_telp.getText(),
//        alamat = this.TextField_alamat.getText(),
//        username = this.TextField_username.getText();
//        
//        if (!no_telp.startsWith("+62")) {
//            JOptionPane.showMessageDialog(this, "Nomor telepon harus dimulai dengan +62");
//            return; // Keluar dari method jika nomor telepon tidak valid
//        }
//    
//        // Melakukan validasi username
//        if (!username.matches("[a-zA-Z0-9]+")) {
//            JOptionPane.showMessageDialog(this, "Username tidak boleh menggunakan karakter spesial");
//            return; // Keluar dari method jika username tidak valid
//        }
//
//        if (id_pengguna.isEmpty() || nama_pengguna.isEmpty() || no_telp.isEmpty() || alamat.isEmpty() || username.isEmpty() ) {
//            JOptionPane.showMessageDialog(rootPane, "Harap isi semua field!", "Error", JOptionPane.ERROR_MESSAGE);
//            return;
//        }
//
//        try (Connection conn = Koneksi.Koneksi_database.configDB()) {
//            String sql = "UPDATE pengguna SET nama_pengguna = ?, no_telp = ?, alamat = ?, username = ? WHERE id_pengguna = ?";
//            PreparedStatement statement = conn.prepareStatement(sql);
//            statement.setString(1, id_pengguna);
//            statement.setString(2, nama_pengguna);
//            statement.setString(3, no_telp);
//            statement.setString(4, alamat);
//            statement.setString(5, username);
//            statement.setString(6, halaman_login.id_pengguna);
//            statement.executeUpdate();
//
//            JOptionPane.showMessageDialog(rootPane, "Data berhasil disimpan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//        } catch (SQLException e) {
//            e.printStackTrace();
//            JOptionPane.showMessageDialog(rootPane, "Gagal menyimpan data!", "Error", JOptionPane.ERROR_MESSAGE);
//        }
//    }
//    
//    private void showConfirmPasswor_HapusdDialog() {
//         JPasswordField passwordField = new JPasswordField(10);
//
//        int option = JOptionPane.showConfirmDialog(rootPane, 
//            new Object[] {"Masukkan ulang password Anda:", passwordField}, 
//            "Konfirmasi password", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
//
//        if (option == JOptionPane.OK_OPTION) {
//            char[] passwordChars = passwordField.getPassword();
//            String password = new String(passwordChars);
//
//            // Verifikasi password dari database
//            if (verifyPasswordFromDatabase_forDelete(halaman_login.username, password)) {
//            // Lakukan penyimpanan data di sini
//                deleteData();
//            } else {
//                JOptionPane.showMessageDialog(rootPane, "Password yang Anda masukkan salah! Data tidak disimpan.", "Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }
//
//    // Method untuk memverifikasi password dari database
//    private boolean verifyPasswordFromDatabase_forDelete(String username, String password) {
//        try (Connection conn = Koneksi.Koneksi_database.configDB()) {
//            String sql = "SELECT password FROM penguna WHERE username = ?";
//            PreparedStatement statement = conn.prepareStatement(sql);
//            statement.setString(1, username);
//            ResultSet result = statement.executeQuery();
//
//            if (result.next()) {
//                String storedPassword = result.getString("password");
//                // Bandingkan password yang dimasukkan dengan password dari database
//                return storedPassword.equals(password);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    // Method untuk menyimpan data ke database
//    private void deleteData() {
//        int status;
//        status = JOptionPane.showConfirmDialog(this, "Apakah anda yakin ingin menghapus data?", "Confirm", JOptionPane.YES_OPTION, JOptionPane.QUESTION_MESSAGE);
//        switch(status){
//            case JOptionPane.YES_OPTION : 
//                try{
//            String id_pengguna = this.Label_id_pengguna.getText(),
//            sql = "DELETE FROM pengguna WHERE id_pengguna = '" + id_pengguna + "'";
//
//            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
//            Statement stat = conn.createStatement();
//            // mengecek apakah data pembeli berhasil terhapus atau tidak
//            if(stat.executeUpdate(sql) > 0){
//                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
//             
//            }else{
//                JOptionPane.showMessageDialog(this, "Data gagal dihapus!");
//            }
//        }catch(SQLException ex){
//            JOptionPane.showMessageDialog(this, ex.getMessage());
//        }
//        this.Label_id_pengguna.setText("");
//        this.TextField_nama_pengguna.setText("");
//        this.TextField_no_telp.setText("");
//        this.TextField_alamat.setText("");
//        this.TextField_username.setText("");
//        break;
//        }
//    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Button_kembali = new javax.swing.JButton();
        Button_hapus = new javax.swing.JButton();
        Button_simpan = new javax.swing.JButton();
        Label_id_pengguna = new javax.swing.JLabel();
        TextField_no_telp = new javax.swing.JTextField();
        TextField_alamat = new javax.swing.JTextField();
        TextField_username = new javax.swing.JTextField();
        TextField_nama_pengguna = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        getContentPane().add(Button_kembali, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 710, 60, 40));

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
        getContentPane().add(Button_hapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 640, 130, 40));

        Button_simpan.setBackground(new java.awt.Color(0,0,0,0));
        Button_simpan.setBorder(null);
        Button_simpan.setBorderPainted(false);
        Button_simpan.setContentAreaFilled(false);
        Button_simpan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Button_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_simpanActionPerformed(evt);
            }
        });
        getContentPane().add(Button_simpan, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 640, 130, 40));

        Label_id_pengguna.setBackground(new java.awt.Color(0,0,0,0));
        Label_id_pengguna.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        Label_id_pengguna.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(Label_id_pengguna, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 170, 500, 30));

        TextField_no_telp.setBackground(new java.awt.Color(0,0,0,0));
        TextField_no_telp.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_no_telp.setForeground(new java.awt.Color(0, 0, 0));
        TextField_no_telp.setBorder(null);
        getContentPane().add(TextField_no_telp, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 320, 500, 30));

        TextField_alamat.setBackground(new java.awt.Color(0,0,0,0));
        TextField_alamat.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_alamat.setForeground(new java.awt.Color(0, 0, 0));
        TextField_alamat.setBorder(null);
        getContentPane().add(TextField_alamat, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 400, 500, 30));

        TextField_username.setBackground(new java.awt.Color(0,0,0,0));
        TextField_username.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_username.setForeground(new java.awt.Color(0, 0, 0));
        TextField_username.setBorder(null);
        getContentPane().add(TextField_username, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 480, 490, 30));

        TextField_nama_pengguna.setBackground(new java.awt.Color(0,0,0,0));
        TextField_nama_pengguna.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextField_nama_pengguna.setForeground(new java.awt.Color(0, 0, 0));
        TextField_nama_pengguna.setBorder(null);
        getContentPane().add(TextField_nama_pengguna, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 240, 500, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Halaman_profile.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 840));

        setSize(new java.awt.Dimension(1455, 851));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Button_kembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_kembaliActionPerformed
        halaman_pengaturan halaman1 = new halaman_pengaturan();
        halaman1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Button_kembaliActionPerformed

    private void Button_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_simpanActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda Yakin Ingin Mengganti Data Akun Anda?", "Konfirmasi Update", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String updatedNamaUser = TextField_nama_pengguna.getText();
            String updatedNoTelp = TextField_no_telp.getText();
            String updatedUserAddress = TextField_alamat.getText();
            String updatedUsername = TextField_username.getText();
            String idPenggunaToUpdate = Label_id_pengguna.getText();

            try (Connection connection = Koneksi.Koneksi_database.configDB()) {
                String sql = "UPDATE pengguna SET nama_pengguna = ?, no_telp = ?, alamat = ?, username = ? WHERE id_pengguna = ?";
                try (PreparedStatement statement = connection.prepareStatement(sql)) {
                    statement.setString(1, updatedNamaUser);
                    statement.setString(2, updatedNoTelp);
                    statement.setString(3, updatedUserAddress);
                    statement.setString(4, updatedUsername);
                    statement.setString(5, idPenggunaToUpdate);

                    int rowsUpdated = statement.executeUpdate();

                    if (rowsUpdated > 0) {
                        JOptionPane.showMessageDialog(this, "Akun berhasil diperbarui");
                    } else {
                        JOptionPane.showMessageDialog(this, "Akun tidak ditemukan");
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gagal Memperbarui Akun");
            }
        } else {
        
        }
    }//GEN-LAST:event_Button_simpanActionPerformed

    private void Button_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_hapusActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda Yakin Ingin Menghapus Akun?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String idPenggunaToDelete = Label_id_pengguna.getText();

            try (Connection connection = Koneksi.Koneksi_database.configDB()) {
                String sql = "DELETE FROM pengguna WHERE id_pengguna = ?";
                try (PreparedStatement statement = connection.prepareStatement(sql)) {
                    statement.setString(1, idPenggunaToDelete);

                    int rowsDeleted = statement.executeUpdate();

                    if (rowsDeleted > 0) {
                        JOptionPane.showMessageDialog(this, "Akun berhasil dihapus");
                        new halaman_login().setVisible(true);
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Akun tidak ditemukan");
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gagal menghapus Akun");
            }
            
            
        } else {
            // Tindakan yang diambil jika pengguna mengklik tombol "Tidak" atau menutup dialog
            // Di sini, Anda dapat menambahkan tindakan tambahan atau tidak melakukan apa-apa
        }
    }//GEN-LAST:event_Button_hapusActionPerformed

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
            java.util.logging.Logger.getLogger(halaman_profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(halaman_profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(halaman_profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(halaman_profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new halaman_profile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_hapus;
    private javax.swing.JButton Button_kembali;
    private javax.swing.JButton Button_simpan;
    private javax.swing.JLabel Label_id_pengguna;
    private javax.swing.JTextField TextField_alamat;
    private javax.swing.JTextField TextField_nama_pengguna;
    private javax.swing.JTextField TextField_no_telp;
    private javax.swing.JTextField TextField_username;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
