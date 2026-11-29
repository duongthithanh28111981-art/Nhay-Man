package com.nhayman.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private boolean enabled = false;
    private int touchCount = 0;

    private TextView status;
    private TextView counter;
    private Button toggleButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("NHẠY MÀN");
        title.setTextSize(34);
        title.setTextColor(Color.RED);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("TOUCH RESPONSIVENESS");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.GRAY);
        subtitle.setGravity(Gravity.CENTER);

        toggleButton = new Button(this);
        toggleButton.setText("BẬT CHẾ ĐỘ");
        toggleButton.setTextColor(Color.WHITE);
        toggleButton.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(Color.RED)
        );

        status = new TextView(this);
        status.setText("TRẠNG THÁI: ĐANG TẮT");
        status.setTextSize(17);
        status.setTextColor(Color.BLACK);
        status.setGravity(Gravity.CENTER);

        TextView testTitle = new TextView(this);
        testTitle.setText("KIỂM TRA CẢM ỨNG");
        testTitle.setTextSize(19);
        testTitle.setTextColor(Color.RED);
        testTitle.setTypeface(null, Typeface.BOLD);
        testTitle.setGravity(Gravity.CENTER);

        counter = new TextView(this);
        counter.setText("Số lần chạm: 0");
        counter.setTextSize(17);
        counter.setTextColor(Color.BLACK);
        counter.setGravity(Gravity.CENTER);

        TextView touchArea = new TextView(this);
        touchArea.setText("CHẠM VÀO ĐÂY ĐỂ KIỂM TRA");
        touchArea.setTextSize(16);
        touchArea.setTextColor(Color.WHITE);
        touchArea.setGravity(Gravity.CENTER);
        touchArea.setBackgroundColor(Color.RED);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0, 30, 0, 20);

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(toggleButton, params);
        layout.addView(status);
        layout.addView(testTitle, params);
        layout.addView(counter);

        LinearLayout.LayoutParams areaParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                180
            );

        areaParams.setMargins(0, 25, 0, 0);

        layout.addView(touchArea, areaParams);

        toggleButton.setOnClickListener(v -> {
            enabled = !enabled;

            if (enabled) {
                toggleButton.setText("TẮT CHẾ ĐỘ");
                status.setText("TRẠNG THÁI: ĐANG BẬT");
            } else {
                toggleButton.setText("BẬT CHẾ ĐỘ");
                status.setText("TRẠNG THÁI: ĐANG TẮT");
            }
        });

        touchArea.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                touchCount++;
                counter.setText("Số lần chạm: " + touchCount);
                return true;
            }

            return true;
        });

        setContentView(layout);
    }
                              }
