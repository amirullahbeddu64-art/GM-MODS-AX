package com.gmmods.cyan;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class OverlayService extends Service {
    private WindowManager windowManager;
    private View overlayView;

    @Override
    public IBinder onBind(Intent intent) { return null; }

    @Override
    public void onCreate() {
        super.onCreate();
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.parseColor("#0D1117"));
        layout.setPadding(20, 20, 20, 20);

        TextView title = new TextView(this);
        title.setText("GM MODS");
        title.setTextColor(Color.parseColor("#00FFFF"));
        title.setTextSize(22);
        layout.addView(title);

        String[] fitur = {"Aimbot", "Silent Aim", "ESP Box", "ESP Line", "ESP Health", "ESP Name", "ESP Distance"};
        for (String f : fitur) {
            Button btn = new Button(this);
            btn.setText(f);
            btn.setTextColor(Color.BLACK);
            btn.setBackgroundColor(Color.parseColor("#00FFFF"));
            btn.setOnClickListener(v -> Toast.makeText(this, f + " ON", Toast.LENGTH_SHORT).show());
            layout.addView(btn);
        }

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        );
        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 100;
        params.y = 100;

        overlayView = layout;
        windowManager.addView(overlayView, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (overlayView != null) windowManager.removeView(overlayView);
    }
}
