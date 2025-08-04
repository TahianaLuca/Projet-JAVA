/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package CLIENT;

import CLIENT.constructeurClient;
import DASH.Dashboard;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import DB.connexionDB;
import CLIENT.ClientMod;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import CLIENT.NouveauClient;
import javax.swing.JOptionPane;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import CLIENT.ClientMod;
import CLIENT.FactureDate;
import PDF.FacturePdfGenerator;
import ACHAT.AchatModel;
import com.itextpdf.text.DocumentException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.io.File;
import java.util.Properties;
import javax.mail.internet.*;
import javax.activation.*;
import javax.mail.*;

public final class ClientForm extends javax.swing.JFrame {
     
     constructeurClient client = new constructeurClient();
     ControllerClient  ClientControl = new ControllerClient();
     ClientMod mod = new ClientMod();
     AchatModel a = new AchatModel();
     FacturePdfGenerator pdf = new FacturePdfGenerator();
  
    public ClientForm( ) throws SQLException 
    {
        
      initComponents();
      
     a.recupererIdclientModel(idCliCombobox);
             try { 
            ClientControl.ListerClientControl(clientTable);
        } catch (SQLException ex) {
            System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
     
      clientTable.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
          if(!e.getValueIsAdjusting())
          {
              int selectedrow = clientTable.getSelectedRow();
              if(selectedrow!=-1)
              {
                  String id = "";
                  String nom = "";
                  String email = "";
                  id = (String) clientTable.getModel().getValueAt(selectedrow, 0);
                  nom = (String) clientTable.getModel().getValueAt(selectedrow, 1);
                  email = (String) clientTable.getModel().getValueAt(selectedrow, 2);
                 
                       client.setId(id);
                       client.setNom(nom);
                       client.setEmail(email);
                  
                 
                  
              } 
          }
      });
      clientRecherche.getDocument().addDocumentListener(new DocumentListener()
              {
          @Override
          public void insertUpdate(DocumentEvent e) {
              try {
                  Showtextfield();
              } catch (SQLException ex) {
                  System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
              }
          }

          @Override
          public void removeUpdate(DocumentEvent e) {
              try {
                  Showtextfield();
              } catch (SQLException ex) {
                  System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
              }
          }

          @Override
          public void changedUpdate(DocumentEvent e) {
              
          }
                  
              });
        
      
      
      
    };
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnNew = new javax.swing.JButton();
        btnMod = new javax.swing.JButton();
        btnSup = new javax.swing.JButton();
        clientRecherche = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        clientTable = new javax.swing.JTable();
        btnReturn = new javax.swing.JButton();
        optionrecherche = new javax.swing.JComboBox<>();
        btnFacturePDF = new javax.swing.JButton();
        idCliCombobox = new javax.swing.JComboBox<>();
        dateFacture = new com.toedter.calendar.JDateChooser();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 102));

        jLabel1.setFont(new java.awt.Font("Constantia", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("** Les informations des Clients **");

        btnNew.setBackground(new java.awt.Color(255, 255, 255));
        btnNew.setFont(new java.awt.Font("Sitka Small", 1, 14)); // NOI18N
        btnNew.setForeground(new java.awt.Color(0, 0, 102));
        btnNew.setText("Nouveau");
        btnNew.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewActionPerformed(evt);
            }
        });

        btnMod.setBackground(new java.awt.Color(255, 255, 255));
        btnMod.setFont(new java.awt.Font("Sitka Small", 1, 14)); // NOI18N
        btnMod.setForeground(new java.awt.Color(0, 51, 0));
        btnMod.setText("Modifier");
        btnMod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModActionPerformed(evt);
            }
        });

        btnSup.setBackground(new java.awt.Color(255, 255, 255));
        btnSup.setFont(new java.awt.Font("Sitka Small", 1, 14)); // NOI18N
        btnSup.setForeground(new java.awt.Color(153, 0, 0));
        btnSup.setText("Supprimer");
        btnSup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupActionPerformed(evt);
            }
        });

        clientRecherche.setBackground(new java.awt.Color(0, 102, 102));
        clientRecherche.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        clientTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(clientTable);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 505, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        btnReturn.setBackground(new java.awt.Color(255, 255, 255));
        btnReturn.setFont(new java.awt.Font("Sitka Small", 1, 14)); // NOI18N
        btnReturn.setForeground(new java.awt.Color(255, 51, 51));
        btnReturn.setText("Retour");
        btnReturn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReturnActionPerformed(evt);
            }
        });

        optionrecherche.setBackground(new java.awt.Color(255, 255, 255));
        optionrecherche.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        optionrecherche.setForeground(new java.awt.Color(0, 0, 0));
        optionrecherche.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "idcli", "nom", "email" }));

        btnFacturePDF.setBackground(new java.awt.Color(255, 255, 255));
        btnFacturePDF.setFont(new java.awt.Font("Sitka Heading", 1, 18)); // NOI18N
        btnFacturePDF.setForeground(new java.awt.Color(255, 153, 51));
        btnFacturePDF.setText("Facturer");
        btnFacturePDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacturePDFActionPerformed(evt);
            }
        });

        idCliCombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idCliComboboxActionPerformed(evt);
            }
        });

        jButton1.setText("Gmail");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(266, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(173, 173, 173)
                .addComponent(btnReturn, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFacturePDF))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(btnNew)
                        .addGap(64, 64, 64)
                        .addComponent(btnMod)
                        .addGap(53, 53, 53)
                        .addComponent(btnSup)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dateFacture, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(idCliCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(165, 165, 165)
                        .addComponent(optionrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(clientRecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(85, 85, 85))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(btnReturn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 57, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnFacturePDF, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSup, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMod, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnNew, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(idCliCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(clientRecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionrecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(dateFacture, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSupActionPerformed
        if (client.getId().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Veuillez selectionner une ligne","Notification",JOptionPane.ERROR_MESSAGE);
        }
        else
        {
             SupClient sup = new SupClient();
             sup.setVisible(true);
            
        }
       
        
    }//GEN-LAST:event_btnSupActionPerformed

    private void btnReturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReturnActionPerformed
        // TODO add your handling code here:
        Dashboard Retour = new Dashboard();
        Retour.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnReturnActionPerformed
    
    private void btnModActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModActionPerformed
        if(client.getId().isEmpty())
        {
             JOptionPane.showMessageDialog(null, "Veuillez selectionner une ligne","Notification",JOptionPane.ERROR_MESSAGE);
              
        }
        else
        {
             ModcliForm Modifier = new ModcliForm();
        Modifier.setVisible(true);
            
        }
       
    }//GEN-LAST:event_btnModActionPerformed

    private void btnNewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewActionPerformed
        
        NouveauClient cli = new NouveauClient();
        cli.setVisible(true);
       
    }//GEN-LAST:event_btnNewActionPerformed
    
    private void btnFacturePDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturePDFActionPerformed
         try {
             pdf.generateFacture("006", (String) idCliCombobox.getSelectedItem(),dateFacture.getDate(), "facture"+"_"+(String) idCliCombobox.getSelectedItem()+"_"+mod.recupererNom((String) idCliCombobox.getSelectedItem())+"_"+dateFacture.getDate().getTime()+".pdf")
                     ;
             System.out.println(mod.recupererEmail((String) idCliCombobox.getSelectedItem()));
           /*  sendEmailWithAttachment(mod.recupererEmail((String) idCliCombobox.getSelectedItem()), "lucatahiana4@gmail.com",
                     "facture de paiement", "facture",
                     "C:/Users/Administrator/Desktop/ProjetJavaDeadline naika ts izy/JavaVoiture/"+"facture"+"_"+(String) idCliCombobox.getSelectedItem()+"_"+mod.recupererNom((String) idCliCombobox.getSelectedItem())+"_"+dateFacture.getDate().getTime()+".pdf" 
                 
                     );*/
        
       

           
         } catch (DocumentException ex) {
             System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
         } catch (IOException ex) {
             System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
         } catch (SQLException ex) {
             System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
         }
    }//GEN-LAST:event_btnFacturePDFActionPerformed

    private void idCliComboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idCliComboboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idCliComboboxActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // Utilise STARTTLS
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("lucatahiana4@gmail.com", "pgaoqpbdmezeppjr");
            }
        });

        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress("lucatahiana4@gmail.com"));
             try {
                 message.addRecipient(Message.RecipientType.TO, new InternetAddress(mod.recupererEmail((String)idCliCombobox.getSelectedItem())));
             } catch (SQLException ex) {
                 System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
             }
            message.setSubject("Facture");

            // Créer le contenu du message et l'attachement
            MimeMultipart multipart = new MimeMultipart();

            // Partie texte du message
            BodyPart messageBodyPart = new MimeBodyPart(); // Pas de "Mime" devant BodyPart ici
            messageBodyPart.setText("Facture de paie");
            multipart.addBodyPart(messageBodyPart);

            // Partie attachement PDF
            MimeBodyPart attachmentPart = new MimeBodyPart();
            String attachmentFilePath = "\"facture\"+\"_\"+(String) idCliCombobox.getSelectedItem()+\"_\"+mod.recupererNom((String) idCliCombobox.getSelectedItem())+\"_\"+dateFacture.getDate().getTime()+\".pdf\"";
            DataSource source = null;
             try {
                 source = new FileDataSource("facture"+"_"+(String) idCliCombobox.getSelectedItem()+"_"+mod.recupererNom((String) idCliCombobox.getSelectedItem())+"_"+dateFacture.getDate().getTime()+".pdf");
             } catch (SQLException ex) {
                 System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
             }
            attachmentPart.setDataHandler(new DataHandler(source));
            attachmentPart.setFileName(new File(attachmentFilePath).getName()); // Nom du fichier dans l'e-mail
            multipart.addBodyPart(attachmentPart);

            // Associer le contenu multipart au message
            message.setContent(multipart);

            // Envoyer le message
            Transport.send(message);
            JOptionPane.showMessageDialog(null, "E-mail envoyé avec succès","Notification",JOptionPane.INFORMATION_MESSAGE);
            
            System.out.println("E-mail envoyé avec succès (via JavaMail 1.4.7) !");

        } catch (MessagingException e) { // IllegalArgumentException n'est pas nécessaire ici si on garde le code simple
            e.printStackTrace();
            System.err.println("Erreur lors de l'envoi de l'e-mail : " + e.getMessage());
        }
     
    }//GEN-LAST:event_jButton1ActionPerformed
   
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) 
    {
      
        java.awt.EventQueue.invokeLater(() -> 
        {
            try {
                new ClientForm().setVisible(true);
            } catch (SQLException ex) {
                System.getLogger(ClientForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
        
    }
    private void Showtextfield() throws SQLException
    {
        String  text = clientRecherche.getText();
        String   recherche = (String) optionrecherche.getSelectedItem();
        mod.recherche(text, recherche, clientTable);
        
        
        
        
        
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFacturePDF;
    private javax.swing.JButton btnMod;
    private javax.swing.JButton btnNew;
    private javax.swing.JButton btnReturn;
    private javax.swing.JButton btnSup;
    private javax.swing.JTextField clientRecherche;
    private javax.swing.JTable clientTable;
    private com.toedter.calendar.JDateChooser dateFacture;
    private javax.swing.JComboBox<String> idCliCombobox;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<String> optionrecherche;
    // End of variables declaration//GEN-END:variables
}
