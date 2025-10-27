package learning_app;
import java.sql.*;
import javax.swing.JOptionPane;
public class quiz5 extends javax.swing.JFrame {
    static final String JDBC_URL = "jdbc:mysql://localhost:3306/learning_app";  
    static final String JDBC_USER = "root";  // Your MySQL username
    static final String JDBC_PASS = "12345678";  // Your MySQL password
String user1=Main_Login1.usern;   
String q1="QUIZ4";
    int count=0;
int current=0;
String choice;
 String[] questions = {
        "Following code will result in: float num = 5/0;",
        "What happens during execution if an negative value is used for an array index?",
        "What method of an Exception object returns a messsage string?",
        "A method must do-either of two things with a checked exception. What are those two things?",
        "MethodX might encounter an IOException or an AWTException, but handles neither, how should the header for methodX() be written?",
        "What method of an Exception object prints a list of methods that were called before the exception was thrown?",
        "Which statement is FALSE about the try{} block?",
        "Both class Error and class Exception are children of this parent:",
        "What type of exception is thrown by parseInt() if it gets illegal data?",
        "When is a finally{} block executed?"
    };
    String[][] choices = {
        {"Compilation error: Divisions must be in a try block", "Compilation error: DivideByZeroException", "Runtime Exception", "No error: a is NaN"},
        {"An IndexOutOfBoundsException is thrown", "A NumberFormatException is thrown", "The first slot of the array is used", "This is an error, so the program immediately terminates no matter what"},
        {"getError()","getMesage()","printMesage()","traceMessage()"},
        {"(1) Ignore the exception, or (2) check the exception","(1) Handle the exception in a catch{} block, or (2) return the exception to the sender","(1) Handle te exception in catch {} block, or (2) throw the exception to the method that called this method.","(1) Handle the exception in catch{} block, or (2) handle the exception in a try{} block."},
        {"..methodX(..)throws IOException, AWTException","..methodX(..)throws IOException or AWTException","..methodX(..)throws IOException throws AWTException","..methodX(..)throws (IOException, AWTException)"},
        {"printError()","getMessage()","printStackTrace()","Stracetack()"},
        {"Some of the statements in try{} block will never throw an exception","The statements in a try{} block may throw several types of exception","The statements in  a try{} block cannot include a loop","The try{} block must be before the catch{} blocks"},
        {"Throwable","Catchable","Runable","Program"},
        {"ArithmeticException","RunTimeException","NumberFormatException","NumberError"},
        {"Only when an unhandled exception is thrown in a try{} block","Only when any exception is thrown in a try{} block.","Always after execution has left a try{} block, no matter for what reason.","16 bits"}
    };

    public quiz5() {
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        jButton2.setVisible(false);
        jButton3.setVisible(false);
        setdata();jButton2.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();
        jRadioButton4 = new javax.swing.JRadioButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 490, 70));

        jRadioButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jRadioButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 470, 30));

        jRadioButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jRadioButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 470, 30));

        jRadioButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jRadioButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 470, 30));

        jRadioButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jRadioButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 470, 30));

        jButton1.setText("NEXT");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 290, -1, -1));

        jButton2.setText("RESULT");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 290, -1, -1));

        jButton3.setText("RESTART");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 290, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 510, 330));

        jButton4.setText("Exit");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, 70, 20));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/learning_app/istockphoto-1005771222-612x612.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 560, 380));

        pack();
    }// </editor-fold>//GEN-END:initComponents
public void setdata()
{if (current < questions.length) {
            jLabel2.setText(questions[current]);
            jRadioButton1.setText(choices[current][0]);
            jRadioButton2.setText(choices[current][1]);
            jRadioButton3.setText(choices[current][2]);
            jRadioButton4.setText(choices[current][3]);
        }
}
public void selected(String s)
{
    choice = s;
}
public void check()
{
        if(current == 0)
        {
            if (choice.equals(choices[current][0])) {
                count = count + 1;
            }
        }
        if(current == 1)
        {
            if (choice.equals(choices[current][2])) {
                count = count + 1;
            }
        }
        if(current == 2)
        {
            if (choice.equals(choices[current][1])) {
                count = count + 1;
            }
        }
        if(current == 3)
        {
            if (choice.equals(choices[current][2])) {
                count = count + 1;
            }
        }
        if(current == 4)
        {
            if (choice.equals(choices[current][0])) {
                count = count + 1;
            }
        }
        if(current == 5)
        {
            if (choice.equals(choices[current][2])) {
                count = count + 1;
            }
        }
        if(current == 6)
        {
            if (choice.equals(choices[current][2])) {
                count = count + 1;
            }
        }
        if(current == 7)
        {
            if (choice.equals(choices[current][0])) {
                count = count + 1;
            }
        }
        if(current == 8)
        {
            if (choice.equals(choices[current][2])) {
                count = count + 1;
            }
        }
        if(current == 9)
        {
            if (choice.equals(choices[current][3])) {
                count = count + 1;
            }
        }
}
    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        selected(jRadioButton2.getText());
    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        selected(jRadioButton1.getText());
    }//GEN-LAST:event_jRadioButton1ActionPerformed

    private void jRadioButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton3ActionPerformed
        selected(jRadioButton3.getText());
    }//GEN-LAST:event_jRadioButton3ActionPerformed

    private void jRadioButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton4ActionPerformed
        selected(jRadioButton4.getText());
    }//GEN-LAST:event_jRadioButton4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        check();
        current++;
        jRadioButton1.setSelected(false);
        jRadioButton2.setSelected(false);
        jRadioButton3.setSelected(false);
        jRadioButton4.setSelected(false);
        setdata();
        if (current >= questions.length)
        {   jButton2.setVisible(true);
            jButton1.setEnabled(false);
            jButton2.setText("RESULT");
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        
        jLabel2.setText("Your Score " + count);
        this.updateMarks(user1,q1,count); 
        jRadioButton1.setVisible(false);
        jRadioButton2.setVisible(false);
        jRadioButton3.setVisible(false);
        jRadioButton4.setVisible(false);
        jButton3.setVisible(true);
        current=0;
        count=0;
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        setdata();
        jRadioButton1.setVisible(true);
        jRadioButton2.setVisible(true);
        jRadioButton3.setVisible(true);
        jRadioButton4.setVisible(true);
        jButton1.setVisible(true);
        jButton1.setEnabled(true);
        jButton2.setVisible(false);
        jButton3.setVisible(false);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        this.dispose();
        quiz o1 = new quiz();
        o1.show();
    }//GEN-LAST:event_jButton4ActionPerformed
    private void updateMarks(String user1, String q1, int count) {
        String username = user1;
        String quizName=q1;
        int newMarks = count;
        String selectSQL = "SELECT marks FROM quiz_results WHERE username = ? AND quiz_name = ?";
        String insertSQL = "INSERT INTO quiz_results (username, quiz_name, marks) VALUES (?, ?, ?)";
        String updateSQL = "UPDATE quiz_results SET marks = ? WHERE username = ? AND quiz_name = ?";

        try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
             PreparedStatement selectStmt = conn.prepareStatement(selectSQL);
             PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
             PreparedStatement updateStmt = conn.prepareStatement(updateSQL)) {

            // Check current marks for the username and quiz
            selectStmt.setString(1, username);
            selectStmt.setString(2, quizName);

            try (ResultSet rs = selectStmt.executeQuery()) {
                if (rs.next()) {
                    int existingMarks = rs.getInt("marks");
                    // Compare with new marks
                    if (newMarks > existingMarks) {
                        // Update marks in the database
                        updateStmt.setInt(1, newMarks);
                        updateStmt.setString(2, username);
                        updateStmt.setString(3, quizName);
                        updateStmt.executeUpdate();
                        //JOptionPane.showMessageDialog(null, "Marks updated to : "+newMarks);
                    } else {
                        //System.out.println("No update needed. Existing marks: " + existingMarks + ", New marks: " + newMarks);
                    }
                } else {
                    // Insert new marks if no entry exists
                    insertStmt.setString(1, username);
                    insertStmt.setString(2, quizName);
                    insertStmt.setInt(3, newMarks);
                    insertStmt.executeUpdate();
                    //System.out.println("New marks inserted: " + newMarks);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("Error managing quiz marks: " + e.getMessage());
        }
    }
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new quiz5().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    // End of variables declaration//GEN-END:variables
}
