package com.example.appecolim;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnActRegistrar, btnActVerRegistros;

    //Inicializar UI
    private void loadUI(){
        btnActRegistrar = findViewById(R.id.btnActRegistrar);
        btnActVerRegistros = findViewById(R.id.btnActVerRegistros);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            return insets;
        });

        loadUI();

        //Eventos de los botones
        btnActRegistrar.setOnClickListener(v -> {
            startActivity(new Intent(getApplicationContext(), Registrar_Residuos.class));
        });

        btnActVerRegistros.setOnClickListener(v -> {
            startActivity(new Intent(getApplicationContext(), Historial_Registros.class));
        });

    }
}