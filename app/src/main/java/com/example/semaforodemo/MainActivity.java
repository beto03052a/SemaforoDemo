package com.example.semaforodemo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private View rojoArriba, amarilloArriba, verdeArriba;
    private View rojoAbajo, amarilloAbajo, verdeAbajo;

    private Button btnIniciar;

    private final Handler miHandler = new Handler(Looper.getMainLooper());
    private boolean corriendo = false;
    private int paso = 0;
    private static final long TIEMPO = 3000L;

    private final Runnable tarea = new Runnable() {
        @Override
        public void run() {
            cambiarLuces(paso);
            paso = (paso + 1) % 3;
            miHandler.postDelayed(this, TIEMPO);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rojoArriba = findViewById(R.id.a_red);
        amarilloArriba = findViewById(R.id.a_yellow);
        verdeArriba = findViewById(R.id.a_green);

        rojoAbajo = findViewById(R.id.b_red);
        amarilloAbajo = findViewById(R.id.b_yellow);
        verdeAbajo = findViewById(R.id.b_green);

        btnIniciar = findViewById(R.id.btnStart);

        ponerGris();
        rojoArriba.setBackgroundResource(R.drawable.circulorojo);
        verdeAbajo.setBackgroundResource(R.drawable.circuloverde);

        btnIniciar.setOnClickListener(v -> {
            if (corriendo) return;
            corriendo = true;
            btnIniciar.setEnabled(false);
            paso = 0;
            miHandler.post(tarea);
        });
    }

    private void cambiarLuces(int k) {
        ponerGris();
        if (k == 0) {
            rojoArriba.setBackgroundResource(R.drawable.circulorojo);
            verdeAbajo.setBackgroundResource(R.drawable.circuloverde);
        } else if (k == 1) {
            amarilloArriba.setBackgroundResource(R.drawable.circuloamarillo);
            amarilloAbajo.setBackgroundResource(R.drawable.circuloamarillo);
        } else {
            verdeArriba.setBackgroundResource(R.drawable.circuloverde);
            rojoAbajo.setBackgroundResource(R.drawable.circulorojo);
        }
    }

    private void ponerGris() {
        rojoArriba.setBackgroundResource(R.drawable.circulogris);
        amarilloArriba.setBackgroundResource(R.drawable.circulogris);
        verdeArriba.setBackgroundResource(R.drawable.circulogris);

        rojoAbajo.setBackgroundResource(R.drawable.circulogris);
        amarilloAbajo.setBackgroundResource(R.drawable.circulogris);
        verdeAbajo.setBackgroundResource(R.drawable.circulogris);
    }
}