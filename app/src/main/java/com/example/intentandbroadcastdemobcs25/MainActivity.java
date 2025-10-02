package com.example.intentandbroadcastdemobcs25;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private CustomBroadcastReceiver customBroadcastReceiver;
    public static final String CUSTOM_BROADCAST_ACTION = "com.example.intentandbroadcastdemobcs25";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // The receiver is registered in code and is only active while the app is.
        customBroadcastReceiver = new CustomBroadcastReceiver();
        IntentFilter filter = new IntentFilter(CUSTOM_BROADCAST_ACTION);
        registerReceiver(customBroadcastReceiver, filter);

        // --- WIDGET SETUP ---
        Button btnExplicit = findViewById(R.id.btn_explicit_intent);
        Button btnImplicitWeb = findViewById(R.id.btn_implicit_intent_web);
        Button btnImplicitShare = findViewById(R.id.btn_implicit_intent_share);
        EditText etData = findViewById(R.id.et_data_to_send);
        Button btnSendData = findViewById(R.id.btn_send_data);
        Button btnSendBroadcast = findViewById(R.id.btn_send_broadcast);

        // Starts a specific, known component (SecondActivity.class).
        btnExplicit.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, activity_second.class);
            startActivity(intent);
        });

        // Requests an action (VIEW) on data (a URL). The system finds an app to handle it.
        btnImplicitWeb.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://kimrichies.blogspot.com"));
            startActivity(intent);
        });

        // Requests a generic "SEND" action. The system shows a chooser of apps that can share text.
        btnImplicitShare.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "This message is shared via an Implicit Intent!");
            startActivity(Intent.createChooser(intent, "Share via"));
        });

        // An explicit intent that also carries data using putExtra().
        btnSendData.setOnClickListener(v -> {
            String message = etData.getText().toString();
            Intent intent = new Intent(MainActivity.this, activity_second.class);
            intent.putExtra("EXTRA_MESSAGE", message);
            startActivity(intent);
        });

        // Sends a system-wide message with a custom action string.
        btnSendBroadcast.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setAction(CUSTOM_BROADCAST_ACTION);
            intent.putExtra("message", "This is a custom broadcast message!");
            sendBroadcast(intent);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // It's crucial to unregister the receiver to avoid memory leaks.
        unregisterReceiver(customBroadcastReceiver);
    }
}