package com.example.lista;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;

public class MarioFragment extends Fragment {

    private ImageView imgMario;
    private boolean estaCorriendo = false;
    private AnimationDrawable marioAnimacion;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mario_fragment, container, false);

        imgMario = view.findViewById(R.id.imgMario);
        ImageButton btnSaltar = view.findViewById(R.id.btnSaltar);
        ImageButton btnCorrer = view.findViewById(R.id.btnCorrer);
        ImageButton btnDetener = view.findViewById(R.id.btnDetener);

        btnCorrer.setOnClickListener(v -> iniciarCorrer());
        btnDetener.setOnClickListener(v -> detenerMario());
        btnSaltar.setOnClickListener(v -> saltarMario());

        return view;
    }

    private void iniciarCorrer() {
        estaCorriendo = true;
        imgMario.setImageResource(R.drawable.mario_animacion);
        marioAnimacion = (AnimationDrawable) imgMario.getDrawable();
        marioAnimacion.start();
    }

    private void detenerMario() {
        estaCorriendo = false;
        if (marioAnimacion != null && marioAnimacion.isRunning()) {
            marioAnimacion.stop();
        }
        imgMario.setImageResource(R.drawable.inactivo);
    }

    private void saltarMario() {
        // Guardamos el estado actual de la animación
        if (marioAnimacion != null && marioAnimacion.isRunning()) {
            marioAnimacion.stop();
        }
        
        imgMario.setImageResource(R.drawable.salto);

        ObjectAnimator jumpUp = ObjectAnimator.ofFloat(imgMario, "translationY", 0f, -300f);
        jumpUp.setDuration(400);
        
        ObjectAnimator jumpDown = ObjectAnimator.ofFloat(imgMario, "translationY", -300f, 0f);
        jumpDown.setDuration(400);

        jumpUp.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                jumpDown.start();
            }
        });

        jumpDown.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // Volver al estado anterior
                if (estaCorriendo) {
                    iniciarCorrer();
                } else {
                    detenerMario();
                }
            }
        });

        jumpUp.start();
    }
}
