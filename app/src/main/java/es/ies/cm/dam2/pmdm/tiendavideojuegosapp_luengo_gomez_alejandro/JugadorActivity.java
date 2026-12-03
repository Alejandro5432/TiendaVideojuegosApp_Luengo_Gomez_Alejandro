package es.ies.cm.dam2.pmdm.tiendavideojuegosapp_luengo_gomez_alejandro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class JugadorActivity extends AppCompatActivity {

    // Necesario para el resultado de elegir si asistir o no
    public static final String EXTRA_ASISTENCIA = "ASISTENCIA";
    private EditText etNombreJugador;
    private Button btnConfirmarUsuario ,btnVolverAlMenuJA;
    private TextView tvInfoAsistencia;

    // Declaro el ActivityResultLauncher
    private ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.jugador);

        inicializarComponentes();

        registrarAsistencia();

        // Botón para acceder a la siguiente actividad
        btnConfirmarUsuario.setOnClickListener(v-> {
            String nombre = etNombreJugador.getText().toString().trim();
            if(nombre.isEmpty()){
                Toast.makeText(this, "Introduzca el nombre", Toast.LENGTH_LONG).show();
                etNombreJugador.requestFocus();
            } else {
              Intent intent = new Intent(JugadorActivity.this, ConfirmarAsistenciaActivity.class);
              launcher.launch(intent);
            }
        });

        // Botón para regresar al menú principal del MainActivity
        btnVolverAlMenuJA.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
    }

    public void inicializarComponentes(){
        etNombreJugador = findViewById(R.id.etNombreJugador);
        btnConfirmarUsuario = findViewById(R.id.btnConfirmarUsuario);
        btnVolverAlMenuJA = findViewById(R.id.btnVolverAlMenuJA);
        tvInfoAsistencia = findViewById(R.id.tvInfoAsistencia);
    }

    // Registra el resultado de la elección realizada en la actividad de ConfirmarAsistencia (Asiste: sí/no)
    public void registrarAsistencia(){
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK){
                        Intent data = result.getData();

                        if(data != null){
                            boolean asistencia = data.getBooleanExtra(EXTRA_ASISTENCIA, false);
                            String nombre = etNombreJugador.getText().toString().trim();
                            String respuesta;

                            if(asistencia) {
                                respuesta = "CONFIRMO";
                            } else {
                                respuesta = "DESISTO";
                            }
                            String mensaje = "De acuerdo " + nombre + ", usted ha " + respuesta + " la asistencia al torneo.";
                            tvInfoAsistencia.setText(mensaje);
                        }
                    }
                });
    }
}
