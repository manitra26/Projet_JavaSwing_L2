/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gestion_poisson;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.TextAlignment;
import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



/**
 *
 * @author Manuël
 */
public class Commande extends javax.swing.JFrame {
    Connection con;
    PreparedStatement pst;
    ResultSet rs;
    private String selectedPrixnitaire;
    

    /**
     * Creates new form Clients
     */
    // ---------------Connection-------------------------------------------
    public void Connecter(){
        try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/gestion_poissonerie";
        String user = "Manuel";
        String password = "$0326724373$";
        con = DriverManager.getConnection(url, user, password);
        System.out.println("Connexion réussie à " + url);
    } catch (ClassNotFoundException e) {
        JOptionPane.showMessageDialog(null, "Driver MySQL non trouvé : " + e.getMessage());
        e.printStackTrace();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur de connexion à la base de données : " + e.getMessage());
        e.printStackTrace();
    }
    }
    
    
    public Commande() {
        initComponents();
        table();
        client();
        //fillComboBoxes();
        produit();
        
        
    }
    
    // -------------------Methode mameno combobox------------------------
    public void client(){
        try {
            Connecter();
            String sql = "select Nom from clients";
            pst = con.prepareCall(sql);
            rs = pst.executeQuery();
            
            while(rs.next()) {
                txtclient.addItem(rs.getString("Nom"));
            }
            con.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public void produit(){
        Connection localCon = null;
    PreparedStatement localPst = null;
    ResultSet localRs = null;
    try {
        Connecter();
        if (con == null) {
            JOptionPane.showMessageDialog(null, "Connexion à la base de données échouée");
            return;
        }
        localCon = con; // Utilise une variable locale pour la fermeture
        String sql = "SELECT nom, quantite FROM produits";
        localPst = localCon.prepareStatement(sql);
        localRs = localPst.executeQuery();
        
        txtproduits.removeAllItems(); // Efface les anciens éléments
        int count = 0;
        while (localRs.next()) {
            String nom = localRs.getString("nom");
            int quantite = localRs.getInt("quantite");
            txtproduits.addItem(nom + " (stock : " + quantite + ")");
            count++;
        }
        if (count == 0) {
            JOptionPane.showMessageDialog(null, "Aucun produit trouvé dans la table 'produits'");
        } else {
            System.out.println(count + " produit(s) chargé(s) avec succès");
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur SQL lors du chargement des produits : " + e.getMessage());
        e.printStackTrace();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage());
        e.printStackTrace();
    } finally {
        // Fermeture des ressources
        try {
            if (localRs != null) localRs.close();
            if (localPst != null) localPst.close();
            if (localCon != null && !localCon.isClosed()) localCon.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la fermeture des ressources : " + e.getMessage());
            e.printStackTrace();
        }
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        btnsupprimer = new javax.swing.JButton();
        btnactualiser = new javax.swing.JButton();
        btnretour = new javax.swing.JButton();
        btnpassercommande = new javax.swing.JButton();
        btnfacturer = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtquantite = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtdatecom = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtmontant = new javax.swing.JTextField();
        txtclient = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtproduits = new javax.swing.JComboBox<>();
        txtrecherche = new javax.swing.JTextField();
        recherche = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);

        jTable1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 102), 3));
        jTable1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jTable1.setRowHeight(26);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTable1MouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(0, 0, 102), new java.awt.Color(0, 0, 51), new java.awt.Color(0, 51, 153), new java.awt.Color(0, 0, 153)));

        btnsupprimer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnsupprimer.setForeground(new java.awt.Color(0, 0, 153));
        btnsupprimer.setText("SUPPRIMER");
        btnsupprimer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsupprimerActionPerformed(evt);
            }
        });

        btnactualiser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnactualiser.setForeground(new java.awt.Color(0, 0, 153));
        btnactualiser.setText("ACTUALISER");
        btnactualiser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnactualiserActionPerformed(evt);
            }
        });

        btnretour.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnretour.setForeground(new java.awt.Color(204, 0, 0));
        btnretour.setText("MENUE PRINCIPALE");
        btnretour.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnretourActionPerformed(evt);
            }
        });

        btnpassercommande.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnpassercommande.setForeground(new java.awt.Color(51, 204, 0));
        btnpassercommande.setText("AJOUTER");
        btnpassercommande.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnpassercommandeActionPerformed(evt);
            }
        });

        btnfacturer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnfacturer.setForeground(new java.awt.Color(51, 102, 0));
        btnfacturer.setText("FACTURER");
        btnfacturer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnfacturerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnactualiser, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnfacturer, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnpassercommande, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnretour, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnsupprimer, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnpassercommande, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnfacturer, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnsupprimer, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnactualiser, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 118, Short.MAX_VALUE)
                .addComponent(btnretour, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 153));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Commandes par clients");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 153));
        jLabel2.setText("Quantite :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 153));
        jLabel3.setText("Nom:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 153));
        jLabel4.setText("Nom du produits :");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 153));
        jLabel5.setText("Montant :");

        txtquantite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtquantiteActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Date de commande:");

        txtdatecom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdatecomActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Anneés /Mois /JJ");

        txtmontant.setForeground(new java.awt.Color(204, 0, 0));
        txtmontant.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmontantActionPerformed(evt);
            }
        });

        txtclient.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtclient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtclientActionPerformed(evt);
            }
        });

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestion_poisson/images/fia.jpg"))); // NOI18N
        jLabel8.setText("jLabel8");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestion_poisson/images/hello.jpg"))); // NOI18N
        jLabel9.setText("jLabel9");
        jLabel9.setToolTipText("");
        jLabel9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gestion_poisson/images/ic.png"))); // NOI18N

        txtproduits.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtproduits.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtproduitsActionPerformed(evt);
            }
        });

        txtrecherche.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtrechercheActionPerformed(evt);
            }
        });

        recherche.setText("Recherche :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(209, 209, 209))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(51, 51, 51)))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(recherche, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)))
                        .addGap(18, 18, 18))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtclient, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(149, 149, 149)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtdatecom, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel7)))
                        .addContainerGap(319, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtmontant, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtquantite, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtproduits, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(70, 70, 70)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(287, 287, 287))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(recherche))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtclient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtdatecom, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(2, 2, 2)
                                .addComponent(txtproduits, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtquantite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(txtmontant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(57, 57, 57)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        setSize(new java.awt.Dimension(938, 589));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtquantiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtquantiteActionPerformed
        // TODO add your handling code here:
        try {
        String quantiteStr = txtquantite.getText().trim();
        if (!quantiteStr.isEmpty()) {
            int quantite = Integer.parseInt(quantiteStr);
            String produitName = (String) txtproduits.getSelectedItem();
            String cleanProduitName = produitName.contains("(") ? produitName.substring(0, produitName.indexOf("(")).trim() : produitName;
            Connecter();
            pst = con.prepareStatement("SELECT prix_unitaire FROM produits WHERE nom = ?");
            pst.setString(1, cleanProduitName);
            rs = pst.executeQuery();
            if (rs.next()) {
                double prixUnitaire = rs.getDouble("prix_unitaire");
                double total = quantite * prixUnitaire;
                txtmontant.setText(String.valueOf(total));
            }
            con.close();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    }//GEN-LAST:event_txtquantiteActionPerformed

    private void txtdatecomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdatecomActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdatecomActionPerformed

    private void btnretourActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnretourActionPerformed
        Commande.super.dispose();
        MenuePrincipale men = new MenuePrincipale();
        men.setVisible(true);
    }//GEN-LAST:event_btnretourActionPerformed

    private void btnactualiserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnactualiserActionPerformed
        
        if (txtclient.getItemCount() > 0) txtclient.setSelectedIndex(0);
    if (txtproduits.getItemCount() > 0) txtproduits.setSelectedIndex(0);
    txtquantite.setText("");
    txtmontant.setText("");
    txtdatecom.setText("");
    table(); // Recharger le tableau pour refléter les données actuelles
    }//GEN-LAST:event_btnactualiserActionPerformed

    private void jTable1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseReleased
        int select = jTable1.getSelectedRow();
    if (select != -1) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        try {
            Object clientValue = model.getValueAt(select, 1);
            Object produitValue = model.getValueAt(select, 2);
            Object quantiteValue = model.getValueAt(select, 3);
            Object prixUnitaireValue = model.getValueAt(select, 4); // PRIX UNITAIRE
            Object dateValue = model.getValueAt(select, 6); // DATE (index corrigé de 5 à 6)

            txtclient.setSelectedItem((clientValue != null) ? clientValue.toString() : "");
            txtproduits.setSelectedItem((produitValue != null) ? produitValue.toString() : "");
            txtquantite.setText((quantiteValue != null) ? quantiteValue.toString() : "");
            txtmontant.setText((prixUnitaireValue != null) ? prixUnitaireValue.toString() : "0.0");
            txtdatecom.setText((dateValue != null) ? dateValue.toString() : "");
        } catch (ArrayIndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(null, "Erreur : Structure du tableau invalide - " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Erreur : Valeur incompatible avec les champs - " + e.getMessage());
            e.printStackTrace();
        }
    }
    }//GEN-LAST:event_jTable1MouseReleased

    private void btnsupprimerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsupprimerActionPerformed
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Veuillez sélectionner une commande à supprimer");
        return;
    }

    try {
        Connecter();
        if (con == null) {
            JOptionPane.showMessageDialog(null, "Erreur : Connexion à la base de données non établie");
            return;
        }

        String selectionner = (String) jTable1.getValueAt(selectedRow, 0); // ID de la commande
        pst = con.prepareStatement("DELETE FROM commandes WHERE id = ?"); // Vérifie que 'id' est correct
        pst.setString(1, selectionner);
        pst.executeUpdate();

        JOptionPane.showMessageDialog(null, "Commande supprimée avec succès");
        table();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la suppression : " + e.getMessage());
        e.printStackTrace();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "ERREUR!! " + e.getMessage());
        e.printStackTrace();
    } finally {
        closeResources();
    }
    }//GEN-LAST:event_btnsupprimerActionPerformed

    private void txtclientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclientActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtclientActionPerformed

    private void txtproduitsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtproduitsActionPerformed
        // TODO add your handling code here:
        try {
        String produitName = (String) txtproduits.getSelectedItem();
        if (produitName != null) {
            String cleanProduitName = produitName.contains("(") ? produitName.substring(0, produitName.indexOf("(")).trim() : produitName;
            Connecter();
            pst = con.prepareStatement("SELECT prix_unitaire FROM produits WHERE nom = ?");
            pst.setString(1, cleanProduitName);
            rs = pst.executeQuery();
            if (rs.next()) {
                double prixUnitaire = rs.getDouble("prix_unitaire");
                txtmontant.setText(String.valueOf(prixUnitaire));
            } else {
                txtmontant.setText("0.0");
            }
            con.close();
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération du prix : " + e.getMessage());
    }
    }//GEN-LAST:event_txtproduitsActionPerformed

    private void btnpassercommandeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpassercommandeActionPerformed
        // TODO add your handling code here:
        try {
        String clientName = (String) txtclient.getSelectedItem();
        String produitName = (String) txtproduits.getSelectedItem();
        String quantiteStr = txtquantite.getText().trim();
        String dateCommande = txtdatecom.getText().trim();

        if (clientName == null || clientName.isEmpty() || produitName == null || produitName.isEmpty() || quantiteStr.isEmpty() || dateCommande.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Veuillez remplir tous les champs (Client, Produit, Quantité, Date)");
            return;
        }

        int quantite;
        try {
            quantite = Integer.parseInt(quantiteStr);
            if (quantite <= 0) {
                JOptionPane.showMessageDialog(null, "La quantité doit être un entier positif");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La quantité doit être un nombre entier valide");
            return;
        }

        Connecter();
        if (con == null) {
            JOptionPane.showMessageDialog(null, "Erreur : Connexion à la base de données non établie");
            return;
        }

        // Récupérer client_id
        pst = con.prepareStatement("SELECT id FROM clients WHERE nom = ?");
        pst.setString(1, clientName);
        rs = pst.executeQuery();
        if (!rs.next()) {
            JOptionPane.showMessageDialog(null, "Client non trouvé : " + clientName);
            return;
        }
        String clientId = rs.getString("id");

        // Extraire le nom du produit sans la quantité
        String cleanProduitName = produitName.contains("(") ? produitName.substring(0, produitName.indexOf("(")).trim() : produitName;
        pst = con.prepareStatement("SELECT id, quantite, prix_unitaire FROM produits WHERE nom = ?");
        pst.setString(1, cleanProduitName);
        rs = pst.executeQuery();
        if (!rs.next()) {
            JOptionPane.showMessageDialog(null, "Produit non trouvé : " + cleanProduitName);
            return;
        }
        String produitId = rs.getString("id");
        int stockDisponible = rs.getInt("quantite");
        double prixUnitaire = rs.getDouble("prix_unitaire");
        double total = quantite * prixUnitaire;

        if (quantite > stockDisponible) {
            JOptionPane.showMessageDialog(null, "Quantité demandée (" + quantite + ") supérieure au stock disponible (" + stockDisponible + ")");
            return;
        }

        // Insérer la commande
        pst = con.prepareStatement("INSERT INTO commandes (date_commande, client_id, produit_id, quantite, prix_unitaire, total, statut) VALUES (?, ?, ?, ?, ?, ?, 'en attente')");
        pst.setString(1, dateCommande);
        pst.setString(2, clientId);
        pst.setString(3, produitId);
        pst.setInt(4, quantite);
        pst.setDouble(5, prixUnitaire);
        pst.setDouble(6, total);
        pst.executeUpdate();

        // Mettre à jour le stock
        pst = con.prepareStatement("UPDATE produits SET quantite = quantite - ? WHERE id = ?");
        pst.setInt(1, quantite);
        pst.setString(2, produitId);
        pst.executeUpdate();

        JOptionPane.showMessageDialog(null, "Commande passée avec succès");
        table();
        txtquantite.setText("");
        txtmontant.setText("");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la commande : " + e.getMessage());
        e.printStackTrace();
    } finally {
        closeResources();
    }
    }//GEN-LAST:event_btnpassercommandeActionPerformed
    private void closeResources() {
    try {
        if (rs != null) rs.close();
        if (pst != null) pst.close();
        if (con != null && !con.isClosed()) con.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la fermeture des ressources : " + e.getMessage());
        e.printStackTrace();
    }
}
    
    private void btnfacturerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnfacturerActionPerformed
        // TODO add your handling code here:
       if (selectedId == null) {
        JOptionPane.showMessageDialog(null, "Veuillez sélectionner une commande dans le tableau");
        return;
    }
    factures facture = new factures();
    facture.setCommandeData(selectedId, selectedClient, selectedProduit, selectedQuantite, selectedPrixUnitaire, selectedPrixTotal, selectedDate);
    facture.setVisible(true);
    }//GEN-LAST:event_btnfacturerActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow != -1) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        selectedId = model.getValueAt(selectedRow, 0) != null ? model.getValueAt(selectedRow, 0).toString() : "";
        selectedClient = model.getValueAt(selectedRow, 1) != null ? model.getValueAt(selectedRow, 1).toString() : "";
        selectedProduit = model.getValueAt(selectedRow, 2) != null ? model.getValueAt(selectedRow, 2).toString() : "";
        selectedQuantite = model.getValueAt(selectedRow, 3) != null ? model.getValueAt(selectedRow, 3).toString() : "";
        selectedPrixUnitaire = model.getValueAt(selectedRow, 4) != null ? model.getValueAt(selectedRow, 4).toString() : "0.0";
        selectedPrixTotal = model.getValueAt(selectedRow, 5) != null ? model.getValueAt(selectedRow, 5).toString() : "0.0";
        selectedDate = model.getValueAt(selectedRow, 6) != null ? model.getValueAt(selectedRow, 6).toString() : "";
    }
    }//GEN-LAST:event_jTable1MouseClicked

    private void txtmontantActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmontantActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmontantActionPerformed

    private void txtrechercheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtrechercheActionPerformed
        // TODO add your handling code here:
        String searchText = txtrecherche.getText().trim();
    if (!searchText.isEmpty()) {
        searchTable(searchText);
    } else {
        table(); // Retourner à la liste complète si le champ est vide
    }
    }//GEN-LAST:event_txtrechercheActionPerformed

    private String selectedId;
    private String selectedClient;
    private String selectedProduit;
    private String selectedQuantite;
    private String selectedPrixUnitaire;
    private String selectedPrixTotal;
    private String selectedDate; // Nouvelle variable pour la date
                                   

    
    // -------------------Calculer les sommes par client et date------------------------
    private void calculateTotals() {
        try {
            Connecter();
            Map<String, Map<String, Double>> totalsByClientAndDate = new HashMap<>();
            pst = con.prepareStatement(
                "SELECT cl.nom, c.date_commande, SUM(c.total) as total " +
                "FROM commandes c " +
                "JOIN clients cl ON c.client_id = cl.id " +
                "GROUP BY cl.nom, c.date_commande");
            rs = pst.executeQuery();
            while (rs.next()) {
                String client = rs.getString("nom");
                String date = rs.getString("date_commande");
                double total = rs.getDouble("total");
                totalsByClientAndDate.computeIfAbsent(client, k -> new HashMap<>()).put(date, total);
            }

            // Affichage dans un message ou autre interface
            StringBuilder summary = new StringBuilder("Total par client et date:\n");
            for (Map.Entry<String, Map<String, Double>> entry : totalsByClientAndDate.entrySet()) {
                summary.append("Client: ").append(entry.getKey()).append("\n");
                for (Map.Entry<String, Double> dateEntry : entry.getValue().entrySet()) {
                    summary.append("  Date: ").append(dateEntry.getKey()).append(", Total: ").append(dateEntry.getValue()).append(" FCFA\n");
                }
            }
            JOptionPane.showMessageDialog(this, summary.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du calcul des totaux : " + e.getMessage());
        } finally {
            closeResources();
        }
    }
    /**
     * @param args the command line arguments
     */
    public void table(){
        String[] commandes = {"ID", "CLIENT", "PRODUIT", "QUANTITE", "PRIX UNITAIRE", "TOTAL", "DATE"};
    String[] montrer = new String[7];
    
    DefaultTableModel model = new DefaultTableModel(null, commandes);
    
    String sql = "SELECT c.id, cl.nom AS client_nom, p.nom AS produit_nom, c.quantite, c.prix_unitaire, c.total, c.date_commande " +
                 "FROM commandes c " +
                 "JOIN clients cl ON c.client_id = cl.id " +
                 "JOIN produits p ON c.produit_id = p.id";
    try {
        Connecter();
        Statement st = con.createStatement();
        rs = st.executeQuery(sql);
        
        while (rs.next()) {
            montrer[0] = rs.getString("id");
            montrer[1] = rs.getString("client_nom");
            montrer[2] = rs.getString("produit_nom");
            montrer[3] = rs.getString("quantite");
            montrer[4] = rs.getString("prix_unitaire") != null ? rs.getString("prix_unitaire") : "0.0";
            montrer[5] = rs.getString("total") != null ? rs.getString("total") : "0.0";
            montrer[6] = rs.getString("date_commande");
            model.addRow(montrer);
        }
        jTable1.setModel(model);
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        closeResources();
    }
    }
    
    //Methode fanaovana recherche
    private void searchTable(String searchText) {
    String[] commandes = {"ID", "CLIENT", "PRODUIT", "QUANTITE", "PRIX UNITAIRE", "TOTAL", "DATE"};
    String[] montrer = new String[7];
    
    DefaultTableModel model = new DefaultTableModel(null, commandes);
    
    String sql = "SELECT c.id, cl.nom AS client_nom, p.nom AS produit_nom, c.quantite, c.prix_unitaire, c.total, c.date_commande " +
                 "FROM commandes c " +
                 "JOIN clients cl ON c.client_id = cl.id " +
                 "JOIN produits p ON c.produit_id = p.id " +
                 "WHERE c.id LIKE ? OR cl.nom LIKE ? OR p.nom LIKE ? OR c.date_commande LIKE ?";
    try {
        Connecter();
        pst = con.prepareStatement(sql);
        pst.setString(1, "%" + searchText + "%");
        pst.setString(2, "%" + searchText + "%");
        pst.setString(3, "%" + searchText + "%");
        pst.setString(4, "%" + searchText + "%");
        rs = pst.executeQuery();
        
        while (rs.next()) {
            montrer[0] = rs.getString("id");
            montrer[1] = rs.getString("client_nom");
            montrer[2] = rs.getString("produit_nom");
            montrer[3] = rs.getString("quantite");
            montrer[4] = rs.getString("prix_unitaire") != null ? rs.getString("prix_unitaire") : "0.0";
            montrer[5] = rs.getString("total") != null ? rs.getString("total") : "0.0";
            montrer[6] = rs.getString("date_commande");
            model.addRow(montrer);
        }
        jTable1.setModel(model);
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + e.getMessage());
    } finally {
        closeResources();
    }
}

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
            java.util.logging.Logger.getLogger(Commande.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Commande.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Commande.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Commande.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Commande().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnactualiser;
    private javax.swing.JButton btnfacturer;
    private javax.swing.JButton btnpassercommande;
    private javax.swing.JButton btnretour;
    private javax.swing.JButton btnsupprimer;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel recherche;
    private javax.swing.JComboBox<String> txtclient;
    private javax.swing.JTextField txtdatecom;
    private javax.swing.JTextField txtmontant;
    private javax.swing.JComboBox<String> txtproduits;
    private javax.swing.JTextField txtquantite;
    private javax.swing.JTextField txtrecherche;
    // End of variables declaration//GEN-END:variables


/*    private void closeResources() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }*/
}
