package com.example.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;

import java.util.List;

import com.example.app.classes.Etudiant;
import com.example.app.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    private EditText nom, prenom, id;
    private MaterialButton btnValider, btnChercher, btnSupprimer;
    private TextView res;
    private EtudiantService es;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        es = new EtudiantService(this);

        nom          = findViewById(R.id.nom);
        prenom       = findViewById(R.id.prenom);
        id           = findViewById(R.id.id);
        res          = findViewById(R.id.res);
        btnValider   = findViewById(R.id.bn);
        btnChercher  = findViewById(R.id.load);
        btnSupprimer = findViewById(R.id.delete);

        // ── Valider ──────────────────────────────────────────
        btnValider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = nom.getText().toString().trim();
                String p = prenom.getText().toString().trim();

                if (n.isEmpty() || p.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Remplir Nom et Prénom", Toast.LENGTH_SHORT).show();
                    return;
                }

                es.create(new Etudiant(n, p));
                nom.setText("");
                prenom.setText("");

                // Afficher tous les étudiants avec leurs IDs réels
                StringBuilder sb = new StringBuilder();
                for (Etudiant e : es.findAll()) {
                    sb.append("ID=").append(e.getId())
                            .append(" → ").append(e.getNom())
                            .append(" ").append(e.getPrenom())
                            .append("\n");
                }
                res.setText(sb.toString());

                Toast.makeText(MainActivity.this,
                        "Étudiant ajouté !", Toast.LENGTH_SHORT).show();
            }
        });

        // ── Chercher ─────────────────────────────────────────
        btnChercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt = id.getText().toString().trim();

                if (txt.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Saisir un ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                Etudiant e = es.findById(Integer.parseInt(txt));
                if (e == null) {
                    res.setText("");
                    Toast.makeText(MainActivity.this,
                            "Étudiant introuvable", Toast.LENGTH_SHORT).show();
                    return;
                }

                res.setText("ID=" + e.getId() + " → " + e.getNom() + " " + e.getPrenom());
            }
        });

        // ── Supprimer ─────────────────────────────────────────
        btnSupprimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt = id.getText().toString().trim();

                if (txt.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Saisir un ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                Etudiant e = es.findById(Integer.parseInt(txt));
                if (e == null) {
                    Toast.makeText(MainActivity.this,
                            "Aucun étudiant à supprimer", Toast.LENGTH_SHORT).show();
                    return;
                }

                es.delete(e);
                res.setText("");
                id.setText("");
                Toast.makeText(MainActivity.this,
                        "Étudiant supprimé !", Toast.LENGTH_SHORT).show();
            }
        });
    }
}