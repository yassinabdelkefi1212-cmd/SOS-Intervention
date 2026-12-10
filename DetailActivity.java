package tn.fsegt.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;

/**
 * Activité 2 : La Fiche d'Intervention.
 * Te5ou el données men MainActivity w twarri el profil el kemel mta3 l'expert,
 * m3a 3 boutons (Appeler / Localiser / Demander un devis) b'Intents implicites.
 *
 * Auteur : Yassin Abdelkefi
 */
public class DetailActivity extends AppCompatActivity {

    // el signature elli lezem tkoun fi e5er el message (nom w prénom kemlin)
    private static final String SIGNATURE = "Yassin Abdelkefi";

    private String nom;
    private String specialite;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // bouton "retour" fel barre el fou9aniya
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 1) njibou el données elli tb3athou b'el clés YA_...
        Intent intent = getIntent();
        nom = intent.getStringExtra(MainActivity.YA_EXPERT_NOM);
        specialite = intent.getStringExtra(MainActivity.YA_EXPERT_SPECIALITE);
        double tarif = intent.getDoubleExtra(MainActivity.YA_EXPERT_TARIF, 0);
        telephone = intent.getStringExtra(MainActivity.YA_EXPERT_TELEPHONE);
        email = intent.getStringExtra(MainActivity.YA_EXPERT_EMAIL);
        latitude = intent.getDoubleExtra(MainActivity.YA_EXPERT_LATITUDE, 0);
        longitude = intent.getDoubleExtra(MainActivity.YA_EXPERT_LONGITUDE, 0);
        boolean disponible = intent.getBooleanExtra(MainActivity.YA_EXPERT_DISPONIBLE, false);
        int icone = intent.getIntExtra(MainActivity.YA_EXPERT_ICONE, R.drawable.ic_electromenager);
        int position = intent.getIntExtra(MainActivity.YA_EXPERT_POSITION, 0);
        int total = intent.getIntExtra(MainActivity.YA_EXPERT_TOTAL, 0);

        // 2) nrab6ou el views
        ImageView imgIcone = findViewById(R.id.imgIconeDetail);
        TextView tvRang = findViewById(R.id.tvRang);
        TextView tvNom = findViewById(R.id.tvNomDetail);
        TextView tvSpecialite = findViewById(R.id.tvSpecialiteDetail);
        TextView tvDisponibilite = findViewById(R.id.tvDisponibilite);
        TextView tvTarif = findViewById(R.id.tvTarifDetail);
        TextView tvTelephone = findViewById(R.id.tvTelephoneDetail);
        TextView tvEmail = findViewById(R.id.tvEmailDetail);
        TextView tvPosition = findViewById(R.id.tvPositionGps);

        // 3) n3abiw el profil
        imgIcone.setImageResource(icone);
        // position tebda men 0 -> nzidou 1 : "Intervenant n°4 sur 12"
        tvRang.setText(getString(R.string.rang_intervenant, position + 1, total));
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText(ExpertAdapter.formaterTarif(tarif));
        tvTelephone.setText(telephone);
        tvEmail.setText(email);
        tvPosition.setText(String.format(Locale.US, "%.4f , %.4f", latitude, longitude));

        if (disponible) {
            tvDisponibilite.setText(R.string.statut_disponible);
            tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.vert_dispo));
        } else {
            tvDisponibilite.setText(R.string.statut_indisponible);
            tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.rouge_indispo));
        }

        // 4) el 3 boutons mta3 el actions rapides
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        btnAppeler.setOnClickListener(v -> appeler());
        btnLocaliser.setOnClickListener(v -> localiser());
        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    /**
     * Appeler : ACTION_DIAL y7ell el composeur m3abbi b'el numéro
     * (ma y3aytch wa7dou -> ma yest7a99ch permission CALL_PHONE).
     */
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        lancerIntentImplicite(intent, getString(R.string.erreur_appel));
    }

    /**
     * Localiser : ACTION_VIEW b'URI "geo:" y7ell application mta3 el cartes
     * 3al coordonnées GPS mta3 l'expert (m3a marqueur b'esmou).
     */
    private void localiser() {
        String coord = String.format(Locale.US, "%f,%f", latitude, longitude);
        Uri geo = Uri.parse("geo:" + coord + "?q=" + coord + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, geo);
        lancerIntentImplicite(intent, getString(R.string.erreur_carte));
    }

    /**
     * Demander un devis : ACTION_SENDTO b'"mailto:" -> application Email
     * m3a destinataire + objet + corps m3abbiyin.
     * El message lezem youfa b'el signature : "Yassin Abdelkefi".
     */
    private void demanderDevis() {
        String objet = "Demande de devis - " + specialite + " (" + nom + ")";
        String corps = "Bonjour " + nom + ",\n\n"
                + "Je vous contacte via l'application SOS Intervention.\n"
                + "J'ai besoin de vos services en tant que " + specialite
                + " pour une intervention urgente à domicile.\n"
                + "Pourriez-vous m'envoyer un devis estimatif ainsi que vos disponibilités ?\n\n"
                + "Merci d'avance.\n\n"
                + "Cordialement,\n"
                + SIGNATURE; // 1) el message youfa b'el nom w prénom kemlin

        // 2) n7ottou el destinataire, objet w corps fel URI (ye5dem m3a ay app mail)
        String uriMail = "mailto:" + email
                + "?subject=" + Uri.encode(objet)
                + "&body=" + Uri.encode(corps);

        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse(uriMail));
        // 3) w zeda fel extras (ba3dh el applications ya9raw ken hedhom)
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intent.putExtra(Intent.EXTRA_SUBJECT, objet);
        intent.putExtra(Intent.EXTRA_TEXT, corps);

        lancerIntentImplicite(intent, getString(R.string.erreur_email));
    }

    /**
     * Sécurisation : 9bal kol startActivity() lel Intent implicite,
     * nthabtou elli fama application compatible b'resolveActivity().
     * Ken ma famech -> Toast explicite.
     */
    private void lancerIntentImplicite(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }

    // flèche "retour" -> nsakkrou el activité w nraj3ou lel annuaire
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
