package com.example.reservatalleres;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre, etCorreo, etTelefono;
    private Switch swNotificaciones;
    private CheckBox cbInformacion;
    private Button btnContinuar, btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Evitar que las barras del sistema o el teclado oculten el formulario.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svPrincipal), (v, insets) -> {
            Insets espacio = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout()
                            | WindowInsetsCompat.Type.ime());
            v.setPadding(espacio.left, espacio.top, espacio.right, espacio.bottom);
            return insets;
        });

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbInformacion = findViewById(R.id.cbInformacion);
        btnContinuar = findViewById(R.id.btnContinuar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        SharedPreferences sharedPreferences = getSharedPreferences(
                "ReservaTalleres", Context.MODE_PRIVATE);

        etNombre.setText(sharedPreferences.getString("nombre", ""));
        etCorreo.setText(sharedPreferences.getString("correo", ""));
        etTelefono.setText(sharedPreferences.getString("telefono", ""));
        swNotificaciones.setChecked(sharedPreferences.getBoolean("notificaciones", false));
        cbInformacion.setChecked(sharedPreferences.getBoolean("informacion", false));

        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = etNombre.getText().toString().trim();
                String correo = etCorreo.getText().toString().trim();
                String telefono = etTelefono.getText().toString().trim();

                if (nombre.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Introduce el nombre", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                    Toast.makeText(MainActivity.this, "Introduce un correo válido", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (telefono.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Introduce el teléfono", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean notificaciones = swNotificaciones.isChecked();
                boolean informacion = cbInformacion.isChecked();

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("nombre", nombre);
                editor.putString("correo", correo);
                editor.putString("telefono", telefono);
                editor.putBoolean("notificaciones", notificaciones);
                editor.putBoolean("informacion", informacion);
                editor.apply();

                Intent intent = new Intent(MainActivity.this, ReservaActivity.class);
                startActivity(intent);
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                etNombre.setText("");
                etCorreo.setText("");
                etTelefono.setText("");
                swNotificaciones.setChecked(false);
                cbInformacion.setChecked(false);

                // Eliminar solo los datos personales, sin borrar los de la reserva.
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("nombre");
                editor.remove("correo");
                editor.remove("telefono");
                editor.remove("notificaciones");
                editor.remove("informacion");
                editor.apply();
            }
        });
    }
}
