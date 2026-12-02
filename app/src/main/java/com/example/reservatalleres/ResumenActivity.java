package com.example.reservatalleres;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResumenActivity extends AppCompatActivity {

    private TextView tvNombre, tvCorreo, tvTelefono, tvNotificaciones, tvInformacion;
    private TextView tvTaller, tvModalidad, tvPlazas, tvMaterial, tvCertificado, tvFecha, tvHora;
    private Button btnVolver, btnEnviar;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen);

        // Respetar las barras del sistema sin perder el padding del formulario.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svResumen), (v, insets) -> {
            Insets espacio = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(espacio.left, espacio.top, espacio.right, espacio.bottom);
            return insets;
        });

        tvNombre = findViewById(R.id.tvNombre);
        tvCorreo = findViewById(R.id.tvCorreo);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvNotificaciones = findViewById(R.id.tvNotificaciones);
        tvInformacion = findViewById(R.id.tvInformacion);
        tvTaller = findViewById(R.id.tvTaller);
        tvModalidad = findViewById(R.id.tvModalidad);
        tvPlazas = findViewById(R.id.tvPlazas);
        tvMaterial = findViewById(R.id.tvMaterial);
        tvCertificado = findViewById(R.id.tvCertificado);
        tvFecha = findViewById(R.id.tvFecha);
        tvHora = findViewById(R.id.tvHora);
        btnVolver = findViewById(R.id.btnVolver);
        btnEnviar = findViewById(R.id.btnEnviar);

        sharedPreferences = getSharedPreferences("ReservaTalleres", Context.MODE_PRIVATE);
        mostrarResumen();

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Regresar a la actividad anterior sin crear otra instancia.
                finish();
            }
        });

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ResumenActivity.this, "Reserva enviada correctamente",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void mostrarResumen() {
        // Datos personales guardados por MainActivity.
        String nombre = sharedPreferences.getString("nombre", "");
        String correo = sharedPreferences.getString("correo", "");
        String telefono = sharedPreferences.getString("telefono", "");
        boolean notificaciones = sharedPreferences.getBoolean("notificaciones", false);
        boolean informacion = sharedPreferences.getBoolean("informacion", false);

        tvNombre.setText("Nombre: " + nombre);
        tvCorreo.setText("Correo: " + correo);
        tvTelefono.setText("Teléfono: " + telefono);
        tvNotificaciones.setText("Notificaciones: " + (notificaciones ? "Activadas" : "Desactivadas"));
        tvInformacion.setText("Información de talleres: " + (informacion ? "Sí" : "No"));

        // Datos de la reserva guardados por ReservaActivity.
        String taller = sharedPreferences.getString("taller", "");
        String modalidad = sharedPreferences.getString("modalidad", "");
        int plazas = sharedPreferences.getInt("plazas", 0);
        boolean material = sharedPreferences.getBoolean("material", false);
        boolean certificado = sharedPreferences.getBoolean("certificado", false);
        String fecha = sharedPreferences.getString("fecha", "");
        String hora = sharedPreferences.getString("hora", "");

        tvTaller.setText("Taller: " + taller);
        tvModalidad.setText("Modalidad: " + modalidad);
        tvPlazas.setText("Plazas: " + plazas);
        tvMaterial.setText("Material: " + (material ? "Sí" : "No"));
        tvCertificado.setText("Certificado: " + (certificado ? "Sí" : "No"));
        tvFecha.setText("Fecha: " + fecha);
        tvHora.setText("Hora: " + hora);
    }
}
