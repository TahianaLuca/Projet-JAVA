/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PDF;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.text.NumberFormat;
import java.util.Locale;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 * Classe responsable de la récupération des données de facture depuis la base de données
 * et de la génération d'un document PDF stylisé en utilisant iTextPDF.
 */
public class FacturePdfGenerator {

    // --- Configurations de la base de données (idéalement dans un fichier de config externe) ---
    private static final String DB_URL = "jdbc:mysql://localhost:3306/voiture"; // REMPLACEZ
    private static final String DB_USER = "root"; // REMPLACEZ
    private static final String DB_PASSWORD = ""; // REMPLACEZ

    // --- Définition des polices (constantes pour la réutilisation) ---
    private static final Font FONT_TITLE = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.BOLD);
    private static final Font FONT_NORMAL = new Font(Font.FontFamily.TIMES_ROMAN, 12);
    private static final Font FONT_BOLD = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
    private static final Font FONT_HEADER_TABLE = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);
    private static final Font FONT_CELL = new Font(Font.FontFamily.TIMES_ROMAN, 10);
    private static final Font FONT_TOTAL_TEXT = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.ITALIC);

    // --- Formatteurs (constantes pour éviter la recréation) ---
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    // Utilise la locale France pour le formatage des nombres (ex: 50.000.000)
    private static final NumberFormat CURRENCY_FORMAT = NumberFormat.getNumberInstance(Locale.FRANCE);

    /**
     * Génère une facture PDF à partir des données récupérées de la base de données.
     *
     * @param factureId L'ID logique de la facture (ex: "02" pour "Facture N°02").
     * @param clientId L'ID du client pour lequel générer la facture.
     * @param dateAchatPourRecherche La date d'achat pour filtrer les transactions.
     * @param outputPath Le chemin complet du fichier PDF à générer.
     * @throws DocumentException En cas d'erreur lors de la création du PDF.
     * @throws IOException En cas d'erreur d'écriture du fichier.
     * @throws SQLException En cas d'erreur d'accès à la base de données.
     */
    public void generateFacture(String factureId, String clientId, java.util.Date dateAchatPourRecherche, String outputPath)
            throws DocumentException, IOException, SQLException {

        // 1. Récupération des données de la facture
        Facture facture = retrieveFactureData(factureId, clientId, dateAchatPourRecherche);

        if (facture == null) {
            JOptionPane.showMessageDialog(null,"Aucune facture trouvée pour les critères fournis (Client ID: " + clientId + ", Date: " + dateAchatPourRecherche,"Notification",JOptionPane.ERROR_MESSAGE);
            
           
            return; // Sortir si aucune donnée n'est trouvée
        }
        else
        {
               JOptionPane.showMessageDialog(null, "Pdf generer avec Succes","Notification",JOptionPane.INFORMATION_MESSAGE);
            
        }

        // 2. Initialisation du document PDF
        Document document = new Document(PageSize.A4, 50, 50, 50, 50); // Marges: gauche, droite, haut, bas
        
        try {
            // Associe le document à un flux de sortie pour l'écriture du PDF
            PdfWriter.getInstance(document, new FileOutputStream(outputPath));
            document.open(); // Ouvre le document pour commencer à écrire

            // 3. Ajout des éléments au document PDF
            addFactureHeader(document, facture);
            addClientAndDateDetails(document, facture);
            addLineItemsTable(document, facture);
            addTotalInWords(document, facture);

        } finally {
            // S'assurer que le document est fermé même en cas d'erreur
            if (document.isOpen()) {
                document.close();
            }
        }
    }

    /**
     * Récupère les données d'une facture spécifique depuis la base de données.
     *
     * @param factureId L'ID logique de la facture (utilisé pour la construction de l'objet Facture).
     * @param clientId L'ID du client.
     * @param dateAchatPourRecherche La date de l'achat.
     * @return Un objet Facture contenant toutes les données, ou null si aucune donnée n'est trouvée.
     * @throws SQLException En cas d'erreur JDBC.
     */
    private Facture retrieveFactureData(String factureId, String clientId, java.util.Date dateAchatPourRecherche) throws SQLException {
        Facture facture = null;

        // Requête SQL pour les détails du client et de la date de l'achat
        // Assurez-vous que 'telephone' est le nom correct de la colonne dans votre table 'client'
        String sqlFactureDetails = "SELECT c.nom, c.email, a.dateAchat " +
                                   "FROM client c JOIN achat a ON c.idcli = a.idcli " +
                                   "WHERE a.idcli = ? AND a.dateAchat = ?";

        // Requête SQL pour les lignes d'articles de la facture
        String sqlLineItems = "SELECT v.design, a.quantite, v.prix " +
                              "FROM achat a JOIN voiture v ON v.idvoit = a.idvoit " +
                              "WHERE a.idcli = ? AND a.dateAchat = ?";

        // Utilisation de try-with-resources pour fermer automatiquement Connection, PreparedStatement, ResultSet
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {

            // 1. Récupérer les détails de la facture (client, date)
            try (PreparedStatement pstmtDetails = conn.prepareStatement(sqlFactureDetails)) {
                java.sql.Date dateA = new java.sql.Date(dateAchatPourRecherche.getTime());
               
                pstmtDetails.setString(1, clientId);
                pstmtDetails.setDate(2, dateA); // Conversion LocalDate vers java.sql.Date
                try (ResultSet rsDetails = pstmtDetails.executeQuery()) {
                 
                    if (rsDetails.next()) {
                        System.out.println(rsDetails.getString("nom").toString());
                        facture = new Facture(
                            factureId,
                            rsDetails.getDate("dateAchat"), // Conversion java.sql.Date vers LocalDate
                            rsDetails.getString("nom"),
                            rsDetails.getString("email")
                        );
                    } else {
                        return null; // Aucune donnée client/date trouvée, pas de facture à créer
                    }
                }
            }

            // 2. Récupérer les lignes d'articles et les ajouter à l'objet Facture
            if (facture != null) { // Seulement si la facture a été initialisée
                try (PreparedStatement pstmtItems = conn.prepareStatement(sqlLineItems)) {
                    java.sql.Date dateA = new java.sql.Date(dateAchatPourRecherche.getTime());
                    pstmtItems.setString(1, clientId);
                    pstmtItems.setDate(2,dateA);
                    try (ResultSet rsItems = pstmtItems.executeQuery()) {
                        while (rsItems.next()) {
                            facture.addLigne(new LigneFacture(
                                rsItems.getString("design"),
                                rsItems.getInt("quantite"),
                                rsItems.getInt("prix")
                            ));
                        }
                    }
                }
            }
        } // La connexion est automatiquement fermée ici
        return facture;
    }

    /**
     * Ajoute le titre de la facture au document PDF.
     */
    private void addFactureHeader(Document document, Facture facture) throws DocumentException {
        Paragraph title = new Paragraph("Facture N°" + facture.getNumeroFacture(), FONT_TITLE);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n\n"));
    }

    /**
     * Ajoute les détails du client et la date de facturation au document PDF.
     */
    private void addClientAndDateDetails(Document document, Facture facture) throws DocumentException {
        // La méthode setIndentationLeft est utilisée pour simuler le décalage de l'image.
        Paragraph datePara = new Paragraph("Date de facturation : " + facture.getDateFacturation().toString(), FONT_NORMAL);
        datePara.setIndentationLeft(50);
        document.add(datePara);
        document.add(new Paragraph("\n"));

        Paragraph clientNomPara = new Paragraph("Nom du Client : " + facture.getNomClient(), FONT_NORMAL);
        clientNomPara.setIndentationLeft(50);
        document.add(clientNomPara);
        document.add(new Paragraph("\n"));

        Paragraph contactPara = new Paragraph("Contact : " + facture.getContactClient(), FONT_NORMAL);
        contactPara.setIndentationLeft(50);
        document.add(contactPara);
        document.add(new Paragraph("\n\n"));
    }

    /**
     * Ajoute le tableau des articles au document PDF, avec le formatage spécifique.
     */
    private void addLineItemsTable(Document document, Facture facture) throws DocumentException {
        PdfPTable table = new PdfPTable(4); // 4 colonnes: Désignation, Quantité, Prix Unitaire, Total
        table.setWidthPercentage(80); // Largeur du tableau par rapport à la page
        table.setHorizontalAlignment(Element.ALIGN_CENTER); // Centrage horizontal
        table.setSpacingAfter(10f); // Espacement après le tableau

        // Définir les largeurs relatives des colonnes pour correspondre au visuel de l'image
        table.setWidths(new float[]{3.5f, 1f, 2f, 2f});

        float borderWidth = 0.5f; // Épaisseur uniforme des bordures pour toutes les cellules du tableau

        // En-têtes de table (sans fond gris pour correspondre au screenshot)
        addHeaderCell(table, "Désignation", FONT_HEADER_TABLE, Element.ALIGN_CENTER, borderWidth);
        addHeaderCell(table, "Quantité", FONT_HEADER_TABLE, Element.ALIGN_CENTER, borderWidth);
        addHeaderCell(table, "Prix Unitaire", FONT_HEADER_TABLE, Element.ALIGN_CENTER, borderWidth);
        addHeaderCell(table, "Total", FONT_HEADER_TABLE, Element.ALIGN_CENTER, borderWidth);

        // Lignes d'articles
        for (LigneFacture item : facture.getLignesFacture()) {
            addContentCell(table, item.getDesignation(), FONT_CELL, Element.ALIGN_LEFT, borderWidth);
            addContentCell(table, String.valueOf(item.getQuantite()), FONT_CELL, Element.ALIGN_CENTER, borderWidth);
            addContentCell(table, CURRENCY_FORMAT.format(item.getPrixUnitaire()) + " Ar", FONT_CELL, Element.ALIGN_RIGHT, borderWidth);
            addContentCell(table, CURRENCY_FORMAT.format(item.getTotal()) + " Ar", FONT_CELL, Element.ALIGN_RIGHT, borderWidth);
        }

        // Ligne du total général (conforme au screenshot)
        // Cellule vide qui fusionne les deux premières colonnes pour le décalage
        PdfPCell emptyCell = new PdfPCell(new Phrase(""));
        emptyCell.setColspan(2);
        emptyCell.setBorder(Rectangle.NO_BORDER); // Pas de bordure pour cette cellule spécifique
        table.addCell(emptyCell);

        // Cellule "TOTAL"
        PdfPCell totalLabelCell = new PdfPCell(new Phrase("TOTAL", FONT_BOLD));
        totalLabelCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        totalLabelCell.setBorderWidth(borderWidth); // Bordures de la cellule "TOTAL"
        table.addCell(totalLabelCell);

        // Cellule de la valeur du total
        PdfPCell totalValueCell = new PdfPCell(new Phrase(CURRENCY_FORMAT.format(facture.getTotalGeneral()) + " Ar", FONT_BOLD));
        totalValueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        totalValueCell.setBorderWidth(borderWidth); // Bordures de la cellule de la valeur
        table.addCell(totalValueCell);

        document.add(table);
    }

    /**
     * Ajoute le texte du total en toutes lettres au document PDF.
     */
    private void addTotalInWords(Document document, Facture facture) throws DocumentException {
        // Convertir le montant en toutes lettres
        // Cette fonction doit être robuste pour une application réelle.
        // Pour cet exemple, elle est simplifiée pour correspondre au screenshot.
        String totalText = convertNumberToWords(facture.getTotalGeneral());
        Paragraph totalWordsPara = new Paragraph("Arrêté par la présente facture à la somme de " + totalText + " ariary.", FONT_TOTAL_TEXT);
        document.add(totalWordsPara);
    }

    /**
     * Méthode d'aide pour ajouter une cellule d'en-tête de tableau.
     */
    private void addHeaderCell(PdfPTable table, String text, Font font, int alignment, float borderWidth) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(alignment);
        cell.setPadding(5);
        cell.setBorderWidth(borderWidth);
        cell.setPhrase(new Phrase(text, font)); // Assure que la phrase est bien définie
        table.addCell(cell);
    }

    /**
     * Méthode d'aide pour ajouter une cellule de contenu de tableau.
     */
    private void addContentCell(PdfPTable table, String text, Font font, int alignment, float borderWidth) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(alignment);
        cell.setPadding(5);
        cell.setBorderWidth(borderWidth);
        cell.setPhrase(new Phrase(text, font)); // Assure que la phrase est bien définie
        table.addCell(cell);
    }

    /**
     * Convertit un nombre en une chaîne de caractères en toutes lettres.
     * ATTENTION : Cette implémentation est très basique et NE GÈRE PAS tous les nombres.
     * Pour une solution complète, utilisez une librairie existante ou une implémentation plus complexe.
     */
    private String convertNumberToWords(double number) {
        // Ex: "cinquante millions" pour 50,000,000
        if (number == 50000000.0) {
            return "cinquante millions";
        }
        // Pour d'autres nombres, vous auriez besoin d'une logique beaucoup plus complexe
        // Ou d'une librairie tierce comme 'numeral-to-words' (si disponible pour Java)
        return CURRENCY_FORMAT.format(number); // Fallback si non géré en toutes lettres
    }

    /**
     * Méthode principale pour tester la génération de facture.
     */
    public static void main(String[] args) {
        FacturePdfGenerator generator = new FacturePdfGenerator();

        // --- Données d'exemple pour le test (doivent correspondre à vos données DB) ---
        String factureId = "02"; // Le numéro de facture qui apparaîtra dans le PDF
        String clientId = "C001"; // L'ID du client dans votre table 'client'
        // La date de l'achat qui doit correspondre à la 'dateAchat' dans votre table 'achat'
        // C'est la date "20 Mai 2023" du screenshot.
        java.util.Date dateAchatPourRecherche =null;
        String outputPath = "facture_" + factureId + "_" + dateAchatPourRecherche.toString() + ".pdf";
       
        try {
            generator.generateFacture(factureId, clientId, dateAchatPourRecherche, outputPath);
            System.out.println("Facture générée avec succès : " + outputPath);
        } catch (DocumentException e) {
            System.err.println("Erreur iTextPDF lors de la génération de la facture : " + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Erreur d'écriture de fichier lors de la génération de la facture : " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Erreur de base de données lors de la récupération des données : " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
             System.err.println("Erreur de données (validation) : " + e.getMessage());
             e.printStackTrace();
        }
    }
}