📱 Gestion des Étudiants — Android SQLite

Application Android de gestion d'étudiants avec base de données SQLite locale.

🎥 Démonstration

https://github.com/user-attachments/assets/95ebcd77-079f-4a85-9918-d836b1b3ca3b

🏗️ Structure du projet
app/src/main/java/com/example/app/
├── MainActivity.java              # Interface utilisateur
├── classes/
│   └── Etudiant.java              # Modèle métier
├── util/
│   └── MySQLiteHelper.java        # Helper SQLite
└── service/
    └── EtudiantService.java       # Service CRUD

🗄️ Base de données
ParamètreValeurNomecoleTableetudiantColonnesid (PK auto), nom, prenom

⚙️ Méthodes CRUD
MéthodeDescriptioncreate(Etudiant e)Insère un nouvel étudiantfindById(int id)Retourne un étudiant par IDfindAll()Retourne tous les étudiantsupdate(Etudiant e)Met à jour un étudiantdelete(Etudiant e)Supprime un étudiantdeleteAll()Vide la table
