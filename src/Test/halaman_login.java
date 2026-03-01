package Test;

import javax.swing.JFrame;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import java.sql.DriverManager;


public class halaman_login extends javax.swing.JFrame {

    public static String id_pengguna = "", nama_pengguna = "", no_telp = "", alamat = "", username = "", password = ""; 
    static boolean updateUserData(String updatedNamaUser, String updatedNoTelp, String updatedUserAddress, String updatedUsername, String updatedPassword) {
        throw new UnsupportedOperationException("Not supported yet.");
    }        

    static String getText() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void FungsiLogin(){
        
        String enteredUsername = TextFieldUsername.getText();
        String enteredPassword = new String(PasswordField.getPassword());

        try {
            Connection connection = Koneksi.Koneksi_database.configDB();
            String sql = "SELECT * FROM pengguna WHERE username = ? AND password =password (?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, enteredUsername);
            statement.setString(2, enteredPassword);

            // Eksekusi query
            ResultSet result = statement.executeQuery();

            if (result.next()) {
            // Autentikasi berhasil
                JOptionPane.showMessageDialog(this, "Selamat! Anda Berhasil Login.");
        
        
                this.id_pengguna = result.getString("id_pengguna");
                this.nama_pengguna = result.getString("nama_pengguna");
        
                this.no_telp = result.getString("no_telp");
                this.alamat = result.getString("alamat");
                this.username = result.getString("username");
                this.password = result.getString("password");
        
                new halaman_dashboard().setVisible(true);
                this.dispose();
        
            } else {
            JOptionPane.showMessageDialog(this, "Maaf! Anda Password atau Username Anda Salah.");
      
            TextFieldUsername.setText("");
            PasswordField.setText("");
        
        
        }

        connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
            // Tampilkan pesan kesalahan koneksi ke database.
        }
      

    }

    public static String idpengguna() {
         
        try {
            Connection conn = (Connection) Koneksi.Koneksi_database.configDB();
            Statement st = conn.createStatement();
            ResultSet res = st.executeQuery("SELECT * FROM pengguna WHERE username = '"+username+"'");
            if (res.next()) {
                   return res.getString("id_pengguna");
            }
        } catch (SQLException ex){
           
        }
        return "null";
    }
   
    public static String namaUser;


  
    public halaman_login() {
        initComponents();
        this.closed_eyeicon.setVisible(false);
        
        setExtendedState(JFrame.MAXIMIZED_HORIZ);
        setVisible(true);
        setResizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TextFieldUsername = new javax.swing.JTextField();
        PasswordField = new javax.swing.JPasswordField();
        ButtonDaftar = new javax.swing.JButton();
        ButtonLupaPassword = new javax.swing.JButton();
        ButtonMasuk = new javax.swing.JButton();
        closed_eyeicon = new javax.swing.JLabel();
        opened_eyeicon = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TextFieldUsername.setBackground(new java.awt.Color(0,0,0,0)
        );
        TextFieldUsername.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        TextFieldUsername.setForeground(new java.awt.Color(0, 0, 0));
        TextFieldUsername.setBorder(null);
        TextFieldUsername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextFieldUsernameActionPerformed(evt);
            }
        });
        TextFieldUsername.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TextFieldUsernameKeyPressed(evt);
            }
        });
        getContentPane().add(TextFieldUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 400, 380, 40));

        PasswordField.setBackground(new java.awt.Color(0,0,0,1));
        PasswordField.setFont(new java.awt.Font("Cambria", 0, 20)); // NOI18N
        PasswordField.setForeground(new java.awt.Color(0, 0, 0));
        PasswordField.setBorder(null);
        PasswordField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PasswordFieldKeyPressed(evt);
            }
        });
        getContentPane().add(PasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 500, 380, 40));

        ButtonDaftar.setBackground(new java.awt.Color(0,0,0,0));
        ButtonDaftar.setBorder(null);
        ButtonDaftar.setContentAreaFilled(false);
        ButtonDaftar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ButtonDaftar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonDaftarActionPerformed(evt);
            }
        });
        getContentPane().add(ButtonDaftar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 720, 200, 60));

        ButtonLupaPassword.setBackground(new java.awt.Color(0,0,0,0));
        ButtonLupaPassword.setBorder(null);
        ButtonLupaPassword.setContentAreaFilled(false);
        ButtonLupaPassword.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ButtonLupaPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonLupaPasswordActionPerformed(evt);
            }
        });
        getContentPane().add(ButtonLupaPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 570, 120, 20));

        ButtonMasuk.setBackground(new java.awt.Color(0,0,0,0));
        ButtonMasuk.setBorder(null);
        ButtonMasuk.setContentAreaFilled(false);
        ButtonMasuk.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ButtonMasuk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonMasukActionPerformed(evt);
            }
        });
        getContentPane().add(ButtonMasuk, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 620, 200, 60));

        closed_eyeicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/closed_eyeicon.png"))); // NOI18N
        closed_eyeicon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        closed_eyeicon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                closed_eyeiconMouseClicked(evt);
            }
        });
        getContentPane().add(closed_eyeicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 500, -1, -1));

        opened_eyeicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/opened_eyeicon.png"))); // NOI18N
        opened_eyeicon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opened_eyeicon.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                opened_eyeiconAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        opened_eyeicon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                opened_eyeiconMouseClicked(evt);
            }
        });
        getContentPane().add(opened_eyeicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 480, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Figma/Halaman_login.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1454, 877));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void TextFieldUsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldUsernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldUsernameActionPerformed

    private void opened_eyeiconAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_opened_eyeiconAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_opened_eyeiconAncestorAdded

    private void opened_eyeiconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_opened_eyeiconMouseClicked
        closed_eyeicon.setVisible(true);
        opened_eyeicon.setVisible(false);
        PasswordField.setEchoChar((char)0);
    }//GEN-LAST:event_opened_eyeiconMouseClicked

    private void ButtonMasukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonMasukActionPerformed
        FungsiLogin();
    }//GEN-LAST:event_ButtonMasukActionPerformed

    private void ButtonLupaPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonLupaPasswordActionPerformed
        popup_lupapassword halaman1 = new popup_lupapassword();
        halaman1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButtonLupaPasswordActionPerformed

    private void ButtonDaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonDaftarActionPerformed
        popup_register halaman2 = new popup_register();
        halaman2.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButtonDaftarActionPerformed

    private void closed_eyeiconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closed_eyeiconMouseClicked
        opened_eyeicon.setVisible(true);
        closed_eyeicon.setVisible(false);
        PasswordField.setEchoChar('*');
    }//GEN-LAST:event_closed_eyeiconMouseClicked

    private void PasswordFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PasswordFieldKeyPressed
        if(evt.getKeyCode() == evt.VK_ENTER){
            FungsiLogin();// TODO add your handling code here:
        }
    }//GEN-LAST:event_PasswordFieldKeyPressed

    private void TextFieldUsernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TextFieldUsernameKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldUsernameKeyPressed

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
            java.util.logging.Logger.getLogger(halaman_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(halaman_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(halaman_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(halaman_login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new halaman_login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonDaftar;
    private javax.swing.JButton ButtonLupaPassword;
    private javax.swing.JButton ButtonMasuk;
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JTextField TextFieldUsername;
    private javax.swing.JLabel closed_eyeicon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel opened_eyeicon;
    // End of variables declaration//GEN-END:variables
}
