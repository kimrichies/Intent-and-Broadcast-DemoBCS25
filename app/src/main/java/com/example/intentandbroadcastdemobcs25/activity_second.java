package com.example.intentandbroadcastdemobcs25;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class activity_second extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvReceivedData = findViewById(R.id.tv_received_data);

        // --- CONCEPT: RECEIVING DATA FROM AN INTENT --- [cite: 136]
        // Get the Intent that started this activity and look for extra data.
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String message = extras.getString("EXTRA_MESSAGE");
            if (message != null && !message.isEmpty()) {
                tvReceivedData.setText("Message Received:\n\"" + message + "\"");
            }
        }
    }
}