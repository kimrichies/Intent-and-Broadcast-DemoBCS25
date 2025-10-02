package com.example.intentandbroadcastdemobcs25;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

// This class listens for broadcast Intents.
public class CustomBroadcastReceiver extends BroadcastReceiver {

    // This method is executed when a matching broadcast is received.
    @Override
    public void onReceive(Context context, Intent intent) {
        if (MainActivity.CUSTOM_BROADCAST_ACTION.equals(intent.getAction())) {
            String message = intent.getStringExtra("message");
            Toast.makeText(context, "Custom Broadcast Received:\n" + message, Toast.LENGTH_LONG).show();
        }
    }
}