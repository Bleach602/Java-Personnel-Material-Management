/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gestion;
import gestion.Gestion;
//import gestion.existat;
import gestion.formation;
import gestion.perso;
import gestion.stagiare;
import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import static java.awt.image.ImageObserver.HEIGHT;
import java.io.File;
import java.sql.*;
import java.text.MessageFormat;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
/**
 *
 * @author 1saComputer
 */
public class Materiel extends javax.swing.JFrame {

   Gestion con = new Gestion();
   ResultSet Rs;
   Statement stm;
   PreparedStatement pst;
   
   DefaultTableModel model = new DefaultTableModel();
   
    public Materiel() {
        initComponents();
        
        model.addColumn(" Id ");
        model.addColumn("Type_materiel ");
        model.addColumn(" Nom_materiel");
        model.addColumn("Quantite_materiel");
        model.addColumn(" Marque/Modèle ");
        model.addColumn(" Amortissement");
        model.addColumn(" Etat_fonc "); 
        model.addColumn(" Responsable "); 

        try{
            stm = con.obtenirconnecxion().createStatement();
            ResultSet Rs = stm.executeQuery("select sum(Quantite_mat_ex) from  existat");
            
            while(Rs.next()){
                String reste = Rs.getString("sum(Quantite_mat_ex)");
                jLabel2.setText("Quantite Global en stock " +reste );
            }
        }
        catch(Exception e){
            
        }
        
     jTable5.setModel(model);
          jButton34.setToolTipText("Procedure d'impression "
              + "1) cocher page 1/1"
              + "2) puis cliquer sur page Setup et prendre format A3 et cocher paysage"
              + "3) enfin mettre toute les marges à 0 " );
          
           JTableHeader header =  jTable5.getTableHeader();

        header.setBackground(Color.GREEN);
    }

    
 
    
     private void restauré(){
                     
try{
    model.setRowCount(0);
  stm = con.obtenirconnecxion().createStatement();
  ResultSet Rs = stm.executeQuery("Select * From  existat");
  
  
  while(Rs.next()){
      
     model.addRow(new Object[] {Rs.getInt("Id_ex") , Rs.getString("Type_mat_ex") ,Rs.getString("Nom_materiel_ex") ,Rs.getInt("Quantite_mat_ex") ,Rs.getString("Marque_ex") ,
     Rs.getString("Amortissement") ,Rs.getString("Etat_fonc_ex"),Rs.getString("Responsable_ex")});
  }
  
  try{
      stm = con.obtenirconnecxion().createStatement();
            ResultSet rs = stm.executeQuery("select sum(Quantite_mat_ex) from  existat");
            
            while(rs.next()){
                String reste = rs.getString("sum(Quantite_mat_ex)");
                jLabel2.setText("Quantite Global en stock " +reste );
            }
  }
    catch(Exception e){
        
    }
    
}

catch(Exception e){
    JOptionPane.showMessageDialog(null, "erreur ", "notification" , HEIGHT);
}
jTable5.setModel(model);
    }
     
    
     
     private void deplace(int i){
    
    try{
   jTextField27.setText(model.getValueAt(i, 0).toString());
   jComboBox4.setSelectedItem(model.getValueAt(i, 1).toString());
   jTextField34.setText(model.getValueAt(i, 2).toString());
   jTextField35.setText(model.getValueAt(i, 3).toString());
   jTextField36.setText(model.getValueAt(i, 4).toString());
   jTextField37.setText(model.getValueAt(i, 5).toString());
   jTextField38.setText(model.getValueAt(i, 6).toString());
   jTextField39.setText(model.getValueAt(i, 7).toString());
   
}
    catch(Exception e){
            System.err.println(e);
            JOptionPane.showMessageDialog(null, "erreur " + e.getLocalizedMessage());
            }
}
     
  public void clear(){
      jTextField27.setText("");
      jTextField34.setText("");
      jTextField35.setText(""); 
      jTextField36.setText("");
      jTextField37.setText("");
      jTextField38.setText("");
      jTextField39.setText("");
  }    
     
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        pncard5 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jTextField27 = new javax.swing.JTextField();
        jTextField34 = new javax.swing.JTextField();
        jTextField35 = new javax.swing.JTextField();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jTextField36 = new javax.swing.JTextField();
        jTextField37 = new javax.swing.JTextField();
        jTextField38 = new javax.swing.JTextField();
        jTextField39 = new javax.swing.JTextField();
        jPanel12 = new javax.swing.JPanel();
        jButton12 = new javax.swing.JButton();
        jButton31 = new javax.swing.JButton();
        jButton32 = new javax.swing.JButton();
        jButton33 = new javax.swing.JButton();
        jButton34 = new javax.swing.JButton();
        jButton35 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();
        jTextField40 = new javax.swing.JTextField();
        jRadioButton15 = new javax.swing.JRadioButton();
        jRadioButton16 = new javax.swing.JRadioButton();
        jRadioButton17 = new javax.swing.JRadioButton();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pncard5.setBackground(new java.awt.Color(0, 51, 153));

        jPanel11.setBackground(new java.awt.Color(255, 102, 0));

        jLabel40.setFont(new java.awt.Font("Lucida Calligraphy", 1, 36)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(242, 242, 242));
        jLabel40.setText("Gestion du Materiels");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(316, 316, 316)
                .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel40, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jLabel41.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(242, 242, 242));
        jLabel41.setText("Id");

        jLabel42.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(242, 242, 242));
        jLabel42.setText("Type de Materiel");

        jLabel43.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(242, 242, 242));
        jLabel43.setText("Nom Materiel");

        jLabel44.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(242, 242, 242));
        jLabel44.setText("Quantite");

        jTextField27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jTextField34.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jTextField35.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField35.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField35ActionPerformed(evt);
            }
        });

        jLabel45.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(242, 242, 242));
        jLabel45.setText("Marque/ Modèle");

        jLabel46.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(242, 242, 242));
        jLabel46.setText("Amortissemnt");

        jLabel47.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(242, 242, 242));
        jLabel47.setText("Etat de fonctionnement");

        jLabel48.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(242, 242, 242));
        jLabel48.setText("Responsable");

        jTextField36.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField36.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jTextField36MouseEntered(evt);
            }
        });

        jTextField37.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jTextField38.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jTextField39.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jPanel12.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jButton12.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/b_usradd.png"))); // NOI18N
        jButton12.setText("Ajouter");
        jButton12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jButton31.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jButton31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/minus.png"))); // NOI18N
        jButton31.setText("Supprimmer");
        jButton31.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton31.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton31ActionPerformed(evt);
            }
        });

        jButton32.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jButton32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/b_edit.png"))); // NOI18N
        jButton32.setText("Modifier");
        jButton32.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton32.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton32ActionPerformed(evt);
            }
        });

        jButton33.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jButton33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/ajax_clock_small.gif"))); // NOI18N
        jButton33.setText("Actualiser");
        jButton33.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton33.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton33ActionPerformed(evt);
            }
        });

        jButton34.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jButton34.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/b_print.png"))); // NOI18N
        jButton34.setText("Imprimmer");
        jButton34.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton34.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton34ActionPerformed(evt);
            }
        });

        jButton35.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jButton35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/b_engine.png"))); // NOI18N
        jButton35.setText("Vider la Table");
        jButton35.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton35.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton35ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jButton31, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(jButton32, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jButton33, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jButton34, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton35, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton31, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton32, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton33, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton34, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton35, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable5.setFont(new java.awt.Font("Imprint MT Shadow", 0, 12)); // NOI18N
        jTable5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Type_Mat", "Nom_Ma", "Quantite", "Marque/Modèle", "Amortissement", "Etat ", "Responsable"
            }
        ));
        jTable5.setGridColor(new java.awt.Color(255, 255, 255));
        jTable5.setRowHeight(30);
        jTable5.setShowVerticalLines(true);
        jTable5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable5MouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(jTable5);
        if (jTable5.getColumnModel().getColumnCount() > 0) {
            jTable5.getColumnModel().getColumn(0).setMinWidth(70);
            jTable5.getColumnModel().getColumn(0).setPreferredWidth(70);
            jTable5.getColumnModel().getColumn(0).setMaxWidth(70);
            jTable5.getColumnModel().getColumn(2).setMinWidth(220);
            jTable5.getColumnModel().getColumn(2).setPreferredWidth(220);
            jTable5.getColumnModel().getColumn(2).setMaxWidth(200);
        }

        jTextField40.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField40.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField40KeyReleased(evt);
            }
        });

        jRadioButton15.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jRadioButton15.setForeground(new java.awt.Color(242, 242, 242));
        jRadioButton15.setText("Id");

        jRadioButton16.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jRadioButton16.setForeground(new java.awt.Color(242, 242, 242));
        jRadioButton16.setText("Marque");

        jRadioButton17.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jRadioButton17.setForeground(new java.awt.Color(242, 242, 242));
        jRadioButton17.setText("Nom");

        jComboBox4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Consommables électroniques", "Consommables de bureatique" }));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Total");

        javax.swing.GroupLayout pncard5Layout = new javax.swing.GroupLayout(pncard5);
        pncard5.setLayout(pncard5Layout);
        pncard5Layout.setHorizontalGroup(
            pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pncard5Layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(jTextField40, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jRadioButton15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jRadioButton16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton17)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(pncard5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pncard5Layout.createSequentialGroup()
                        .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane5)
                            .addGroup(pncard5Layout.createSequentialGroup()
                                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28)
                                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pncard5Layout.createSequentialGroup()
                                        .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jTextField27)
                                            .addComponent(jTextField34)
                                            .addComponent(jComboBox4, 0, 348, Short.MAX_VALUE))
                                        .addGap(36, 36, 36))
                                    .addGroup(pncard5Layout.createSequentialGroup()
                                        .addComponent(jTextField35, javax.swing.GroupLayout.DEFAULT_SIZE, 151, Short.MAX_VALUE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pncard5Layout.createSequentialGroup()
                                        .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel47)
                                            .addComponent(jLabel46, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel48, javax.swing.GroupLayout.Alignment.TRAILING))
                                        .addGap(60, 60, 60))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pncard5Layout.createSequentialGroup()
                                        .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jTextField38, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 341, Short.MAX_VALUE)
                                    .addComponent(jTextField37, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField36, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField39))
                                .addGap(72, 72, 72)))
                        .addContainerGap())))
            .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pncard5Layout.setVerticalGroup(
            pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pncard5Layout.createSequentialGroup()
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel45)
                    .addComponent(jTextField36, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField27, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46)
                    .addComponent(jTextField37, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47)
                    .addComponent(jTextField38, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField34, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pncard5Layout.createSequentialGroup()
                        .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jTextField39, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel48)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pncard5Layout.createSequentialGroup()
                        .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField35)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)))
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pncard5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField40, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jRadioButton15)
                    .addComponent(jRadioButton16)
                    .addComponent(jRadioButton17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 731, Short.MAX_VALUE)
                .addContainerGap())
        );

        jScrollPane1.setViewportView(pncard5);

        jPanel1.setBackground(new java.awt.Color(204, 51, 0));

        jButton1.setFont(new java.awt.Font("Imprint MT Shadow", 1, 18)); // NOI18N
        jButton1.setText("Administrateur");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Imprint MT Shadow", 1, 18)); // NOI18N
        jButton2.setText("Personnels");
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Imprint MT Shadow", 1, 18)); // NOI18N
        jButton3.setText("Stagiaires");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Imprint MT Shadow", 1, 18)); // NOI18N
        jButton4.setText("Formation");
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton6.setFont(new java.awt.Font("Calisto MT", 1, 18)); // NOI18N
        jButton6.setText("Quitter");
        jButton6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setText("image");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton7.setFont(new java.awt.Font("Imprint MT Shadow", 1, 18)); // NOI18N
        jButton7.setText("Enseignants");
        jButton7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(11, Short.MAX_VALUE))
            .addComponent(jButton6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addGap(50, 50, 50)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1165, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jScrollPane1))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField35ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField35ActionPerformed

    }//GEN-LAST:event_jTextField35ActionPerformed

    private void jTextField36MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField36MouseEntered
        if(jComboBox4.getSelectedItem().equals("Consommables de bureatique")){

            jTextField36.setEnabled(false);
            jTextField37.setEnabled(false);
            jTextField38.setEnabled(false);

        }

        else{
            jTextField36.setEnabled(true);
            jTextField37.setEnabled(true);
            jTextField38.setEnabled(true);
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField36MouseEntered

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        try{

            int id = Integer.parseInt(jTextField27.getText());
            String choix  =  jComboBox4.getSelectedItem().toString();
            String nom = jTextField34.getText();
            int qt =Integer.parseInt(jTextField35.getText());
            String marque =  jTextField36.getText();
            String modele   =  jTextField37.getText();
            String etat =  jTextField38.getText();
            String resp =  jTextField39.getText();

            stm =con.obtenirconnecxion().createStatement();

            String requete = "INSERT INTO `existat`(`Id_ex`, `Type_mat_ex`, `Nom_materiel_ex`, `Quantite_mat_ex`, `Marque_ex`, `Amortissement`, `Etat_fonc_ex`, `Responsable_ex`) VALUES "
            + "('"+id+"','"+choix+"','"+nom+"','"+qt+"','"+marque+"','"+modele+"','"+etat+"','"+resp+"')";

            stm.execute(requete);

            JOptionPane.showMessageDialog(null, "Matériel bien ajouter " );

            restauré();
            clear();

        }

        catch(Exception e){
            JOptionPane.showMessageDialog(rootPane, e + "entrée invalide");
        }
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton31ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton31ActionPerformed

        try{
            if(JOptionPane.showConfirmDialog(null, "ete vous sure de vouloir retiré ce materiel de votre base de donnée ?" ,
                "information" ,JOptionPane.YES_NO_OPTION) == JOptionPane.OK_OPTION){

            if(jTextField27.getText().length() != 0){
                stm.executeUpdate("DELETE FROM `existat` WHERE Id_ex = " + jTextField27.getText());
                JOptionPane.showMessageDialog(rootPane, "Le materiel a été bien rétiré ", "Surppresion", HEIGHT);
                restauré();
            }

        }
        }

        catch(Exception e){
            JOptionPane.showMessageDialog(null, "erreur de surppresion " + e);

        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton31ActionPerformed

    private void jButton32ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton32ActionPerformed
        try{
            {
                int id = Integer.parseInt(jTextField27.getText());
                String choix  =  jComboBox4.getSelectedItem().toString();
                String nom = jTextField34.getText();
                int qt =Integer.parseInt(jTextField35.getText());
                String marque =  jTextField36.getText();
                String modele   =  jTextField37.getText();
                String etat =  jTextField38.getText();
                String resp =  jTextField39.getText();

                if(JOptionPane.showConfirmDialog(null, "voulez vous réelement modifier cet éléments ?" , "modification" ,
                    JOptionPane.YES_NO_OPTION)== JOptionPane.OK_OPTION)

            //      stm.executeUpdate("UPDATE `existat` SET ``Type_mat_ex`='"+choix+"',`Nom_materiel_ex`='"+nom+"',`"
                //              + "Quantite_mat_ex`='"+qt+"',`Marque_ex`='"+marque+"',`Amortissement`='"+modele+"',"
                //              + "`Etat_fonc_ex`='"+etat+"',`Responsable_ex`='"+resp+"' WHERE Id_ex`='"+id+"'");
            //

            stm.executeUpdate("DELETE FROM `existat` WHERE Id_ex = " + jTextField27.getText());

            String requete = "INSERT INTO `existat`(`Id_ex`, `Type_mat_ex`, `Nom_materiel_ex`, `Quantite_mat_ex`, `Marque_ex`, `Amortissement`, `Etat_fonc_ex`, `Responsable_ex`) VALUES "
            + "('"+id+"','"+choix+"','"+nom+"','"+qt+"','"+marque+"','"+modele+"','"+etat+"','"+resp+"')";

            stm.execute(requete);

            restauré();
        }

        }

        catch(Exception e){
            JOptionPane.showMessageDialog(rootPane, "erreur de modification"+e);
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton32ActionPerformed

    private void jButton33ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton33ActionPerformed
        restauré();

       
      
    }//GEN-LAST:event_jButton33ActionPerformed

    private void jButton34ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton34ActionPerformed
        MessageFormat header = new MessageFormat("Liste des equipements Materiel de PERFECTO NUMERIC ");
        MessageFormat footer = new MessageFormat("page{0,number ,integer}");
        try {

            jTable5.print(JTable.PrintMode.NORMAL, header, footer);

        } catch (java.awt.print.PrinterException e) {
            System.err.format("erreur d'impression", e);

        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton34ActionPerformed

    private void jButton35ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton35ActionPerformed
        try
        {
            stm.executeUpdate("DELETE FROM `existat` WHERE  Id_ex");
            JOptionPane.showMessageDialog(null, "nettoyage terminer");

            restauré();

        }
        catch(Exception e){
            JOptionPane.showMessageDialog(rootPane, e.getMessage() + " la Base deDonnées ne contient aucun enregistrement");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton35ActionPerformed

    private void jTable5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable5MouseClicked
        try{
            int i = jTable5.getSelectedRow();
            deplace(i);

        }

        catch(Exception e){
            JOptionPane.showMessageDialog(rootPane, e);
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jTable5MouseClicked

    private void jTextField40KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField40KeyReleased
        model.setRowCount(0);

        try{

            if(jRadioButton15.isSelected()){
                Rs= stm.executeQuery("SELECT *  FROM `existat` WHERE Id_ex LIKE  '%" +jTextField40.getText()+ "%' ");
            }

            else if(jRadioButton16.isSelected()){
                Rs= stm.executeQuery("SELECT *  FROM `existat` WHERE  Marque_ex  LIKE  '%" +jTextField40.getText()+ "%' ");
            }
            else if(jRadioButton17.isSelected()){
                Rs= stm.executeQuery("SELECT *  FROM `existat` WHERE  Nom_materiel_ex  LIKE  '%" +jTextField40.getText()+ "%' ");
            }

            while(Rs.next()){
                Object[] existat= {Rs.getInt(1),Rs.getString(2),Rs.getString(3),Rs.getInt(4),Rs.getString(5),
                    Rs.getString(6) , Rs.getString(7),Rs.getString(8)};
                model.addRow(existat);
            }

            if(model.getRowCount() == 0){
                JOptionPane.showMessageDialog(null, "Aucun materiel ne correspond avec votre recherche");

            }

            else{
                int i = 0;
                deplace(i);
            }
        }

        catch(Exception e){
            JOptionPane.showMessageDialog(null, "le materiel recherché n'as pas été trouvé ,"
                + " veillez vérifier l'entré du champ de recherche" , "recherche" , HEIGHT);
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField40KeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        directeur d = new directeur();
        d.setVisible(true);
        this.hide();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        perso p =new perso();
        p.setVisible(true);
        this.hide();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        stagiare s = new stagiare();
        s.setVisible(true);
        this.hide();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        formation f = new formation();
        f.setVisible(true);
        this.hide();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        acceuil e = new acceuil();
        e.setVisible(true);
        this.hide();// TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        try {
            JFileChooser pic = new JFileChooser();
            pic.showOpenDialog(null);
            File picture = pic.getSelectedFile();
            String path, NomFichier;
            path = picture.getAbsolutePath();
            NomFichier = picture.getAbsolutePath();

            // jTextField1.setText(NomFichier);

            BufferedImage img;

            img = ImageIO.read(pic.getSelectedFile());
            ImageIcon imageIc = new ImageIcon(new ImageIcon(img).getImage().getScaledInstance(185, 185, 185));

            jLabel1.setIcon(imageIc);

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed

        proff f = new proff();
        f.setVisible(true);
        this.hide();// TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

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
            java.util.logging.Logger.getLogger(Materiel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Materiel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Materiel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Materiel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Materiel().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton31;
    private javax.swing.JButton jButton32;
    private javax.swing.JButton jButton33;
    private javax.swing.JButton jButton34;
    private javax.swing.JButton jButton35;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JRadioButton jRadioButton15;
    private javax.swing.JRadioButton jRadioButton16;
    private javax.swing.JRadioButton jRadioButton17;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable5;
    private javax.swing.JTextField jTextField27;
    private javax.swing.JTextField jTextField34;
    private javax.swing.JTextField jTextField35;
    private javax.swing.JTextField jTextField36;
    private javax.swing.JTextField jTextField37;
    private javax.swing.JTextField jTextField38;
    private javax.swing.JTextField jTextField39;
    private javax.swing.JTextField jTextField40;
    private javax.swing.JPanel pncard5;
    // End of variables declaration//GEN-END:variables
}
