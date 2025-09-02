package com.example.percabanganandroid;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }
    public void banding (View view){
        EditText txta = findViewById(R.id.txta);
        EditText txty = findViewById(R.id.txty);

//        DISINI KITA AKAN MENYIMPAN NILAI TXTA KEDALAM SEBUA INTEGER karena txta itu nilai nya atau tipe datanya string maka kita akan konversi ke integer
        int a =Integer.parseInt(txta.getText().toString()); // ini adalah mengambil dan mengonversi string ke integer
        int y =Integer.parseInt(txty.getText().toString()); // ini adalah mengambil dan mengonversi string ke integer


        if(a>y){
            Toast.makeText(this,a+" lebih dari "+y,Toast.LENGTH_LONG).show();

        }else if (a<y){
            Toast.makeText(this,a+" kurang dari "+y,Toast.LENGTH_LONG).show();
        }else{
            Toast.makeText(this,a+" sama dengan "+y,Toast.LENGTH_LONG).show();
        }
    }
    public void negatifdanpositif (View view){
        EditText txtc = findViewById(R.id.txtnilai);

//        DISINI KITA AKAN MENYIMPAN NILAI TXTA KEDALAM SEBUA INTEGER karena txta itu nilai nya atau tipe datanya string maka kita akan konversi ke integer
        int c =Integer.parseInt(txtc.getText().toString()); // ini adalah mengambil dan mengonversi string ke integer


        if(c>0){
            Toast.makeText(this,c+" adalah bilangan positif ",Toast.LENGTH_LONG).show();

        }else if (c<0){
            Toast.makeText(this,c+" bilangan negatif ",Toast.LENGTH_LONG).show();
        }else{
            Toast.makeText(this,c+" bilangan netral ",Toast.LENGTH_LONG).show();
        }
    }
}