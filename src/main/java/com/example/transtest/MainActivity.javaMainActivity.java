package com.example.transtest;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/**
 * Two tests in one window (theme is translucent, see AndroidManifest):
 *  1) Black background opacity: only the black panel fades, text stays solid.
 *  2) Whole-window opacity: everything fades, text included.
 * Put a video / another app behind this window and drag the sliders.
 */
public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView bgLabel;
    private TextView winLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(48, 48, 48, 48);

        TextView sample = new TextView(this);
        sample.setText("Solid text sample 123");
        sample.setTextColor(Color.parseColor("#FFFFEB3B"));
        sample.setTextSize(28);
        sample.setGravity(Gravity.CENTER);
        sample.setPadding(0, 0, 0, 32);

        TextView hint = new TextView(this);
        hint.setTextColor(Color.LTGRAY);
        hint.setText("Open a video or another app behind this window.\n"
                + "Slider 1 fades only the black background (text stays solid).\n"
                + "Slider 2 fades the whole window (text too).");
        hint.setPadding(0, 0, 0, 32);

        bgLabel = new TextView(this);
        bgLabel.setTextColor(Color.WHITE);
        SeekBar bgBar = new SeekBar(this);
        bgBar.setMax(100);
        bgBar.setProgress(60);
        bgBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int p, boolean user) { applyBackground(p); }
            @Override public void onStartTrackingTouch(SeekBar s) { }
            @Override public void onStopTrackingTouch(SeekBar s) { }
        });

        winLabel = new TextView(this);
        winLabel.setTextColor(Color.WHITE);
        winLabel.setPadding(0, 32, 0, 0);
        SeekBar winBar = new SeekBar(this);
        winBar.setMax(80);       // 0..80 -> 20%..100%
        winBar.setProgress(80);
        winBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int p, boolean user) { applyWindow(20 + p); }
            @Override public void onStartTrackingTouch(SeekBar s) { }
            @Override public void onStopTrackingTouch(SeekBar s) { }
        });

        root.addView(sample);
        root.addView(hint);
        root.addView(bgLabel);
        root.addView(bgBar, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        root.addView(winLabel);
        root.addView(winBar, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(root);

        applyBackground(60);
        applyWindow(100);
    }

    /** Black panel with its own alpha; text views are untouched. */
    private void applyBackground(int percent) {
        int a = Math.round(255 * percent / 100f);
        root.setBackgroundColor(Color.argb(a, 0, 0, 0));
        bgLabel.setText("1) Black background opacity: " + percent + "%");
    }

    /** Alpha of the whole window (everything fades). */
    private void applyWindow(int percent) {
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        lp.alpha = percent / 100f;
        getWindow().setAttributes(lp);
        winLabel.setText("2) Whole-window opacity: " + percent + "%");
    }
}
