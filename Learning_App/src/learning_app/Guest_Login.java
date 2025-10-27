package learning_app;
import java.sql.*;
import javax.swing.JOptionPane;
public class Guest_Login extends javax.swing.JFrame {
    static final String JDBC_URL = "jdbc:mysql://localhost:3306/learning_app";  
    static final String JDBC_USER = "root";  
    static final String JDBC_PASS = "12345678";  
    public Guest_Login() {
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Aparajita", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SIGN UP");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(140, 50, 210, 40);

        jLabel3.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("FULL NAME");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(50, 140, 140, 32);

        jTextField1.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jPanel1.add(jTextField1);
        jTextField1.setBounds(50, 170, 360, 30);

        jLabel4.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("USERNAME");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(50, 240, 160, 32);

        jTextField4.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jPanel1.add(jTextField4);
        jTextField4.setBounds(50, 490, 360, 30);

        jTextField2.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jPanel1.add(jTextField2);
        jTextField2.setBounds(50, 270, 360, 30);

        jLabel5.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("PASSWORD");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(50, 340, 150, 32);

        jLabel7.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("MOBILE NO.");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(50, 440, 150, 32);

        jTextField3.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jPanel1.add(jTextField3);
        jTextField3.setBounds(50, 390, 360, 30);

        jButton1.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jButton1.setText("SIGN UP");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(150, 570, 160, 30);

        jLabel1.setFont(new java.awt.Font("Aparajita", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/learning_app/guest_page-0001.jpg"))); // NOI18N
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 0, 470, 730);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 471, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 637, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        insertUser();
        this.dispose();
        Main_Login1 ml = new Main_Login1();
        ml.show();
    }//GEN-LAST:event_jButton1ActionPerformed
    private void insertUser() {
        String full_name = jTextField1.getText();
        String username = jTextField2.getText();
        String password = jTextField3.getText();
        String mobileNumber = jTextField4.getText();
        if(mobileNumber.length()!=10){
            JOptionPane.showMessageDialog(this,"Invalid Mobile No.");
        }
        if(mobileNumber.length()!=10){
            JOptionPane.showMessageDialog(this,"Invalid Mobile No.");
        }
        if (isUsernameTaken(username)) {
        JOptionPane.showMessageDialog(this, "Username already exists! Please choose another one.");
        return;
    }

    if (isMobileNumberTaken(mobileNumber)) {
        JOptionPane.showMessageDialog(this, "Mobile number already exists! Please use a different one.");
        return;
    }

        String insertSQL = "INSERT INTO register (full_name, username, password, mobile_number) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
             PreparedStatement stmt = conn.prepareStatement(insertSQL)) {

            if (conn != null) {
                JOptionPane.showMessageDialog(null, "Database connected successfully!");

                stmt.setString(1, full_name);
                stmt.setString(2, username);
                stmt.setString(3, password); 
                stmt.setString(4, mobileNumber);

                int rowsInserted = stmt.executeUpdate();

                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(null, "User registered successfully!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: Unable to register user. " + e.getMessage());
        }
    }
    private boolean isUsernameTaken(String username) {
    String query = "SELECT COUNT(*) FROM register WHERE username = ?";
    try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, username);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
    private boolean isMobileNumberTaken(String mobileNumber) {
    String query = "SELECT COUNT(*) FROM register WHERE mobile_number = ?";
    try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, mobileNumber);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0; 
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Guest_Login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables

}
