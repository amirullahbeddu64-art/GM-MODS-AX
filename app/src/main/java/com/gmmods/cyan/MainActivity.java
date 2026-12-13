package com.gmmods.cyan;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.*;
import android.graphics.Color;
import java.io.*;
import java.net.*;

public class MainActivity extends Activity {
    EditText etKey;
    // GANTI PAKE LINK RENDER LU
    String SERVER_URL = "https://LINK_RENDER_LU/api/v1/auth?key=";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.parseColor("#0D1117"));
        layout.setPadding(50, 50, 50, 50);

        TextView title = new TextView(this);
        title.setText("GM MODS");
        title.setTextColor(Color.parseColor("#00FFFF"));
        title.setTextSize(24);
        layout.addView(title);

        etKey = new EditText(this);
        etKey.setHint("Masukkan License Key");
        etKey.setTextColor(Color.WHITE);
        layout.addView(etKey);

        Button btn = new Button(this);
        btn.setText("LOGIN & BUKA MENU");
        btn.setTextColor(Color.BLACK);
        btn.setBackgroundColor(Color.parseColor("#00FFFF"));
        btn.setOnClickListener(v -> {
            String key = etKey.getText().toString();
            if(key.isEmpty()) { Toast.makeText(this, "Key kosong!", Toast.LENGTH_SHORT).show(); return; }
            
            new Thread(() -> {
                try {
                    URL url = new URL(SERVER_URL + key);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder sb = new StringBuilder(); String line;
                    while ((line = reader.readLine()) != null) sb.append(line);
                    String resp = sb.toString();

                    runOnUiThread(() -> {
                        if(resp.contains("success")) {
                            if (!Settings.canDrawOverlays(this)) {
                                startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
                            } else {
                                startService(new Intent(MainActivity.this, OverlayService.class));
                                finish();
                            }
                        } else {
                            Toast.makeText(this, "Key Invalid / Expired", Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Server Offline", Toast.LENGTH_SHORT).show());
                }
            }).start();
        });
        layout.addView(btn);
        setContentView(layout);
    }
}
