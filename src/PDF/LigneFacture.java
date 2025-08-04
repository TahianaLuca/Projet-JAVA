/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PDF;

/**
 *
 * @author Elysé
 */
public class LigneFacture {
    private String designation;
    private int quantite;
    private double prixUnitaire;
    private double total; // Le total pour cette ligne (quantite * prixUnitaire)

    /**
     * Constructeur pour créer une nouvelle ligne de facture.
     * Le total est calculé automatiquement à la création.
     *
     * @param designation La description de l'article (ex: MITSUBISHI, PEUGEOT).
     * @param quantite La quantité de l'article acheté.
     * @param prixUnitaire Le prix d'une seule unité de l'article.
     */
    public LigneFacture(String designation, int quantite, double prixUnitaire) {
        // Validation basique des entrées
        if (designation == null || designation.trim().isEmpty()) {
            throw new IllegalArgumentException("La désignation ne peut pas être vide.");
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être un nombre positif.");
        }
        if (prixUnitaire < 0) { // Le prix unitaire peut être 0 pour des articles gratuits ou promotionnels
            throw new IllegalArgumentException("Le prix unitaire ne peut pas être négatif.");
        }

        this.designation = designation;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.total = quantite * prixUnitaire; // Calcul du total de la ligne
    }

    // --- Getters ---
    public String getDesignation() {
        return designation;
    }

    public int getQuantite() {
        return quantite;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public double getTotal() {
        return total;
    }
    
}
