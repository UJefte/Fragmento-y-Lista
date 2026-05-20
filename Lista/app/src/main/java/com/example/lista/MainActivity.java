package com.example.lista;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.principal);

        Button btnAnimales = findViewById(R.id.btnSeccionAnimales);
        Button btnMario = findViewById(R.id.btnSeccionMario);

        btnAnimales.setOnClickListener(v -> remplazarFragmento(new AnimalesFragment()));
        btnMario.setOnClickListener(v -> remplazarFragmento(new MarioFragment()));

        // Carga inicial
        if (savedInstanceState == null) {
            remplazarFragmento(new AnimalesFragment());
        }
    }

    public void remplazarFragmento(Fragment fragmento) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.contenedorFragmentos, fragmento);
        transaction.commit();
    }
}
