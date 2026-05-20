package com.example.lista;

import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class vaca extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.vaca, container, false);

        MediaPlayer mp = MediaPlayer.create(getContext(), R.raw.vacam);
        mp.start();
        mp.setOnCompletionListener(MediaPlayer::release);

        return view;
    }
}
