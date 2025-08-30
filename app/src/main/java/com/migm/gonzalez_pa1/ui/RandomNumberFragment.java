package com.migm.gonzalez_pa1.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.migm.gonzalez_pa1.databinding.FragmentRandomNumberBinding;

import java.text.DecimalFormat;
import java.util.Random;

public class RandomNumberFragment extends Fragment {

    private FragmentRandomNumberBinding binding;

    DecimalFormat sixDigitsFormat = new DecimalFormat("000000");
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentRandomNumberBinding.inflate(inflater, container, false);

        binding.generateButton.setOnClickListener(v -> {
            int[] random = getRandomNumber();
            int nonCountNumbers = 0;
            for (int index = 0 ; index < 6 ; index++ ) {
                int digit = random [index];
                if (isNon(digit)) nonCountNumbers++;
            }
            binding.firstNumber.setText(String.valueOf(random[0]));
            binding.secondNumber.setText(String.valueOf(random[1]));
            binding.thirdNumber.setText(String.valueOf(random[2]));
            binding.fourthNumber.setText(String.valueOf(random[3]));
            binding.fifthNumber.setText(String.valueOf(random[4]));
            binding.sixthNumber.setText(String.valueOf(random[5]));

            binding.result.setText(nonCountNumbers >=3 ? "El número es válido. Contiene al menos 3 dígitos impares."
                    : "El número no es válido. No cuenta con 3 dígitos impares.");
        });

        return binding.getRoot();
    }

    private int[] getRandomNumber () {
        Random rnd = new Random();
        int randomNumber = rnd.nextInt(999999);
        String numberFormatted = sixDigitsFormat.format(randomNumber);
        return numberFormatted.chars().map((digit) -> digit -'0').toArray();
    }

    private boolean isNon (int number) {
        return number % 2 != 0;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}