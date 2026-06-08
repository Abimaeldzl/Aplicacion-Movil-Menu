package com.itsoeh.zlabimael.tap4amenu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class FrmMenu extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_frm_menu, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.btnHamburguesas).setOnClickListener(v -> {
            SoundManager.playClick(requireContext());
            Navigation.findNavController(v).navigate(R.id.action_frmMenu_to_frmHamburguesas);
        });

        view.findViewById(R.id.btnAlitas).setOnClickListener(v -> {
            SoundManager.playClick(requireContext());
            Navigation.findNavController(v).navigate(R.id.action_frmMenu_to_frmAlitas);
        });

        view.findViewById(R.id.btnBebidas).setOnClickListener(v -> {
            SoundManager.playClick(requireContext());
            Navigation.findNavController(v).navigate(R.id.action_frmMenu_to_frmBebidas);
        });

        view.findViewById(R.id.btnPostres).setOnClickListener(v -> {
            SoundManager.playClick(requireContext());
            Navigation.findNavController(v).navigate(R.id.action_frmMenu_to_frmPostres);
        });
    }
}