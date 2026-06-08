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

public class FrmPrincipal extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_frm_principal, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnVerMenu = view.findViewById(R.id.btnVerMenu);

        btnVerMenu.setOnClickListener(v -> {

            SoundManager.playClick(requireContext());

            Navigation.findNavController(v)
                    .navigate(R.id.action_frmPrincipal_to_frmMenu);

        });
    }
}