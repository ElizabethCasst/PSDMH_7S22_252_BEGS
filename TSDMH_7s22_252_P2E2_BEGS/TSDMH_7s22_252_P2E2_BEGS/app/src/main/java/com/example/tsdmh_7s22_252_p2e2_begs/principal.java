package com.example.tsdmh_7s22_252_p2e2_begs;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import java.util.ArrayList;
import java.util.List;
import android.widget.Spinner;
import java.util.Collections;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import kotlin.collections.UArraySortingKt;

public class principal extends AppCompatActivity {
Spinner spestados;
String[] strestados;
List<String> ListEstados;
ArrayAdapter<String> adaptador;

Array


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        spestados = new String[]{"nuevo leon","CDMX","Durango","Guanajuato","Estado de Mexico"};
        spestados = findViewById((R.id.spestados));
        Collections.addAll(ListEstados,strestados);
        ListEstados = new ArrayList<>();
        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,ListEstados);
        spestados.setAdapter(adaptador);

        spestados.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                lblestados.setText("estado seleccionado" + spestados.getSelectedItem().toString());
            }
        });

}