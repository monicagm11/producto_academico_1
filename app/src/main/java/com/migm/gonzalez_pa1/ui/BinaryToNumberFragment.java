package com.migm.gonzalez_pa1.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.migm.gonzalez_pa1.databinding.FragmentBinaryToNumberBinding;


public class BinaryToNumberFragment extends Fragment {

    private FragmentBinaryToNumberBinding binding;
    private AppCompatEditText binaryET;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBinaryToNumberBinding.inflate(inflater, container, false);

        binaryET = binding.binaryEditText;

        binding.calculateButton.setOnClickListener(v -> {
            String binaryValue = binaryET.getText() != null ? binaryET.getText().toString() : "";
            int numberDecimal = Integer.parseInt(binaryValue, 2);
            binding.result.setText("El número en base 10 es " + numberDecimal);
        });

        return binding.getRoot();
    }
}