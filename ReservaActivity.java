package com.example.reservatalleres;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

public class ReservaActivity extends AppCompatActivity {

    private Spinner spTaller;
    private RadioGroup rgModalidad;
    private CheckBox cbMaterial, cbCertificado, cbCondiciones;
    private EditText etPlazas;
    private DatePicker dpFecha;
    private TimePicker tpHora;
    private Button btnAnterior, btnRevisar, btnLimpiar;
    private SharedPreferences sharedPreferences;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserva);

        // Misma gestion de las barras y el teclado que en MainActivity.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svReserva), (v, insets) -> {
            Insets espacio = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout()
                            | WindowInsetsCompat.Type.ime());
            v.setPadding(espacio.left, espacio.top, espacio.right, espacio.bottom);
            return insets;
        });

        spTaller = findViewById(R.id.spTaller);
        rgModalidad = findViewById(R.id.rgModalidad);
        cbMaterial = findViewById(R.id.cbMaterial);
        cbCertificado = findViewById(R.id.cbCertificado);
        cbCondiciones = findViewById(R.id.cbCondiciones);
        etPlazas = findViewById(R.id.etPlazas);
        dpFecha = findViewById(R.id.dpFecha);
        tpHora = findViewById(R.id.tpHora);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnRevisar = findViewById(R.id.btnRevisar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        sharedPreferences = getSharedPreferences("ReservaTalleres", Context.MODE_PRIVATE);

        String[] talleres = {"Selecciona un taller", "Programación Android",
                "Diseño gráfico", "Fotografía", "Robótica"};
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, talleres);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTaller.setAdapter(adapter);
        tpHora.setIs24HourView(true);

        recuperarDatos();

        btnRevisar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (spTaller.getSelectedItemPosition() <= 0) {
                    Toast.makeText(ReservaActivity.this, "Selecciona un taller", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (rgModalidad.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(ReservaActivity.this, "Selecciona una modalidad", Toast.LENGTH_SHORT).show();
                    return;
                }

                int plazas = obtenerPlazas();
                if (plazas < 1 || plazas > 10) {
                    Toast.makeText(ReservaActivity.this, "Introduce un número de plazas entre 1 y 10", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!cbCondiciones.isChecked()) {
                    Toast.makeText(ReservaActivity.this, "Acepta las condiciones de inscripción", Toast.LENGTH_SHORT).show();
                    return;
                }

                // La reserva es valida: guardamos los datos y abrimos el resumen.
                guardarDatos(false);
                Intent intent = new Intent(ReservaActivity.this, ResumenActivity.class);
                startActivity(intent);
            }
        });

        btnAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                volverAnterior();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarDatos();
            }
        });

        // El boton o gesto Atras de Android conserva el borrador igual que Anterior.
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                volverAnterior();
            }
        });
    }

    // Devuelve 0 si el texto esta vacio, no es un entero o es demasiado grande.
    private int obtenerPlazas() {
        String texto = etPlazas.getText().toString().trim();
        if (texto.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String obtenerModalidad() {
        int id = rgModalidad.getCheckedRadioButtonId();
        if (id == R.id.rbPresencial) {
            return "Presencial";
        } else if (id == R.id.rbOnline) {
            return "Online";
        }
        return "";
    }

    private void guardarDatos(boolean borrador) {
        // Confirmar posibles ediciones de texto en los selectores de fecha y hora.
        dpFecha.clearFocus();
        tpHora.clearFocus();

        String taller = "";
        if (spTaller.getSelectedItemPosition() > 0) {
            taller = spTaller.getSelectedItem().toString();
        }
        String modalidad = obtenerModalidad();
        int plazas = obtenerPlazas();

        // DatePicker numera los meses de 0 a 11; sumamos 1 para guardar la fecha.
        String fecha = String.format(Locale.ROOT, "%02d/%02d/%04d",
                dpFecha.getDayOfMonth(), dpFecha.getMonth() + 1, dpFecha.getYear());
        String hora = String.format(Locale.ROOT, "%02d:%02d",
                tpHora.getHour(), tpHora.getMinute());

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("taller", taller);
        editor.putString("modalidad", modalidad);
        editor.putBoolean("material", cbMaterial.isChecked());
        editor.putBoolean("certificado", cbCertificado.isChecked());
        editor.putString("fecha", fecha);
        editor.putString("hora", hora);
        editor.putBoolean("condiciones", cbCondiciones.isChecked());

        // La clave plazas siempre es int y solo contiene un valor valido.
        if (plazas >= 1 && plazas <= 10) {
            editor.putInt("plazas", plazas);
        } else {
            editor.remove("plazas");
        }

        // Al retroceder se conserva incluso un campo vacio o un numero incorrecto.
        if (borrador) {
            editor.putString("plazasBorrador", etPlazas.getText().toString());
        } else {
            editor.remove("plazasBorrador");
        }
        editor.apply();
    }

    private void recuperarDatos() {
        String taller = sharedPreferences.getString("taller", "");
        int posicion = adapter.getPosition(taller);
        if (posicion >= 0) {
            spTaller.setSelection(posicion);
        } else {
            spTaller.setSelection(0);
        }

        String modalidad = sharedPreferences.getString("modalidad", "");
        if (modalidad.equals("Presencial")) {
            rgModalidad.check(R.id.rbPresencial);
        } else if (modalidad.equals("Online")) {
            rgModalidad.check(R.id.rbOnline);
        } else {
            rgModalidad.clearCheck();
        }

        cbMaterial.setChecked(sharedPreferences.getBoolean("material", false));
        cbCertificado.setChecked(sharedPreferences.getBoolean("certificado", false));
        cbCondiciones.setChecked(sharedPreferences.getBoolean("condiciones", false));

        if (sharedPreferences.contains("plazasBorrador")) {
            etPlazas.setText(sharedPreferences.getString("plazasBorrador", ""));
        } else {
            int plazas = sharedPreferences.getInt("plazas", 0);
            if (plazas >= 1 && plazas <= 10) {
                etPlazas.setText(String.valueOf(plazas));
            } else {
                etPlazas.setText("");
            }
        }

        // Si aun no hay fecha ni hora guardadas, se utiliza la fecha y hora actuales.
        restaurarFechaHoraActual();
        String fecha = sharedPreferences.getString("fecha", "");
        if (!fecha.isEmpty()) {
            String[] partesFecha = fecha.split("/");
            if (partesFecha.length == 3) {
                try {
                    int dia = Integer.parseInt(partesFecha[0]);
                    int mes = Integer.parseInt(partesFecha[1]) - 1;
                    int anio = Integer.parseInt(partesFecha[2]);
                    dpFecha.updateDate(anio, mes, dia);
                } catch (NumberFormatException e) {
                    // Se mantiene la fecha actual si el formato no es correcto.
                }
            }
        }

        String hora = sharedPreferences.getString("hora", "");
        if (!hora.isEmpty()) {
            String[] partesHora = hora.split(":");
            if (partesHora.length == 2) {
                try {
                    int horas = Integer.parseInt(partesHora[0]);
                    int minutos = Integer.parseInt(partesHora[1]);
                    if (horas >= 0 && horas <= 23 && minutos >= 0 && minutos <= 59) {
                        tpHora.setHour(horas);
                        tpHora.setMinute(minutos);
                    }
                } catch (NumberFormatException e) {
                    // Se mantiene la hora actual si el formato no es correcto.
                }
            }
        }
    }

    private void restaurarFechaHoraActual() {
        dpFecha.clearFocus();
        tpHora.clearFocus();
        Calendar ahora = Calendar.getInstance();
        dpFecha.updateDate(ahora.get(Calendar.YEAR), ahora.get(Calendar.MONTH),
                ahora.get(Calendar.DAY_OF_MONTH));
        tpHora.setHour(ahora.get(Calendar.HOUR_OF_DAY));
        tpHora.setMinute(ahora.get(Calendar.MINUTE));
    }

    private void volverAnterior() {
        guardarDatos(true);
        finish();
    }

    private void limpiarDatos() {
        spTaller.setSelection(0);
        rgModalidad.clearCheck();
        cbMaterial.setChecked(false);
        cbCertificado.setChecked(false);
        cbCondiciones.setChecked(false);
        etPlazas.setText("");
        restaurarFechaHoraActual();

        // Eliminar solo las claves de Ana, sin afectar a los datos personales.
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("taller");
        editor.remove("modalidad");
        editor.remove("material");
        editor.remove("certificado");
        editor.remove("plazas");
        editor.remove("fecha");
        editor.remove("hora");
        editor.remove("condiciones");
        editor.remove("plazasBorrador");
        editor.apply();
    }
}
