package com.example.tareanueva;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmarFormulario extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmar_formulario);

        TextView tvNombre = findViewById(R.id.tvNombre);
        TextView tvFecha = findViewById(R.id.tvFecha);
        TextView tvTelefono = findViewById(R.id.tvTelefono);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvDescripcion = findViewById(R.id.tvDescripcion);
        Button btnEditar = findViewById(R.id.btnEditar);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            tvNombre.setText("Nombre: " + extras.getString("nombre"));
            tvFecha.setText("Fecha Nacimiento: " + extras.getString("fecha"));
            tvTelefono.setText("Tel: " + extras.getString("telefono"));
            tvEmail.setText("Email: " + extras.getString("email"));
            tvDescripcion.setText("Descripción: " + extras.getString("descripcion"));
        }

        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(ConfirmarFormulario.this, MainActivity.class);
            if (extras != null) {
                intent.putExtras(extras); // Reenvía los mismos datos originales de vuelta
            }
            startActivity(intent);
            finish();
        });
    }
}