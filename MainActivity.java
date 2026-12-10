package tn.fsegt.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Activité 1 : L'Annuaire.
 * Twarri lista mta3 el experts m3a filtre "Afficher uniquement les disponibles".
 *
 * Auteur : Yassin Abdelkefi
 */
public class MainActivity extends AppCompatActivity {

    // ===== Clés mta3 el putExtra : préfixées b'el initiales YA (Yassin Abdelkefi) =====
    public static final String YA_EXPERT_NOM = "YA_EXPERT_NOM";
    public static final String YA_EXPERT_SPECIALITE = "YA_EXPERT_SPECIALITE";
    public static final String YA_EXPERT_TARIF = "YA_EXPERT_TARIF";
    public static final String YA_EXPERT_TELEPHONE = "YA_EXPERT_TELEPHONE";
    public static final String YA_EXPERT_EMAIL = "YA_EXPERT_EMAIL";
    public static final String YA_EXPERT_LATITUDE = "YA_EXPERT_LATITUDE";
    public static final String YA_EXPERT_LONGITUDE = "YA_EXPERT_LONGITUDE";
    public static final String YA_EXPERT_DISPONIBLE = "YA_EXPERT_DISPONIBLE";
    public static final String YA_EXPERT_ICONE = "YA_EXPERT_ICONE";
    public static final String YA_EXPERT_POSITION = "YA_EXPERT_POSITION";
    public static final String YA_EXPERT_TOTAL = "YA_EXPERT_TOTAL";

    // 1) lista el kbira : fiha l'experts el kol (ma tetbaddalch)
    private final ArrayList<Expert> tousLesExperts = new ArrayList<>();

    // 2) lista elli mrabta bel adapter : hiya elli tetbaddel ki nfiltriw
    private final ArrayList<Expert> expertsAffiches = new ArrayList<>();

    // 3) adapter wa7ed bark, na3mlouh mara wa7da fel onCreate()
    private ExpertAdapter adapter;

    private CheckBox cbDisponibles;
    private TextView tvCompteur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 4) nrab6ou el views
        cbDisponibles = findViewById(R.id.cbDisponibles);
        tvCompteur = findViewById(R.id.tvCompteur);
        ListView lvExperts = findViewById(R.id.lvExperts);

        // 5) n3abiw el ArrayList fel mémoire (12 experts w akthar)
        chargerExperts();

        // 6) au départ nwarriw kol chay
        expertsAffiches.addAll(tousLesExperts);

        // 7) na3mlou l'adapter MARA WA7DA bark
        adapter = new ExpertAdapter(this, expertsAffiches);
        lvExperts.setAdapter(adapter);
        mettreAJourCompteur();

        // 8) filtre dynamique : ki ycocher / ydécocher -> nbadlou el contenu
        //    mta3 nafs l'adapter (bla ma na3mlou new ExpertAdapter)
        cbDisponibles.setOnCheckedChangeListener(
                (bouton, estCoche) -> appliquerFiltre(estCoche));

        // 9) clic 3la star -> n7allou DetailActivity b'Intent explicite
        lvExperts.setOnItemClickListener((parent, vue, position, id) -> {
            Expert expert = adapter.getItem(position);
            if (expert != null) {
                ouvrirDetail(expert, position);
            }
        });
    }

    /**
     * Filtre : n3abiw nafs l'adapter b'el experts el mnasbin.
     * clear() + addAll() + notifyDataSetChanged() 3la l'instance el mawjouda.
     */
    private void appliquerFiltre(boolean uniquementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : tousLesExperts) {
            // ken el filtre mcochi, na5dhou ken el disponibles
            if (!uniquementDisponibles || e.isEstDisponible()) {
                resultat.add(e);
            }
        }

        adapter.setNotifyOnChange(false); // bech ma ya3melch refresh 2 marrat
        adapter.clear();
        adapter.addAll(resultat);
        adapter.notifyDataSetChanged();   // refresh wa7ed bark

        mettreAJourCompteur();
    }

    // n7ottou 3adad el experts elli ybanou fel écran
    private void mettreAJourCompteur() {
        tvCompteur.setText(getString(R.string.compteur_experts,
                adapter.getCount(), tousLesExperts.size()));
    }

    /**
     * Intent explicite lel DetailActivity :
     * nab3thou kol el ma3loumet + position fel lista el ma3roudha.
     */
    private void ouvrirDetail(Expert expert, int position) {
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(YA_EXPERT_NOM, expert.getNom());
        intent.putExtra(YA_EXPERT_SPECIALITE, expert.getSpecialite());
        intent.putExtra(YA_EXPERT_TARIF, expert.getTarifHoraire());
        intent.putExtra(YA_EXPERT_TELEPHONE, expert.getTelephone());
        intent.putExtra(YA_EXPERT_EMAIL, expert.getEmail());
        intent.putExtra(YA_EXPERT_LATITUDE, expert.getLatitude());
        intent.putExtra(YA_EXPERT_LONGITUDE, expert.getLongitude());
        intent.putExtra(YA_EXPERT_DISPONIBLE, expert.isEstDisponible());
        intent.putExtra(YA_EXPERT_ICONE, expert.getIconeResId());
        intent.putExtra(YA_EXPERT_POSITION, position);           // position (0, 1, 2 ...)
        intent.putExtra(YA_EXPERT_TOTAL, adapter.getCount());    // 3adad el lista el ma3roudha
        startActivity(intent);
    }

    /**
     * 12 experts (disponibles w indisponibles) fel Grand Tunis.
     * Fama experts indisponibles b'tarif > 50 DT bech nchoufou el style el gris/barré.
     */
    private void chargerExperts() {
        // 1. Plombier - disponible
        tousLesExperts.add(new Expert("Karim Ben Salah", "Plombier",
                45, "+21698123456", "karim.bensalah@sos-intervention.tn",
                36.8065, 10.1815, true, R.drawable.ic_plombier));

        // 2. Serrurier - indisponible w > 50 DT -> gris + barré
        tousLesExperts.add(new Expert("Sami Trabelsi", "Serrurier",
                60, "+21622345678", "sami.trabelsi@sos-intervention.tn",
                36.8189, 10.1658, false, R.drawable.ic_serrurier));

        // 3. Réparateur machine à café - disponible
        tousLesExperts.add(new Expert("Hela Gharbi", "Réparateur machine à café",
                35, "+21655987321", "hela.gharbi@sos-intervention.tn",
                36.8530, 10.3233, true, R.drawable.ic_cafe));

        // 4. Électricien - indisponible ama tarif <= 50 -> style 3adi
        tousLesExperts.add(new Expert("Walid Jaziri", "Électricien",
                40, "+21697456123", "walid.jaziri@sos-intervention.tn",
                36.8000, 10.1800, false, R.drawable.ic_electricien));

        // 5. Réparateur Télécom - disponible
        tousLesExperts.add(new Expert("Amine Bouaziz", "Réparateur Télécom",
                55, "+21623111222", "amine.bouaziz@sos-intervention.tn",
                36.8625, 10.1956, true, R.drawable.ic_telecom));

        // 6. Plombier - indisponible w > 50 DT -> gris + barré
        tousLesExperts.add(new Expert("Mohamed Chaabane", "Plombier",
                70, "+21650222333", "mohamed.chaabane@sos-intervention.tn",
                36.7564, 10.2311, false, R.drawable.ic_plombier));

        // 7. Électroménager - disponible
        tousLesExperts.add(new Expert("Nadia Mejri", "Réparateur électroménager",
                38.5, "+21698333444", "nadia.mejri@sos-intervention.tn",
                36.8402, 10.2390, true, R.drawable.ic_electromenager));

        // 8. Vitrier - indisponible w tarif = 50 pile -> PAS de style (lezem > 50)
        tousLesExperts.add(new Expert("Fares Hamdi", "Vitrier",
                50, "+21629444555", "fares.hamdi@sos-intervention.tn",
                36.7275, 10.2167, false, R.drawable.ic_vitrier));

        // 9. Serrurier - disponible
        tousLesExperts.add(new Expert("Rania Khelifi", "Serrurier",
                48, "+21652555666", "rania.khelifi@sos-intervention.tn",
                36.8780, 10.3250, true, R.drawable.ic_serrurier));

        // 10. Électricien - indisponible w > 50 DT -> gris + barré
        tousLesExperts.add(new Expert("Hatem Sassi", "Électricien",
                65, "+21694666777", "hatem.sassi@sos-intervention.tn",
                36.8441, 10.1300, false, R.drawable.ic_electricien));

        // 11. Réparateur machine à café - disponible
        tousLesExperts.add(new Expert("Youssef Mansour", "Réparateur machine à café",
                42, "+21626777888", "youssef.mansour@sos-intervention.tn",
                36.8986, 10.1872, true, R.drawable.ic_cafe));

        // 12. Réparateur Télécom - indisponible w > 50 DT -> gris + barré
        tousLesExperts.add(new Expert("Ines Ayari", "Réparateur Télécom",
                75, "+21658888999", "ines.ayari@sos-intervention.tn",
                36.8150, 10.0950, false, R.drawable.ic_telecom));

        // 13. Électroménager - disponible (bonus)
        tousLesExperts.add(new Expert("Omar Dridi", "Réparateur électroménager",
                30, "+21699000111", "omar.dridi@sos-intervention.tn",
                36.7800, 10.1650, true, R.drawable.ic_electromenager));

        // 14. Vitrier - disponible (bonus)
        tousLesExperts.add(new Expert("Salma Ferchichi", "Vitrier",
                52, "+21621999000", "salma.ferchichi@sos-intervention.tn",
                36.8870, 10.1850, true, R.drawable.ic_vitrier));
    }
}
