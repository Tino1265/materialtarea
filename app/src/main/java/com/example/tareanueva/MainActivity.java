package com.example.tareanueva;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etNombre, etTelefono, etEmail, etDescripcion;
    private DatePicker datePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        datePicker = findViewById(R.id.datePicker);
        etTelefono = findViewById(R.id.etTelefono);
        etEmail = findViewById(R.id.etEmail);
        etDescripcion = findViewById(R.id.etDescripcion);
        Button btnSiguiente = findViewById(R.id.btnSiguiente);

        // EXTRA: Cargar datos viejos si venimos desde "Editar Datos"
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            etNombre.setText(extras.getString("nombre"));
            etTelefono.setText(extras.getString("telefono"));
            etEmail.setText(extras.getString("email"));
            etDescripcion.setText(extras.getString("descripcion"));
            // (La fecha la dejamos opcional para no complicar el set del picker arcaico)
        }

        btnSiguiente.setOnClickListener(v -> {
            String fecha = datePicker.getDayOfMonth() + "/" + (datePicker.getMonth() + 1) + "/" + datePicker.getYear();

            Intent intent = new Intent(MainActivity.this, ConfirmarFormulario.class);
            intent.putExtra("nombre", etNombre.getText().toString());
            intent.putExtra("fecha", fecha);
            intent.putExtra("telefono", etTelefono.getText().toString());
            intent.putExtra("email", etEmail.getText().toString());
            intent.putExtra("descripcion", etDescripcion.getText().toString());
            startActivity(intent);
            finish(); // Finaliza esta actividad para que el flujo quede controlado
        });
    }
}