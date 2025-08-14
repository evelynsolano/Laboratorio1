package com.example.myapplab;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etFecha, etTelefono, etEmail, etDescripcion;
    Button btnSiguiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etFecha = findViewById(R.id.etFecha);
        etTelefono = findViewById(R.id.etTelefono);
        etEmail = findViewById(R.id.etEmail);
        etDescripcion = findViewById(R.id.etDescripcion);
        btnSiguiente = findViewById(R.id.btnSiguiente);

        // Mostrar date picker al hacer clic en el campo de fecha
        etFecha.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int anio = c.get(Calendar.YEAR);
            int mes = c.get(Calendar.MONTH);
            int dia = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,
                    (view, year, monthOfYear, dayOfMonth) ->
                            etFecha.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year),
                    anio, mes, dia);

            datePickerDialog.show();
        });

        // Revisar si hay datos precargados (al volver desde ConfirmActivity)
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            etNombre.setText(extras.getString("nombre"));
            etFecha.setText(extras.getString("fecha"));
            etTelefono.setText(extras.getString("telefono"));
            etEmail.setText(extras.getString("email"));
            etDescripcion.setText(extras.getString("descripcion"));
        }

        // Al presionar "Siguiente", enviar datos a ConfirmActivity
        btnSiguiente.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ConfirmActivity.class);
            intent.putExtra("nombre", etNombre.getText().toString());
            intent.putExtra("fecha", etFecha.getText().toString());
            intent.putExtra("telefono", etTelefono.getText().toString());
            intent.putExtra("email", etEmail.getText().toString());
            intent.putExtra("descripcion", etDescripcion.getText().toString());
            startActivity(intent);
        });
    }
}

