package com.example.conversinunidades;


import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etValor;
    RadioGroup rgOpciones;
    TextView tvResultado;
    Button btnCalcular, btnBorrar, btnGuardar, btnMostrar;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etValor = findViewById(R.id.etValor);
        rgOpciones = findViewById(R.id.rgOpciones);
        tvResultado = findViewById(R.id.tvResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnBorrar = findViewById(R.id.btnBorrar);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnMostrar = findViewById(R.id.btnMostrar);

        prefs = getSharedPreferences("datos", MODE_PRIVATE);

        btnCalcular.setOnClickListener(v -> calcular());
        btnBorrar.setOnClickListener(v -> borrar());
        btnGuardar.setOnClickListener(v -> guardar());
        btnMostrar.setOnClickListener(v -> mostrar());
    }

    private void calcular() {
        String valorStr = etValor.getText().toString();

        if (valorStr.isEmpty()) {
            Toast.makeText(this, R.string.introduce_numero, Toast.LENGTH_SHORT).show();
            return;
        }

        double valor;
        try {
            valor = Double.parseDouble(valorStr);
        } catch (Exception e) {
            Toast.makeText(this, R.string.valor_no_valido, Toast.LENGTH_SHORT).show();
            return;
        }

        int seleccion = rgOpciones.getCheckedRadioButtonId();
        double resultado;

        if (seleccion == R.id.rbMetrosKm) {
            resultado = valor / 1000;
        } else if (seleccion == R.id.rbKmMetros) {
            resultado = valor * 1000;
        } else if (seleccion == R.id.rbKgGramos) {
            resultado = valor * 1000;
        } else if (seleccion == R.id.rbGramosKg) {
            resultado = valor / 1000;
        } else if (seleccion == R.id.rbCelsiusF) {
            resultado = (valor * 9.0 / 5.0) + 32;
        } else if (seleccion == R.id.rbFahrenheitC) {
            resultado = (valor - 32) * 5.0 / 9.0;
        } else {
            Toast.makeText(this, R.string.selecciona_opcion, Toast.LENGTH_SHORT).show();
            return;
        }

        tvResultado.setText(getString(R.string.resultado_con_valor, resultado));
    }

    private void borrar() {
        etValor.setText("");
        tvResultado.setText(R.string.resultado);
        rgOpciones.clearCheck();
    }

    private void guardar() {
        String ultimo = tvResultado.getText().toString();
        prefs.edit().putString("ultima", ultimo).apply();
        Toast.makeText(this, R.string.conversion_guardada, Toast.LENGTH_SHORT).show();
    }

    private void mostrar() {
        String guardado = prefs.getString("ultima", getString(R.string.no_hay_datos));
        tvResultado.setText(guardado);
    }
}
