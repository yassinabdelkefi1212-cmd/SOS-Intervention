package tn.fsegt.sosintervention;

/**
 * Classe Expert : el modele mta3 l'ouvrier / l'expert.
 * Kol expert 3andou esm, spécialité, tarif, coordonnées w disponibilité.
 *
 * Auteur : Yassin Abdelkefi
 */
public class Expert {

    // el attributs elli talbinhom fel énoncé
    private String nom;
    private String specialite;
    private double tarifHoraire;   // bel dinar (DT)
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;        // reference l'icone fel drawable

    // constructeur kemel : n3abiw bih kol chay mara wa7da
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // ===== Getters : bech na9raw el valeurs =====

    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean isEstDisponible() {
        return estDisponible;
    }

    public int getIconeResId() {
        return iconeResId;
    }

    // ===== Setters : bech nbadlou el valeurs ki yelzem =====

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public void setTarifHoraire(double tarifHoraire) {
        this.tarifHoraire = tarifHoraire;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setEstDisponible(boolean estDisponible) {
        this.estDisponible = estDisponible;
    }

    public void setIconeResId(int iconeResId) {
        this.iconeResId = iconeResId;
    }

    // twali ta3tina texte sghir lel debug (Logcat)
    @Override
    public String toString() {
        return nom + " - " + specialite + " (" + tarifHoraire + " DT/h)";
    }
}
