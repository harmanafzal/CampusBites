package com.example.campusbites;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class CafeInfoFragment extends Fragment {

    public CafeInfoFragment() {
        // Required empty constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_cafe_info, container, false);

        Button btnCall = view.findViewById(R.id.btnCallCafe);
        Button btnSocial = view.findViewById(R.id.btnSocialPage);

        // Call Cafeteria
        btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:0511234567")
            );

            startActivity(intent);
        });

        // Open Social Media Page
        btnSocial.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.instagram.com/")
            );

            startActivity(intent);
        });

        return view;
    }
}
