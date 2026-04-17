package com.example.fragmenty;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void ukryj1(View view){
        Button przycisk=findViewById(R.id.pierwszy);
        LinearLayout fragment=findViewById(R.id.fragment1);
        if(fragment.getVisibility()==View.VISIBLE){
            fragment.setVisibility(View.INVISIBLE);
            przycisk.setText("Pokaż pierwszy fragment");
        }
        else{
            fragment.setVisibility(View.VISIBLE);
            przycisk.setText("Ukryj pierwszy fragment");
        }
    }
    public void ukryj2(View view){
        Button przycisk=findViewById(R.id.drugi);
        FrameLayout fragment=findViewById(R.id.fragment2);
        if(fragment.getVisibility()==View.VISIBLE){
            fragment.setVisibility(View.INVISIBLE);
            przycisk.setText("Pokaż drugi fragment");
        }
        else{
            fragment.setVisibility(View.VISIBLE);
            przycisk.setText("Ukryj drugi fragment");
        }
    }
    public void ukryj3(View view){
        Button przycisk=findViewById(R.id.trzeci);
        RelativeLayout fragment=findViewById(R.id.fragment3);
        if(fragment.getVisibility()==View.VISIBLE){
            fragment.setVisibility(View.INVISIBLE);
            przycisk.setText("Pokaż trzeci fragment");
        }
        else{
            fragment.setVisibility(View.VISIBLE);
            przycisk.setText("Ukryj trzeci fragment");
        }
    }
    public void klik(View view){
        EditText editText=findViewById(R.id.tekst);
        String tekst=editText.getText().toString();
        Intent intencja=new Intent(this, druga_aktywnosc.class);
        intencja.putExtra("tekst",tekst);
        startActivity(intencja);
    }
}