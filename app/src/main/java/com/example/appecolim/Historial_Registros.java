package com.example.appecolim;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appecolim.entidades.Registro;
import com.example.appecolim.entidades.TipoResiduo;

import java.util.ArrayList;

public class Historial_Registros extends AppCompatActivity {

    RecyclerView rvRegistros;

    DBAccess dbAccess;

    ArrayList<Registro> listaRegistros;
    RegistroAdapter adapter;
    EditText edtBuscarFecha;
    Spinner spinnerFiltroResiduo;
    Button btnAplicarFiltro;
    Button btnLimpiarFiltro;
    TextView txtTotalRegistros;
    TextView txtTotalResiduos;
    ArrayList<TipoResiduo> listaResiduos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_historial_registros);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //inicializar vistas
        rvRegistros = findViewById(R.id.rvRegistros);
        edtBuscarFecha = findViewById(R.id.edtBuscarFecha);

        spinnerFiltroResiduo = findViewById(R.id.spinnerFiltroResiduo);

        btnAplicarFiltro = findViewById(R.id.btnAplicarFiltro);
        btnLimpiarFiltro = findViewById(R.id.btnLimpiarFiltro);

        txtTotalRegistros = findViewById(R.id.txtTotalRegistros);
        txtTotalResiduos = findViewById(R.id.txtTotalResiduos);

        rvRegistros.setLayoutManager(new LinearLayoutManager(this));

        dbAccess = new DBAccess(this);

        cargarSpinnerResiduos();

        mostrarTodos();


        btnAplicarFiltro.setOnClickListener(v -> aplicarFiltros());

        btnLimpiarFiltro.setOnClickListener(v -> {

            edtBuscarFecha.setText("");

            spinnerFiltroResiduo.setSelection(0);

            mostrarTodos();

        });
    }

    private void cargarSpinnerResiduos(){
        listaResiduos = dbAccess.listarTipoResiduos();

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Todos");

        for(TipoResiduo r : listaResiduos){
            nombres.add(r.getNombreResiduo());
        }

        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                nombres
        );

        spinnerFiltroResiduo.setAdapter(adapterSpinner);
    }

    private void aplicarFiltros(){
        String fecha = edtBuscarFecha.getText().toString().trim();

        String residuoSeleccionado = spinnerFiltroResiduo.getSelectedItem().toString();

        listaRegistros = dbAccess.listarRegistros(); // base

        ArrayList<Registro> filtrados = new ArrayList<>();

        for(Registro r : listaRegistros){

            boolean coincideFecha = fecha.isEmpty() || r.getFecha().contains(fecha);

            boolean coincideResiduo = residuoSeleccionado.equals("Todos") ||
                    r.getNombreResiduo().equals(residuoSeleccionado);

            if(coincideFecha && coincideResiduo){
                filtrados.add(r);
            }
        }

        adapter = new RegistroAdapter(filtrados);

        rvRegistros.setAdapter(adapter);

        txtTotalRegistros.setText("Total registros: " + filtrados.size());
    }

    private void mostrarTodos(){
        listaRegistros = dbAccess.listarRegistros();

        adapter = new RegistroAdapter(listaRegistros);

        rvRegistros.setAdapter(adapter);

        actualizarTotales();
    }

    private void actualizarTotales(){
        int totalRegistros = dbAccess.contarRegistros();

        double totalResiduos = dbAccess.obtenerTotalResiduos();

        txtTotalRegistros.setText("Total registros: " + totalRegistros);

        txtTotalResiduos.setText("Total residuos: " + totalResiduos + " kg");
    }

    @Override
    protected void onResume() {
        super.onResume();
        mostrarTodos();
    }

}