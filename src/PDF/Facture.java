/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PDF;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections; // Pour Collections.unmodifiableList
import java.util.List;

/**
 * Représente l'intégralité d'une facture, y compris les détails du client,
 * les informations de la facture (numéro, date) et la liste des articles.
 */
public class Facture {
    private String numeroFacture;
    private java.util.Date dateFacturation;
    private String nomClient;
    private String contactClient; // Numéro de téléphone du client
    private List<LigneFacture> lignesFacture; // Liste des articles de la facture
    private double totalGeneral; // Le total cumulé de toutes les lignes de facture

    /**
     * Constructeur pour créer une nouvelle facture.
     *
     * @param numeroFacture Le numéro unique de la facture (ex: "02").
     * @param dateFacturation La date à laquelle la facture a été émise.
     * @param nomClient Le nom complet du client.
     * @param contactClient Le numéro de téléphone du client.
     */
    public Facture(String numeroFacture, java.util.Date dateFacturation, String nomClient, String contactClient) {
        // Validation des arguments du constructeur
        if (numeroFacture == null || numeroFacture.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de facture ne peut pas être vide.");
        }
        if (dateFacturation == null) {
            throw new IllegalArgumentException("La date de facturation ne peut pas être nulle.");
        }
        if (nomClient == null || nomClient.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du client ne peut pas être vide.");
        }
        // Le contact client peut potentiellement être vide, selon les exigences

        this.numeroFacture = numeroFacture;
        this.dateFacturation = dateFacturation;
        this.nomClient = nomClient;
        this.contactClient = contactClient;
        this.lignesFacture = new ArrayList<>(); // Initialise une liste vide pour les lignes
        this.totalGeneral = 0.0; // Initialise le total à zéro
    }

    /**
     * Ajoute une ligne d'article à la facture et met à jour le total général.
     *
     * @param ligne L'objet LigneFacture à ajouter.
     */
    public void addLigne(LigneFacture ligne) {
        if (ligne == null) {
            throw new IllegalArgumentException("La ligne de facture à ajouter ne peut pas être nulle.");
        }
        this.lignesFacture.add(ligne);
        calculateTotalGeneral(); // Recalcule le total général à chaque ajout
    }

    /**
     * Recalcule le total général de la facture en sommant les totaux de toutes les lignes.
     * Cette méthode est appelée automatiquement lors de l'ajout d'une ligne.
     */
    private void calculateTotalGeneral() {
        this.totalGeneral = 0.0;
        for (LigneFacture ligne : lignesFacture) {
            this.totalGeneral += ligne.getTotal();
        }
    }

    // --- Getters ---
    public String getNumeroFacture() {
        return numeroFacture;
    }

    public java.util.Date getDateFacturation() {
        return dateFacturation;
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getContactClient() {
        return contactClient;
    }

    /**
     * Retourne une vue non modifiable de la liste des lignes de facture.
     * Cela protège la liste interne des modifications externes non contrôlées.
     * @return Une liste de LigneFacture en lecture seule.
     */
    public List<LigneFacture> getLignesFacture() {
        return Collections.unmodifiableList(lignesFacture);
    }

    public double getTotalGeneral() {
        return totalGeneral;
    }
}

