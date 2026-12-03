package es.ies.cm.dam2.pmdm.tiendavideojuegosapp_luengo_gomez_alejandro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

// NOTA: casi seguro que eliminaré esta clase
public class JuegosCompradosActivity extends AppCompatActivity {
    // Declaro las variables
    private EditText etContadorJuegosComprados;
    private Button btnCheck, btnReset, btnVolverAlMenuMa;
    private int contadorClicks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.juegos_comprados);

        // Inicializo las variables en onCreate
        etContadorJuegosComprados = findViewById(R.id.etContadorJuegosComprados);
        btnCheck = findViewById(R.id.btnCheck);
        btnReset = findViewById(R.id.btnReset);
        btnVolverAlMenuMa = findViewById(R.id.btnVolverAlMenuMA);

        // Incremento el contador al hacer clic
        btnCheck.setOnClickListener(v-> {
            contadorClicks++;
            // Convierto el int inicializarComponentes String y lo asigno al EditText
            etContadorJuegosComprados.setText(String.valueOf(contadorClicks));
        });
        // Reseteo el contador al hacer clic
        btnReset.setOnClickListener(v-> {
            contadorClicks = 0;
            etContadorJuegosComprados.setText(String.valueOf(contadorClicks));
        });
        // Regresar al menú principal
        btnVolverAlMenuMa.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
    }
}