package com.example.list_adapter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            RecyclerView rv = findViewById(R.id.recyclerView);
            rv.setLayoutManager(new LinearLayoutManager(this));

            FruitAdapter adapter = new FruitAdapter();
            rv.setAdapter(adapter);

            // Récupération des éléments de l'interface
            EditText editFruitName = findViewById(R.id.editFruitName);
            Button btnAdd = findViewById(R.id.btnAdd);
            Button btnDel = findViewById(R.id.btnDel);

            // Action d'ajout
            btnAdd.setOnClickListener(v -> {
                String fruitName = editFruitName.getText().toString().trim();

                // Vérifier que le champ n'est pas vide
                if (!fruitName.isEmpty()) {
                    adapter.addItem(fruitName); // Ajouter le fruit tapé
                    editFruitName.setText(""); // Vider le champ de texte
                    rv.scrollToPosition(0); // Remonter en haut de la liste
                } else {
                    Toast.makeText(this, "Veuillez entrer un nom de fruit", Toast.LENGTH_SHORT).show();
                }
            });

            // Action de suppression
            btnDel.setOnClickListener(v -> {
                adapter.removeItem(0);
            });
        }
    }