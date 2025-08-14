package com.example.myapplab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmActivity extends AppCompatActivity {

    TextView tvNombre, tvFecha, tvTelefono, tvEmail, tvDescripcion;
    Button btnEditar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);

        // Obtener referencias a los elementos visuales
        tvNombre = findViewById(R.id.tvNombre);
        tvFecha = findViewById(R.id.tvFecha);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvEmail = findViewById(R.id.tvEmail);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        btnEditar = findViewById(R.id.btnEditar);

        // Obtener datos del intent
        Intent intent = getIntent();
        String nombre = intent.getStringExtra("nombre");
        String fecha = intent.getStringExtra("fecha");
        String telefono = intent.getStringExtra("telefono");
        String email = intent.getStringExtra("email");
        String descripcion = intent.getStringExtra("descripcion");

        // Mostrar los datos en pantalla
        tvNombre.setText("Nombre: " + nombre);
        tvFecha.setText("Fecha de nacimiento: " + fecha);
        tvTelefono.setText("Teléfono: " + telefono);
        tvEmail.setText("Email: " + email);
        tvDescripcion.setText("Descripción: " + descripcion);

        // Botón para editar (volver a MainActivity con datos)
        btnEditar.setOnClickListener(v -> {
            Intent volverIntent = new Intent(ConfirmActivity.this, MainActivity.class);
            volverIntent.putExtra("nombre", nombre);
            volverIntent.putExtra("fecha", fecha);
            volverIntent.putExtra("telefono", telefono);
            volverIntent.putExtra("email", email);
            volverIntent.putExtra("descripcion", descripcion);
            startActivity(volverIntent);
        });
    }
}
