
package learning_app;

public class ProgressBar extends javax.swing.JFrame {

    public ProgressBar() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        percent = new javax.swing.JLabel();
        loading = new javax.swing.JLabel();
        progressbar = new javax.swing.JProgressBar();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(960, 630));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        percent.setText("         .......");
        getContentPane().add(percent, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 520, 60, 40));

        loading.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        loading.setForeground(new java.awt.Color(255, 255, 255));
        loading.setText("Loading");
        getContentPane().add(loading, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 190, 30));
        getContentPane().add(progressbar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 530, 283, 25));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/learning_app/brain-7486707_1280.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -30, 1100, 630));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ProgressBar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    public javax.swing.JLabel loading;
    public javax.swing.JLabel percent;
    public javax.swing.JProgressBar progressbar;
    // End of variables declaration//GEN-END:variables
}
