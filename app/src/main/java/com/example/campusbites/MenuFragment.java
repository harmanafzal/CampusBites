package com.example.campusbites;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class MenuFragment extends Fragment {

    public MenuFragment() {
        // Required empty constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        LinearLayout foodContainer =
                view.findViewById(R.id.foodItemsContainer);

        String[] foodNames = getResources().getStringArray(R.array.food_names);
        int[] foodPrices = getResources().getIntArray(R.array.food_prices);

        String[] categories = {"Snacks", "Meals", "Drinks"};

        for (int i = 0; i < foodNames.length; i++) {

            if (i == 0 || i == 3 || i == 6) {
                TextView categoryTitle = new TextView(requireContext());

                categoryTitle.setText(categories[i / 3]);
                categoryTitle.setTextSize(21);
                categoryTitle.setTextColor(0xFF6D3B1E);
                categoryTitle.setPadding(0, 20, 0, 10);

                foodContainer.addView(categoryTitle);
            }

            LinearLayout foodRow = new LinearLayout(requireContext());
            foodRow.setOrientation(LinearLayout.HORIZONTAL);
            foodRow.setGravity(android.view.Gravity.CENTER_VERTICAL);
            foodRow.setPadding(8, 12, 8, 12);

            TextView foodDetails = new TextView(requireContext());
            foodDetails.setText(foodNames[i] + "\nRs. " + foodPrices[i]);
            foodDetails.setTextSize(16);
            foodDetails.setTextColor(0xFF333333);

            foodDetails.setLayoutParams(
                    new LinearLayout.LayoutParams(0,
                            ViewGroup.LayoutParams.WRAP_CONTENT, 1));

            Button minusButton = new Button(requireContext());
            minusButton.setText("-");

            TextView quantityText = new TextView(requireContext());
            quantityText.setText("0");
            quantityText.setTextSize(18);
            quantityText.setPadding(8, 0, 8, 0);

            Button plusButton = new Button(requireContext());
            plusButton.setText("+");

            final int[] quantity = {0};

            plusButton.setOnClickListener(v -> {
                quantity[0]++;
                quantityText.setText(String.valueOf(quantity[0]));
            });

            minusButton.setOnClickListener(v -> {
                if (quantity[0] > 0) {
                    quantity[0]--;
                    quantityText.setText(String.valueOf(quantity[0]));
                }
            });

            foodRow.addView(foodDetails);
            foodRow.addView(minusButton);
            foodRow.addView(quantityText);
            foodRow.addView(plusButton);

            foodContainer.addView(foodRow);
        }

        return view;
    }
}
