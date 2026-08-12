/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package load;

import gestion.securite;

/**
 *
 * @author DX
 */
public class lod extends javax.swing.JFrame {

    /**
     * Creates new form lod
     */
    public lod() {
        initComponents();
    }

    public void doTask(String taskName,  int progress) 
           
     throws Exception {
        
           jLabel2.setText(taskName);
           
           Thread.sleep(1000);
           
           pro.setValue(progress);
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        pro = new javax.swing.JProgressBar();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/Annotation 2024-11-27 142346.png"))); // NOI18N
        jLabel1.setFocusable(false);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -30, 490, 390));

        pro.setBackground(new java.awt.Color(0, 0, 102));
        pro.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        pro.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        getContentPane().add(pro, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 460, 20));

        jLabel2.setFont(new java.awt.Font("Imprint MT Shadow", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Etat");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 340, 210, 30));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened


        new Thread(new Runnable(){
    @Override
    
    public void run() {
        
        
       try
       {
          
           doTask("connection encours" , 10);
            doTask("chargement à 10%  " , 20);
            doTask("chargement à 20%  " , 30);
            doTask("chargement à 30%  " , 40);
            doTask("chargement à 40%    " , 50);
            doTask(" chargement 50% " , 60);
            doTask("chargement à 60%   " , 70);
            doTask("chargement à 70%   " , 80);
            doTask("chargement à  80%    " , 90);
            doTask("chargement à 90%    " , 100);
            doTask("chargement à 100 %   " , 110);
            doTask("Terminer  " , 100);
           
            dispose();
            
          securite s = new securite();
           s.setVisible(true);
            
           
       } 
        
       catch(Exception e){
           e.printStackTrace();
       }
        
    }
    
}).start();


    }//GEN-LAST:event_formWindowOpened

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
            java.util.logging.Logger.getLogger(lod.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(lod.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(lod.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(lod.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new lod().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JProgressBar pro;
    // End of variables declaration//GEN-END:variables
}
