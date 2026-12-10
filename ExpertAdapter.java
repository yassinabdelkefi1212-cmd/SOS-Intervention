package tn.fsegt.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.List;
import java.util.Locale;

/**
 * ExpertAdapter : adapter personnalisé elli ywarri kol expert fi star (item_expert.xml).
 * Lezem yhérité men ArrayAdapter<Expert> (kima talbin fel énoncé).
 *
 * Auteur : Yassin Abdelkefi
 */
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // el 7add mta3 el tarif elli ba3dou nbadlou el style (strictement > 50 DT)
    private static final double SEUIL_TARIF = 50.0;

    private final LayoutInflater inflater;

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        // 0 5ater na3mlou el layout mte3na wa7edna fel getView()
        super(context, 0, experts);
        this.inflater = LayoutInflater.from(context);
    }

    // ViewHolder : bech ma n3awdouch findViewById kol mara (performance a7sen)
    private static class ViewHolder {
        ImageView imgIcone;
        TextView tvNom;
        TextView tvSpecialite;
        TextView tvTarif;
        View vuePastille;
        int couleurTarifDefaut; // n7afdhou 3al couleur el asliya mta3 el tarif
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        // 1) ken ma famech view 9dima, n3amlou inflate lel layout jdid
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_expert, parent, false);
            holder = new ViewHolder();
            holder.imgIcone = convertView.findViewById(R.id.imgIcone);
            holder.tvNom = convertView.findViewById(R.id.tvNom);
            holder.tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
            holder.tvTarif = convertView.findViewById(R.id.tvTarif);
            holder.vuePastille = convertView.findViewById(R.id.vuePastille);
            holder.couleurTarifDefaut = holder.tvTarif.getCurrentTextColor();
            convertView.setTag(holder);
        } else {
            // 2) sinon n3awdou nesta3mlou el view el 9dima (recyclage)
            holder = (ViewHolder) convertView.getTag();
        }

        // 3) njibou l'expert elli fel position hedhi
        Expert expert = getItem(position);
        if (expert == null) {
            return convertView;
        }

        // 4) n3abiw el données fel views
        holder.imgIcone.setImageResource(expert.getIconeResId());
        holder.tvNom.setText(expert.getNom());
        holder.tvSpecialite.setText(expert.getSpecialite());
        holder.tvTarif.setText(formaterTarif(expert.getTarifHoraire()));

        // 5) pastille : 5adhra ken disponible, 7amra sinon
        if (expert.isEstDisponible()) {
            holder.vuePastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            holder.vuePastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // 6) règle d'affichage conditionnel :
        //    ken l'expert INDISPONIBLE w tarif mte3ou > 50 DT
        //    -> fond gris clair + tarif b'a7mar w barré
        boolean styleSpecial = !expert.isEstDisponible()
                && expert.getTarifHoraire() > SEUIL_TARIF;

        if (styleSpecial) {
            convertView.setBackgroundColor(
                    ContextCompat.getColor(getContext(), R.color.gris_clair));
            holder.tvTarif.setTextColor(Color.RED);
            holder.tvTarif.setPaintFlags(
                    holder.tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 7) style par défaut : lezem nraj3ouh 5ater el view tnajem tkoun recyclée
            convertView.setBackgroundColor(Color.TRANSPARENT);
            holder.tvTarif.setTextColor(holder.couleurTarifDefaut);
            holder.tvTarif.setPaintFlags(
                    holder.tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }

    // ex. : 45.0 -> "45 DT/h" , 37.5 -> "37.5 DT/h"
    public static String formaterTarif(double tarif) {
        if (tarif == Math.floor(tarif)) {
            return String.format(Locale.FRANCE, "%d DT/h", (long) tarif);
        }
        return String.format(Locale.FRANCE, "%.1f DT/h", tarif);
    }
}
