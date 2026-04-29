package com.barissavk.googlemapsapiexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button butonKonum = findViewById(R.id.buttonKonum);
        Button butonTarihiYer = findViewById(R.id.buttonTarih);

        butonKonum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Konum.class);
                startActivity(intent);
            }
        });

        butonTarihiYer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TarihiYer.class);
                startActivity(intent);
            }
        });
    }
}