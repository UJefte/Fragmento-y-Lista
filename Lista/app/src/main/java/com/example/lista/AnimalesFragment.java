package com.example.lista;

import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

public class AnimalesFragment extends Fragment {

    private ImageView imgAnimal;
    private TextView txtDescripcion;
    private MediaPlayer mediaPlayer;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_animales, container, false);

        imgAnimal = view.findViewById(R.id.imgAnimal);
        txtDescripcion = view.findViewById(R.id.txtDescripcion);

        ImageButton btnPerro = view.findViewById(R.id.btnBolitaPerro);
        ImageButton btnGato = view.findViewById(R.id.btnBolitaGato);
        ImageButton btnVaca = view.findViewById(R.id.btnBolitaVaca);

        btnPerro.setOnClickListener(v -> mostrarAnimal(R.drawable.perro, R.raw.perrom, 
                "🐕 PERRO\nEl amigo de cuatro patas que te ama más que a sí mismo. Experto en saltos imposibles, movimiento de cola hipnotizante y en pedir comida con ojitos irresistibles."));

        btnGato.setOnClickListener(v -> mostrarAnimal(R.drawable.gato, R.raw.gatom, 
                "🐱 GATO\nDivo felino que cree ser dueño de tu casa. Especialista en ignorarte estratégicamente, dormir en lugares incómodos y atacar tus pies sin motivo aparente."));

        btnVaca.setOnClickListener(v -> mostrarAnimal(R.drawable.vaca, R.raw.vacam, 
                "🐄 VACA\nDama amable del campo que produce leche mágica. Pasatiempo favorito: rumiar (pensar en cosas profundas), mirar fijamente a los humanos y moverse en cámara lenta."));

        return view;
    }

    private void mostrarAnimal(int imageRes, int soundRes, String description) {
        // Detener y liberar sonido anterior si existe
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Exception e) {
                // Ignorar si ya estaba detenido
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }

        // Configurar imagen y texto
        imgAnimal.setImageResource(imageRes);
        imgAnimal.setVisibility(View.VISIBLE);
        txtDescripcion.setText(description);

        // Reproducir nuevo sonido
        mediaPlayer = MediaPlayer.create(getContext(), soundRes);
        if (mediaPlayer != null) {
            mediaPlayer.start();
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release();
                if (mediaPlayer == mp) {
                    mediaPlayer = null;
                }
            });
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
