package com.example.pt3_carnerero_perez_victor;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String NOM = "MainActivity";
    private static final String ON_CREATE = "key_on_create";
    private static final String ON_START = "key_on_start";
    private static final String ON_RESTART = "key_on_restart";
    private static final String ON_RESUME = "key_on_resume";
    private static final String ON_PAUSE = "key_on_pause";
    private static final String ON_STOP = "key_on_stop";
    private static final String ON_DESTROY = "key_on_destroy";

    // TextViews
    private TextView txtOnCreate, txtOnStart, txtOnRestart, txtOnResume, txtOnPause, txtOnStop, txtOnDestroy;

    // Comptadors
    private int contadorOnCreate = 0;
    private int contadorOnStart = 0;
    private int contadorOnRestart = 0;
    private int contadorOnResume = 0;
    private int contadorOnPause = 0;
    private int contadorOnStop = 0;
    private int contadorOnDestroy = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bindViews();

        if (savedInstanceState != null) {
            contadorOnCreate = savedInstanceState.getInt(ON_CREATE, 0);
            contadorOnStart = savedInstanceState.getInt(ON_START, 0);
            contadorOnRestart = savedInstanceState.getInt(ON_RESTART, 0);
            contadorOnResume = savedInstanceState.getInt(ON_RESUME, 0);
            contadorOnPause = savedInstanceState.getInt(ON_PAUSE, 0);
            contadorOnStop = savedInstanceState.getInt(ON_STOP, 0);
            contadorOnDestroy = savedInstanceState.getInt(ON_DESTROY, 0);
        }

        contadorOnCreate++;
        updateAllTextViews();
        Log.d(NOM, "onCreate: " + contadorOnCreate);
    }

    private void bindViews() {
        txtOnCreate = findViewById(R.id.onCreate);
        txtOnStart = findViewById(R.id.txtonStart);
        txtOnRestart = findViewById(R.id.txtonRestart);
        txtOnResume = findViewById(R.id.txtonResume);
        txtOnPause = findViewById(R.id.txtonPause);
        txtOnStop = findViewById(R.id.txtonStop);
        txtOnDestroy = findViewById(R.id.txtonDestroy);
    }

    @Override
    protected void onStart() {
        super.onStart();
        contadorOnStart++;
        updateAllTextViews();
        Log.d(NOM, "onStart: " + contadorOnStart);
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        contadorOnRestart++;
        updateAllTextViews();
        Log.d(NOM, "onRestart: " + contadorOnRestart);
    }

    @Override
    protected void onResume() {
        super.onResume();
        contadorOnResume++;
        updateAllTextViews();
        Log.d(NOM, "onResume: " + contadorOnResume);
    }

    @Override
    protected void onPause() {
        super.onPause();
        contadorOnPause++;
        updateAllTextViews();
        Log.d(NOM, "onPause: " + contadorOnPause);
    }

    @Override
    protected void onStop() {
        super.onStop();
        contadorOnStop++;
        updateAllTextViews();
        Log.d(NOM, "onStop: " + contadorOnStop);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        contadorOnDestroy++;
        safeUpdateOnDestroy();
        Log.d(NOM, "onDestroy: " + contadorOnDestroy);
    }

    private void updateAllTextViews() {
        if (txtOnCreate != null)
            txtOnCreate.setText(formatWithLocale(getString(R.string.onCreate_label), contadorOnCreate));
        if (txtOnStart != null)
            txtOnStart.setText(formatWithLocale(getString(R.string.onStart_label), contadorOnStart));
        if (txtOnRestart != null)
            txtOnRestart.setText(formatWithLocale(getString(R.string.onRestart_label), contadorOnRestart));
        if (txtOnResume != null)
            txtOnResume.setText(formatWithLocale(getString(R.string.onResume_label), contadorOnResume));
        if (txtOnPause != null)
            txtOnPause.setText(formatWithLocale(getString(R.string.onPause_label), contadorOnPause));
        if (txtOnStop != null)
            txtOnStop.setText(formatWithLocale(getString(R.string.onStop_label), contadorOnStop));
        if (txtOnDestroy != null)
            txtOnDestroy.setText(formatWithLocale(getString(R.string.onDestroy_label), contadorOnDestroy));
    }

    private void safeUpdateOnDestroy() {
        try {
            if (txtOnDestroy != null) txtOnDestroy.setText(formatWithLocale("onDestroy()", contadorOnDestroy));
        } catch (Exception e) {
            Log.e(NOM, "Error actualitzant TextView onDestroy", e);
        }
    }

    private String formatWithLocale(String methodLabel, int count) {
        // obté el text plural (ex: "1 time" o "2 times") i després l'insereix al format
        String times = getResources().getQuantityString(R.plurals.times_executed, count, count);
        return getString(R.string.lifecycle_format, methodLabel, times);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(ON_CREATE, contadorOnCreate);
        outState.putInt(ON_START, contadorOnStart);
        outState.putInt(ON_RESTART, contadorOnRestart);
        outState.putInt(ON_RESUME, contadorOnResume);
        outState.putInt(ON_PAUSE, contadorOnPause);
        outState.putInt(ON_STOP, contadorOnStop);
        outState.putInt(ON_DESTROY, contadorOnDestroy);
    }
}
