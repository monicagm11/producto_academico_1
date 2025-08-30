package com.migm.gonzalez_pa1.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.migm.gonzalez_pa1.databinding.FragmentTriangleBinding;

import java.text.DecimalFormat;

public class TriangleFragment extends Fragment {

    private FragmentTriangleBinding binding;

    private MaterialButton buttonClear, buttonCalculate;
    private TextView textViewResult;

    DecimalFormat areaFormat = new DecimalFormat("0.00");

    private TextInputEditText sideA, sideB, sideC;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentTriangleBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        textViewResult = binding.result;
        sideA = binding.editTextSideA;
        sideB = binding.editTextSideB;
        sideC = binding.editTextSideC;

        buttonCalculate = binding.calculateButton;
        buttonCalculate.setOnClickListener(v -> {
            String sideAValue = sideA.getText() != null ? sideA.getText().toString() : "";
            String sideBValue = sideB.getText() != null ? sideB.getText().toString() : "";
            String sideCValue = sideC.getText() != null ? sideC.getText().toString() : "";
            if (sideAValue.isEmpty() ||
                    sideBValue.isEmpty() ||
                    sideCValue.isEmpty()) {
                Snackbar.make(v, "Los campos son obligatorios",Snackbar.LENGTH_LONG).show();
                return;
            }
            calculateArea(
                    Double.parseDouble(sideAValue),
                    Double.parseDouble(sideBValue),
                    Double.parseDouble(sideCValue));
        });

        buttonClear = binding.clearButton;
        buttonClear.setOnClickListener(v -> {
            sideA.setText("");
            sideB.setText("");
            sideC.setText("");
            textViewResult.setText("");
        });

        return root;
    }

    public void calculateArea (double sideA, double sideB, double sideC) {
        double semiPerimeter = (sideA + sideB + sideC)/2;
        double aValue = semiPerimeter - sideA;
        double bValue = semiPerimeter - sideB;
        double cValue = semiPerimeter - sideC;
        double area = Math.round(Math.sqrt(semiPerimeter * aValue * bValue * cValue));
        textViewResult.setText("El área es " + areaFormat.format(area));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}