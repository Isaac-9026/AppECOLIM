package com.example.appecolim;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.appecolim.entidades.Registro;
import com.example.appecolim.entidades.Trabajador;
import com.example.appecolim.entidades.Instalacion;
import com.example.appecolim.entidades.TipoResiduo;

import java.util.ArrayList;

import android.app.DatePickerDialog;
import java.util.Calendar;

public class Registrar_Residuos extends AppCompatActivity {

    Spinner spinnerTrabajador, spinnerInstalacion, spinnerResiduo;
    EditText edtFecha, edtCantidad, edtArea, edtObservaciones;
    Button btnGuardarRegistro;

    Context context = this;
    DBAccess acceso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registrar_residuos);

        spinnerTrabajador = findViewById(R.id.spinnerTrabajador);
        spinnerInstalacion = findViewById(R.id.spinnerInstalacion);
        spinnerResiduo = findViewById(R.id.spinnerResiduo);
        edtFecha = findViewById(R.id.edtFecha);
        edtCantidad = findViewById(R.id.edtCantidad);
        edtArea = findViewById(R.id.edtArea);
        edtObservaciones = findViewById(R.id.edtObservaciones);
        btnGuardarRegistro = findViewById(R.id.btnGuardarRegistro);

        acceso = new DBAccess(context);

        cargarSpinnerTrabajadores();
        cargarSpinnerInstalaciones();
        cargarSpinnerResiduos();

        edtFecha.setFocusable(false);
        edtFecha.setClickable(true);

        edtFecha.setOnClickListener(v -> abrirCalendario());

        btnGuardarRegistro.setOnClickListener(v -> registrar());
    }

    private void cargarSpinnerTrabajadores() {
        ArrayList<String> listaTrabajadoresNombres = new ArrayList<>();
        ArrayList<Trabajador> listaTrabajadores = acceso.listarTrabajadores();

        for (Trabajador t : listaTrabajadores) {

            String nombreCompleto = t.getNombres() + " " + t.getApellidos();

            if (!listaTrabajadoresNombres.contains(nombreCompleto)) {
                listaTrabajadoresNombres.add(nombreCompleto);
            }
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                listaTrabajadoresNombres);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTrabajador.setAdapter(adapter);
    }

    private void cargarSpinnerInstalaciones() {
        ArrayList<String> listaInstalacionesNombres = new ArrayList<>();
        ArrayList<Instalacion> listaInstalaciones = acceso.listarInstalaciones();

        for (Instalacion i : listaInstalaciones) {
            listaInstalacionesNombres.add(i.getNombreInstalacion());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                listaInstalacionesNombres);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerInstalacion.setAdapter(adapter);
    }

    private void cargarSpinnerResiduos() {
        ArrayList<String> listaResiduosNombres = new ArrayList<>();
        ArrayList<TipoResiduo> listaResiduos = acceso.listarTipoResiduos();

        for (TipoResiduo r : listaResiduos) {
            listaResiduosNombres.add(r.getNombreResiduo());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                listaResiduosNombres);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerResiduo.setAdapter(adapter);
    }

    private void registrar() {
        String fecha = edtFecha.getText().toString().trim();
        String cantidadStr = edtCantidad.getText().toString().trim();
        String area = edtArea.getText().toString().trim();
        String observaciones = edtObservaciones.getText().toString().trim();

        if (fecha.isEmpty()) {
            edtFecha.setError("Seleccione fecha");
            edtFecha.requestFocus();
            return;
        }

        if (cantidadStr.isEmpty()) {
            edtCantidad.setError("Ingrese cantidad");
            edtCantidad.requestFocus();
            return;
        }

        if (area.isEmpty()) {
            edtArea.setError("Ingrese área");
            edtArea.requestFocus();
            return;
        }

        int idTrabajador = acceso.listarTrabajadores()
                .get(spinnerTrabajador.getSelectedItemPosition())
                .getIdTrabajador();

        int idInstalacion = acceso.listarInstalaciones()
                .get(spinnerInstalacion.getSelectedItemPosition())
                .getIdInstalacion();

        int idResiduo = acceso.listarTipoResiduos()
                .get(spinnerResiduo.getSelectedItemPosition())
                .getIdResiduo();

        double cantidad = Double.parseDouble(cantidadStr);

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Registro de Residuos");
        builder.setMessage("¿Desea guardar este registro?");

        builder.setPositiveButton("Sí", (dialog, which) -> {

            long idGenerado = acceso.agregarRegistro(
                    new Registro(fecha, cantidad, area, observaciones,
                            idTrabajador, idInstalacion, idResiduo)
            );

            if (idGenerado == -1) {
                Toast.makeText(context, "No se pudo guardar el registro", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(context,
                    "Registro guardado con ID: " + idGenerado,
                    Toast.LENGTH_LONG).show();

            edtFecha.setText("");
            edtCantidad.setText("");
            edtArea.setText("");
            edtObservaciones.setText("");

            spinnerTrabajador.setSelection(0);
            spinnerInstalacion.setSelection(0);
            spinnerResiduo.setSelection(0);
        });

        builder.setNegativeButton("No", null);
        builder.show();
    }

    private void abrirCalendario(){
        final Calendar calendario = Calendar.getInstance();

        int año = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {

                    String fechaSeleccionada = String.format("%02d/%02d/%d",
                            dayOfMonth, month + 1, year);

                    edtFecha.setText(fechaSeleccionada);

                }, año, mes, dia);

        datePickerDialog.show();
    }
}