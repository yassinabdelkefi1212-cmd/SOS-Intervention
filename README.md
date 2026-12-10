# SOS Intervention — Mini-Projet DS2

**Développement Mobile — 3ème BI — FSEGT — 2026-2027**
**Réalisé par : Yassin Abdelkefi — A06**

Application Android native (Java) servant d'annuaire d'intervenants spécialisés dans les urgences domestiques (plombier, serrurier, électricien, réparateur de machine à café, réparateur télécom, électroménager, vitrier).

## Structure du projet

```
app/src/main/
├── AndroidManifest.xml          (déclaration des activités + <queries> pour Android 11+)
├── java/tn/fsegt/sosintervention/
│   ├── Expert.java              (modèle de données)
│   ├── ExpertAdapter.java       (hérite de ArrayAdapter<Expert>)
│   ├── MainActivity.java        (Activité 1 : l'annuaire)
│   └── DetailActivity.java      (Activité 2 : la fiche d'intervention)
└── res/
    ├── layout/activity_main.xml, item_expert.xml, activity_detail.xml
    ├── drawable/ (icônes des spécialités, pastilles verte/rouge, fonds)
    └── values/ (strings, colors, themes)
```

## Fonctionnalités demandées

| Exigence de l'énoncé | Où elle est réalisée |
|---|---|
| Classe `Expert` avec les 9 attributs | `Expert.java` |
| `ArrayList<Expert>` d'au moins 12 experts (dispo/indispo) | `MainActivity.chargerExperts()` (14 experts) |
| CheckBox « Afficher uniquement les disponibles » | `activity_main.xml` |
| `ListView` + `ExpertAdapter extends ArrayAdapter<Expert>` | `MainActivity`, `ExpertAdapter` |
| Ligne : icône, nom en gras, spécialité, tarif « 45 DT/h », pastille verte/rouge | `item_expert.xml` + `getView()` |
| Indisponible **et** tarif > 50 DT → fond gris clair + tarif rouge barré | `ExpertAdapter.getView()` (étape 6) |
| Rafraîchissement sans nouvelle instance de l'adapter | `MainActivity.appliquerFiltre()` : `clear()` + `addAll()` + `notifyDataSetChanged()` |
| Intent explicite vers `DetailActivity` avec toutes les infos + position | `MainActivity.ouvrirDetail()` |
| « Intervenant n°4 sur 12 » | `DetailActivity` (`tvRang`) |
| Appeler (`ACTION_DIAL`) | `DetailActivity.appeler()` |
| Localiser (`ACTION_VIEW` + `geo:`) | `DetailActivity.localiser()` |
| Demander un devis (`ACTION_SENDTO` + `mailto:`) avec destinataire, objet, corps | `DetailActivity.demanderDevis()` |
| Signature « Yassin Abdelkefi » à la fin du message | constante `SIGNATURE` |
| `resolveActivity(getPackageManager())` + Toast si aucune application | `DetailActivity.lancerIntentImplicite()` |
| Clés `putExtra` préfixées par les initiales | `YA_EXPERT_NOM`, `YA_EXPERT_TARIF`, … |
| Code commenté en arabe (avec les chiffres) | tous les fichiers Java/XML |

### Cas de test de la règle d'affichage

- Sami Trabelsi (indispo, 60 DT), Mohamed Chaabane (indispo, 70 DT), Hatem Sassi (indispo, 65 DT), Ines Ayari (indispo, 75 DT) → **gris + rouge barré**
- Walid Jaziri (indispo, 40 DT) et Fares Hamdi (indispo, **50 DT pile**) → style normal (la condition est *strictement* > 50)
- Amine Bouaziz (55 DT) et Salma Ferchichi (52 DT) sont disponibles → style normal

## Lancer le projet

1. Ouvrir le dossier dans **Android Studio** (File → Open).
2. Laisser Gradle se synchroniser.
3. Lancer sur un émulateur ou un téléphone (Android 7.0 / API 24 minimum).
