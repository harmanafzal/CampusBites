package com.example.campusbites;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.Gravity;

import androidx.fragment.app.Fragment;

public class MenuFragment extends Fragment {

    public MenuFragment() {
        // Required empty constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_menu, container, false);

        LinearLayout foodContainer =
                view.findViewById(R.id.foodItemsContainer);

        String[] foodNames =
                getResources().getStringArray(R.array.food_names);

        int[] foodPrices =
                getResources().getIntArray(R.array.food_prices);

        String[] categories = {"Snacks", "Meals", "Drinks"};

        int[] foodImages = {
                R.drawable.fries,
                R.drawable.samosa,
                R.drawable.sandwich,
                R.drawable.zinger_burger,
                R.drawable.biryani,
                R.drawable.pizza,
                R.drawable.cold_drink,
                R.drawable.lemonade
        };

        for (int i = 0; i < foodNames.length; i++) {

            if (i == 0 || i == 3 || i == 6) {

                TextView categoryTitle =
                        new TextView(requireContext());

                categoryTitle.setText(categories[i / 3]);
                categoryTitle.setTextSize(21);
                categoryTitle.setTextColor(0xFF6D3B1E);
                categoryTitle.setTypeface(null, Typeface.BOLD);
                categoryTitle.setPadding(0, 20, 0, 10);

                foodContainer.addView(categoryTitle);
            }

            LinearLayout foodRow =
                    new LinearLayout(requireContext());

            foodRow.setOrientation(LinearLayout.HORIZONTAL);
            foodRow.setGravity(Gravity.CENTER_VERTICAL);
            foodRow.setPadding(8, 12, 8, 12);

            // Food photograph
            ImageView foodImage =
                    new ImageView(requireContext());

            foodImage.setImageResource(foodImages[i]);
            foodImage.setScaleType(ImageView.ScaleType.CENTER_CROP);

            foodImage.setLayoutParams(
                    new LinearLayout.LayoutParams(90, 90)
            );

            TextView foodDetails =
                    new TextView(requireContext());

            foodDetails.setText(
                    foodNames[i] + "\nRs. " + foodPrices[i]);

            foodDetails.setTextSize(16);
            foodDetails.setTextColor(0xFF333333);
            foodDetails.setPadding(12, 0, 4, 0);

            foodDetails.setLayoutParams(
                    new LinearLayout.LayoutParams(
                            0,
                            ViewGroup.LayoutParams.WRAP_CONTENT,
                            1
                    )
            );

            // Minus button
            Button minusButton = new Button(requireContext());
            minusButton.setText("-");
            minusButton.setTextSize(18);
            minusButton.setTextColor(0xFF6D3B1E);
            minusButton.setTypeface(null, Typeface.BOLD);
            minusButton.setBackgroundTintList(
                    ColorStateList.valueOf(0xFFE8C7A9)
            );

            // Quantity display
            TextView quantityText =
                    new TextView(requireContext());

            quantityText.setText(
                    String.valueOf(CartManager.quantities[i]));

            quantityText.setTextSize(18);
            quantityText.setTextColor(Color.BLACK);
            quantityText.setPadding(8, 0, 8, 0);

            // Plus button
            Button plusButton = new Button(requireContext());
            plusButton.setText("+");
            plusButton.setTextSize(18);
            plusButton.setTextColor(0xFF6D3B1E);
            plusButton.setTypeface(null, Typeface.BOLD);
            plusButton.setBackgroundTintList(
                    ColorStateList.valueOf(0xFFE8C7A9)
            );

            final int position = i;

            plusButton.setOnClickListener(v -> {

                CartManager.quantities[position]++;

                quantityText.setText(
                        String.valueOf(
                                CartManager.quantities[position]));
            });

            minusButton.setOnClickListener(v -> {

                if (CartManager.quantities[position] > 0) {

                    CartManager.quantities[position]--;

                    quantityText.setText(
                            String.valueOf(
                                    CartManager.quantities[position]));
                }
            });

            foodRow.addView(foodImage);
            foodRow.addView(foodDetails);
            foodRow.addView(minusButton);
            foodRow.addView(quantityText);
            foodRow.addView(plusButton);

            foodContainer.addView(foodRow);
        }

        return view;
    }
}
