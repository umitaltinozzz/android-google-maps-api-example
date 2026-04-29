package com.barissavk.googlemapsapiexample;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.barissavk.googlemapsapiexample.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class TarihiYer extends AppCompatActivity {

    private GoogleMap googleHarita;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tarihi_yer);

        // Harita nesnesini kontrol et
        if (googleHarita == null) {
            googleHarita = ((SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.haritafragment)).getMapAsync();

            // Harita nesnesi mevcutsa devam et
            if (googleHarita != null) {
                // İstanbul, Kız Kulesi koordinatları
                LatLng istanbulKoordinat = new LatLng(41.021161, 29.004065);

                // Kız Kulesi marker'ını ekle
                googleHarita.addMarker(new MarkerOptions().position(istanbulKoordinat).title("Kız Kulesi"));

                // Haritayı Kız Kulesi'ne zoomla
                googleHarita.moveCamera(CameraUpdateFactory.newLatLngZoom(istanbulKoordinat, 13));
            }
        }
    }
}