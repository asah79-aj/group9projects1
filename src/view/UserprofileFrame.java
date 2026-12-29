/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import controller.CustomerNavigationController;

/**
 *
 * @author rosha
 */
public class UserprofileFrame extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UserprofileFrame.class.getName());

    /**
     * Creates new form UserprofileFrame
     */
        // Paste this block in place of your original constructor.
       // Paste this block in place of your original constructor.
    private final java.util.prefs.Preferences store =
            java.util.prefs.Preferences.userNodeForPackage(UserprofileFrame.class)
                    .node("NexaCartProfileDemo");
    private final java.awt.Color hintColor = new java.awt.Color(74, 98, 131);
    private final java.awt.Color inputColor = new java.awt.Color(18, 48, 90);
    private String photoPath = "";
    private javax.swing.Icon originalAvatar;
public UserprofileFrame() {
    initComponents();

    // Keep the original default profile picture
    originalAvatar = photofuserLabel4.getIcon();

    setLocationRelativeTo(null);

    // Connect customer sidebar and header navigation
    connectCustomerNavigation();

    // Connect profile functionality
    new controller.UserProfileController(this);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelcenter = new javax.swing.JPanel();
        userdetailspaanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        yournamelabel = new javax.swing.JLabel();
        changephotobutton = new javax.swing.JButton();
        fullnamelabel = new javax.swing.JLabel();
        fullnametextfield = new javax.swing.JTextField();
        emailaddresslabel = new javax.swing.JLabel();
        emailaddresstextfield = new javax.swing.JTextField();
        phonenumberlabel = new javax.swing.JLabel();
        phonenumbertextfield = new javax.swing.JTextField();
        deliveryaaddresslabel = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        savechangesbutton = new javax.swing.JButton();
        cancelbutton = new javax.swing.JButton();
        photofuserLabel4 = new javax.swing.JLabel();
        removephotobutton = new javax.swing.JButton();
        myprofilelabel = new javax.swing.JLabel();
        sidepanel1 = new javax.swing.JPanel();
        Dashboardbutton1 = new javax.swing.JButton();
        productbutton1 = new javax.swing.JButton();
        Mycartbutton1 = new javax.swing.JButton();
        Wishlistbutton1 = new javax.swing.JButton();
        Ordersbutton1 = new javax.swing.JButton();
        Couponsbutton1 = new javax.swing.JButton();
        Profilebutton1 = new javax.swing.JButton();
        Settingsbutton1 = new javax.swing.JButton();
        Logoutbutton1 = new javax.swing.JButton();
        jCategoriesButton1 = new javax.swing.JButton();
        ReturnandrefundsButton1 = new javax.swing.JButton();
        headPanel4 = new javax.swing.JPanel();
        logoLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        searchField4 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        notificationButton1 = new javax.swing.JButton();
        AccountButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelcenter.setBackground(new java.awt.Color(227, 244, 255));
        jPanelcenter.setAutoscrolls(true);
        jPanelcenter.setPreferredSize(new java.awt.Dimension(649, 639));
        jPanelcenter.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userdetailspaanel.setBackground(new java.awt.Color(255, 255, 255));
        userdetailspaanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        userdetailspaanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        userdetailspaanel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 19, -1, 58));

        yournamelabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        yournamelabel.setForeground(new java.awt.Color(18, 48, 90));
        yournamelabel.setText("Your Name");
        userdetailspaanel.add(yournamelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, -1, -1));

        changephotobutton.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        changephotobutton.setForeground(new java.awt.Color(11, 111, 214));
        changephotobutton.setText("Change photo");
        changephotobutton.setBorderPainted(false);
        changephotobutton.setContentAreaFilled(false);
        userdetailspaanel.add(changephotobutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, -1, -1));

        fullnamelabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        fullnamelabel.setForeground(new java.awt.Color(18, 48, 90));
        fullnamelabel.setText("Full Name");
        userdetailspaanel.add(fullnamelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 97, 76, 29));

        fullnametextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fullnametextfield.setForeground(new java.awt.Color(74, 98, 131));
        fullnametextfield.setText("  Full Name");
        fullnametextfield.setAutoscrolls(false);
        fullnametextfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        fullnametextfield.addActionListener(this::fullnametextfieldActionPerformed);
        userdetailspaanel.add(fullnametextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 126, 275, 39));

        emailaddresslabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        emailaddresslabel.setForeground(new java.awt.Color(18, 48, 90));
        emailaddresslabel.setText("Email Address");
        userdetailspaanel.add(emailaddresslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 165, 100, 29));

        emailaddresstextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        emailaddresstextfield.setForeground(new java.awt.Color(74, 98, 131));
        emailaddresstextfield.setText(" Email Address");
        emailaddresstextfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        userdetailspaanel.add(emailaddresstextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 194, 275, 39));

        phonenumberlabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        phonenumberlabel.setForeground(new java.awt.Color(18, 48, 90));
        phonenumberlabel.setText("Phone Number");
        userdetailspaanel.add(phonenumberlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 232, 110, 29));

        phonenumbertextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        phonenumbertextfield.setForeground(new java.awt.Color(74, 98, 131));
        phonenumbertextfield.setText(" Phone Number");
        phonenumbertextfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        userdetailspaanel.add(phonenumbertextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 261, 275, 39));

        deliveryaaddresslabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        deliveryaaddresslabel.setForeground(new java.awt.Color(18, 48, 90));
        deliveryaaddresslabel.setText("Delivery Address");
        userdetailspaanel.add(deliveryaaddresslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 300, 120, 29));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(74, 98, 131));
        jTextField1.setText(" Delivery Address");
        jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        userdetailspaanel.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 329, 275, 39));

        savechangesbutton.setBackground(new java.awt.Color(34, 181, 255));
        savechangesbutton.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        savechangesbutton.setForeground(new java.awt.Color(18, 48, 90));
        savechangesbutton.setText("Save Changes");
        savechangesbutton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(34, 181, 255), 1, true));
        savechangesbutton.addActionListener(this::savechangesbuttonActionPerformed);
        userdetailspaanel.add(savechangesbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 380, 99, 39));

        cancelbutton.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        cancelbutton.setForeground(new java.awt.Color(18, 48, 90));
        cancelbutton.setText("Cancel");
        cancelbutton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        cancelbutton.addActionListener(this::cancelbuttonActionPerformed);
        userdetailspaanel.add(cancelbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 380, 69, 39));

        photofuserLabel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        userdetailspaanel.add(photofuserLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 100, 80));

        removephotobutton.setText("Remove photo");
        removephotobutton.setBorder(null);
        userdetailspaanel.add(removephotobutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 80, -1, -1));

        jPanelcenter.add(userdetailspaanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 87, 590, 480));

        myprofilelabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 24)); // NOI18N
        myprofilelabel.setForeground(new java.awt.Color(18, 48, 90));
        myprofilelabel.setText("My Profile");
        jPanelcenter.add(myprofilelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 39, 150, 39));

        getContentPane().add(jPanelcenter, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, 650, 639));

        sidepanel1.setBackground(new java.awt.Color(255, 255, 255));
        sidepanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        sidepanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Dashboardbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Dashboardbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of dashoard or house.jpeg"))); // NOI18N
        Dashboardbutton1.setText("Dashboard");
        Dashboardbutton1.setBorder(null);
        Dashboardbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sidepanel1.add(Dashboardbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 150, 39));

        productbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        productbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of products.jpeg"))); // NOI18N
        productbutton1.setText("Product");
        productbutton1.setBorder(null);
        productbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        productbutton1.addActionListener(this::productbutton1ActionPerformed);
        sidepanel1.add(productbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 150, 39));

        Mycartbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Mycartbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of cart.jpeg"))); // NOI18N
        Mycartbutton1.setText("My cart");
        Mycartbutton1.setBorder(null);
        Mycartbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sidepanel1.add(Mycartbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 150, 39));

        Wishlistbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Wishlistbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of wishlist.jpeg"))); // NOI18N
        Wishlistbutton1.setText("Wishlist");
        Wishlistbutton1.setBorder(null);
        Wishlistbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Wishlistbutton1.addActionListener(this::Wishlistbutton1ActionPerformed);
        sidepanel1.add(Wishlistbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 150, 39));

        Ordersbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Ordersbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of orders.jpeg"))); // NOI18N
        Ordersbutton1.setText("Orders");
        Ordersbutton1.setBorder(null);
        Ordersbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sidepanel1.add(Ordersbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 150, 39));

        Couponsbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Couponsbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of coupons.jpeg"))); // NOI18N
        Couponsbutton1.setText("Coupons");
        Couponsbutton1.setBorder(null);
        Couponsbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Couponsbutton1.addActionListener(this::Couponsbutton1ActionPerformed);
        sidepanel1.add(Couponsbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 150, 39));

        Profilebutton1.setBackground(new java.awt.Color(51, 204, 255));
        Profilebutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Profilebutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/account_icon_20x20.png"))); // NOI18N
        Profilebutton1.setText("Profile");
        Profilebutton1.setBorder(null);
        Profilebutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Profilebutton1.addActionListener(this::Profilebutton1ActionPerformed);
        sidepanel1.add(Profilebutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 150, 40));

        Settingsbutton1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Settingsbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of setting.jpeg"))); // NOI18N
        Settingsbutton1.setText("Settings");
        Settingsbutton1.setBorder(null);
        Settingsbutton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Settingsbutton1.addActionListener(this::Settingsbutton1ActionPerformed);
        sidepanel1.add(Settingsbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 150, 39));

        Logoutbutton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Logoutbutton1.setForeground(new java.awt.Color(255, 102, 0));
        Logoutbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of logout.jpeg"))); // NOI18N
        Logoutbutton1.setText("Logout");
        Logoutbutton1.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(255, 102, 0), null));
        sidepanel1.add(Logoutbutton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 591, 150, 48));

        jCategoriesButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jCategoriesButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Categories.png"))); // NOI18N
        jCategoriesButton1.setText("Categories");
        jCategoriesButton1.setBorder(null);
        jCategoriesButton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sidepanel1.add(jCategoriesButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 150, 39));

        ReturnandrefundsButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ReturnandrefundsButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/returns_refunds_icon_15x15.png"))); // NOI18N
        ReturnandrefundsButton1.setText("Return and refunds");
        ReturnandrefundsButton1.setBorder(null);
        ReturnandrefundsButton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sidepanel1.add(ReturnandrefundsButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 150, 39));

        getContentPane().add(sidepanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 160, 639));

        headPanel4.setBackground(new java.awt.Color(255, 255, 255));
        headPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        headPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logoLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/logo_154x50.png"))); // NOI18N
        logoLabel4.setRequestFocusEnabled(false);
        headPanel4.add(logoLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 2, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of search.jpeg"))); // NOI18N
        jLabel2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        headPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 37, -1));

        searchField4.setText("             Search for products,brands and more");
        searchField4.addActionListener(this::searchField4ActionPerformed);
        headPanel4.add(searchField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(216, 8, 333, 40));
        headPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(798, 43, -1, -1));

        notificationButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/WhatsApp Image 2026-12-15 at 8.03.33 PM.jpeg"))); // NOI18N
        notificationButton1.addActionListener(this::notificationButton1ActionPerformed);
        headPanel4.add(notificationButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, 38, 32));

        AccountButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/account_icon_20x20.png"))); // NOI18N
        AccountButton1.addActionListener(this::AccountButton1ActionPerformed);
        headPanel4.add(AccountButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 10, 35, 35));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/icon of cart.jpeg"))); // NOI18N
        jButton3.addActionListener(this::jButton3ActionPerformed);
        headPanel4.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 35, 35));

        getContentPane().add(headPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 60));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void fullnametextfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullnametextfieldActionPerformed
        // TODO aemailaddresstextfield.requestFocusInWindow();
   
    }//GEN-LAST:event_fullnametextfieldActionPerformed

    private void savechangesbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_savechangesbuttonActionPerformed

    }//GEN-LAST:event_savechangesbuttonActionPerformed

    private void cancelbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelbuttonActionPerformed
    }//GEN-LAST:event_cancelbuttonActionPerformed

    private void productbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productbutton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_productbutton1ActionPerformed

    private void Wishlistbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Wishlistbutton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Wishlistbutton1ActionPerformed

    private void Couponsbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Couponsbutton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Couponsbutton1ActionPerformed

    private void Profilebutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Profilebutton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Profilebutton1ActionPerformed

    private void Settingsbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Settingsbutton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Settingsbutton1ActionPerformed

    private void searchField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchField4ActionPerformed

    private void notificationButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_notificationButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_notificationButton1ActionPerformed

    private void AccountButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AccountButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AccountButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new UserprofileFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AccountButton1;
    private javax.swing.JButton Couponsbutton1;
    private javax.swing.JButton Dashboardbutton1;
    private javax.swing.JButton Logoutbutton1;
    private javax.swing.JButton Mycartbutton1;
    private javax.swing.JButton Ordersbutton1;
    private javax.swing.JButton Profilebutton1;
    private javax.swing.JButton ReturnandrefundsButton1;
    private javax.swing.JButton Settingsbutton1;
    private javax.swing.JButton Wishlistbutton1;
    private javax.swing.JButton cancelbutton;
    private javax.swing.JButton changephotobutton;
    private javax.swing.JLabel deliveryaaddresslabel;
    private javax.swing.JLabel emailaddresslabel;
    private javax.swing.JTextField emailaddresstextfield;
    private javax.swing.JLabel fullnamelabel;
    private javax.swing.JTextField fullnametextfield;
    private javax.swing.JPanel headPanel4;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jCategoriesButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanelcenter;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel logoLabel4;
    private javax.swing.JLabel myprofilelabel;
    private javax.swing.JButton notificationButton1;
    private javax.swing.JLabel phonenumberlabel;
    private javax.swing.JTextField phonenumbertextfield;
    private javax.swing.JLabel photofuserLabel4;
    private javax.swing.JButton productbutton1;
    private javax.swing.JButton removephotobutton;
    private javax.swing.JButton savechangesbutton;
    private javax.swing.JTextField searchField4;
    private javax.swing.JPanel sidepanel1;
    private javax.swing.JPanel userdetailspaanel;
    private javax.swing.JLabel yournamelabel;
    // End of variables declaration//GEN-END:variables
// DISPLAY LOGGED-IN USER DETAILS
public void displayUserDetails(model.User user) {

    if (user == null) {
        return;
    }

    fullnametextfield.setText(user.getFullName());
    emailaddresstextfield.setText(user.getEmail());
    phonenumbertextfield.setText(user.getPhone());

    jTextField1.setText(
            user.getDeliveryAddress() == null
            ? ""
            : user.getDeliveryAddress()
    );

    yournamelabel.setText(user.getFullName());

    // UPDATE PROFILE HEADING
    myprofilelabel.setText("My Profile");
}

// GET CHANGE PHOTO BUTTON
public javax.swing.JButton getChangePhotoButton() {
    return changephotobutton;
}

// GET PROFILE PHOTO WIDTH
public int getProfilePhotoWidth() {
    return photofuserLabel4.getWidth();
}

// GET PROFILE PHOTO HEIGHT
public int getProfilePhotoHeight() {
    return photofuserLabel4.getHeight();
}
// DISPLAY PROFILE PHOTO
public void displayProfilePhoto(javax.swing.Icon image) {
    photofuserLabel4.setText("");
    photofuserLabel4.setIcon(image);
}

// GET REMOVE PHOTO BUTTON
public javax.swing.JButton getRemovePhotoButton() {
    return removephotobutton;
}

// GET DEFAULT PROFILE PHOTO
public javax.swing.Icon getDefaultProfilePhoto() {
    return originalAvatar;
}
// GET PROFILE TEXT FIELD VALUES
public String getFullName() {
    return fullnametextfield.getText().trim();
}

public String getEmail() {
    return emailaddresstextfield.getText().trim();
}

public String getPhone() {
    return phonenumbertextfield.getText().trim();
}

public String getDeliveryAddress() {
    return jTextField1.getText().trim();
}

// GET SAVE BUTTON
public javax.swing.JButton getSaveChangesButton() {
    return savechangesbutton;
}

// GET CANCEL BUTTON
public javax.swing.JButton getCancelButton() {
    return cancelbutton;
}
private void connectCustomerNavigation() {

    new CustomerNavigationController(
        this,
        Dashboardbutton1,
        jCategoriesButton1,
        productbutton1,
        Mycartbutton1,
        Wishlistbutton1,
        Ordersbutton1,
        Couponsbutton1,
        ReturnandrefundsButton1,
        Profilebutton1,
        Settingsbutton1,
        Logoutbutton1,
        notificationButton1,
        AccountButton1,
        jButton3
    );
}
}