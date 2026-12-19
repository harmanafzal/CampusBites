package com.example.campusbites;

import android.os.Bundle;
import android.Manifest;
import android.content.pm.PackageManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

public class OrderConfirmationActivity extends AppCompatActivity {

    private static final int NOTIFICATION_PERMISSION_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);

        TextView tvOrderNumber = findViewById(R.id.tvOrderNumber);
        TextView tvOrderSummary = findViewById(R.id.tvOrderSummary);
        TextView tvConfirmationTotal = findViewById(R.id.tvConfirmationTotal);
        TextView tvPickupTime = findViewById(R.id.tvPickupTime);

        Button btnBackToMenu = findViewById(R.id.btnBackToMenu);

        // Receive order information
        int orderNumber = getIntent().getIntExtra("orderNumber", 0);
        String orderSummary = getIntent().getStringExtra("orderSummary");
        int grandTotal = getIntent().getIntExtra("grandTotal", 0);
        String pickupTime = getIntent().getStringExtra("pickupTime");

        tvOrderNumber.setText("Order Number: #" + orderNumber);

        if (orderSummary != null) {
            tvOrderSummary.setText(orderSummary);
        }

        tvConfirmationTotal.setText("Grand Total: Rs. " + grandTotal);

        if (pickupTime != null) {
            tvPickupTime.setText("Pickup Time: " + pickupTime);
        }

        // Show order notification
        showOrderNotification(orderNumber);

        btnBackToMenu.setOnClickListener(v -> finish());
    }

    private void showOrderNotification(int orderNumber) {

        // Android 13 and above permission
        if (Build.VERSION.SDK_INT >= 33) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_CODE
                );

                return;
            }
        }

        createNotification(orderNumber);
    }

    private void createNotification(int orderNumber) {

        Notification notification =
                new NotificationCompat.Builder(this, "campusbites_channel")
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle("CampusBites")
                        .setContentText("Order #" + orderNumber
                                + " placed. Ready in 15 minutes.")
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                        .setAutoCancel(true)
                        .build();

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        manager.notify(1, notification);
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode, String[] permissions, int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);

        if (requestCode == NOTIFICATION_PERMISSION_CODE) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                int orderNumber = getIntent().getIntExtra("orderNumber", 0);
                createNotification(orderNumber);
            }
        }
    }
}
