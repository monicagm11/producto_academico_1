package com.migm.gonzalez_pa1.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.snackbar.Snackbar;
import com.migm.gonzalez_pa1.R;
import com.migm.gonzalez_pa1.databinding.FragmentBinaryToNumberBinding;
import com.migm.gonzalez_pa1.databinding.FragmentNumberToBinaryBinding;

public class NumberToBinaryFragment extends Fragment {

    private FragmentNumberToBinaryBinding binding;
    private AppCompatEditText numberET;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNumberToBinaryBinding.inflate(inflater, container, false);

        numberET  = binding.binaryEditText;

        binding.calculateButton.setOnClickListener(v -> {
            if (numberET.getText() == null || numberET.getText().toString().isEmpty()) {
                Snackbar.make(v, "El campo es obligatorio",Snackbar.LENGTH_LONG).show();
                return;
            }
            try {
                String b16Value = numberET.getText() != null ? numberET.getText().toString() : "";
                int decimal = Integer.parseInt(b16Value, 16);
                String binaryResult = Integer.toBinaryString(decimal);
                binding.result.setText("El número binario es " + binaryResult);
            } catch (Exception e) {
                numberET.setText("");
                binding.result.setText("");
                Snackbar.make(v, "El valor ingresado no es válido",Snackbar.LENGTH_LONG).show();
            }

        });

        return binding.getRoot();
    }
}