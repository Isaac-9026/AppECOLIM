package com.example.appecolim;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.appecolim.entidades.Instalacion;
import com.example.appecolim.entidades.Registro;
import com.example.appecolim.entidades.TipoResiduo;
import com.example.appecolim.entidades.Trabajador;

import java.util.ArrayList;
import java.util.Calendar;

public class Editar_Registro extends AppCompatActivity {

    Spinner spinnerTrabajador, spinnerInstalacion, spinnerResiduo;
    EditText edtFecha, edtCantidad, edtArea, edtObservaciones;
    Button btnActualizar;

    DBAccess acceso;

    int idRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_registro);

        spinnerTrabajador = findViewById(R.id.spinnerTrabajadorEditar);
        spinnerInstalacion = findViewById(R.id.spinnerInstalacionEditar);
        spinnerResiduo = findViewById(R.id.spinnerResiduoEditar);

        edtFecha = findViewById(R.id.edtFechaEditar);
        edtCantidad = findViewById(R.id.edtCantidadEditar);
        edtArea = findViewById(R.id.edtAreaEditar);
        edtObservaciones = findViewById(R.id.edtObservacionesEditar);

        btnActualizar = findViewById(R.id.btnActualizarRegistro);

        acceso = new DBAccess(this);

        // Recibir ID
        idRegistro = getIntent().getIntExtra("id", -1);

        cargarSpinners();

        cargarDatosRegistro();

        edtFecha.setOnClickListener(v -> abrirCalendario());

        btnActualizar.setOnClickListener(v -> actualizarRegistro());
    }

    private void cargarSpinners(){
        ArrayList<String> listaTrabajadores = new ArrayList<>();
        for(Trabajador t : acceso.listarTrabajadores()){
            listaTrabajadores.add(t.getNombres()+" "+t.getApellidos());
        }

        ArrayAdapter<String> adapterTrabajador =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaTrabajadores);
        adapterTrabajador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTrabajador.setAdapter(adapterTrabajador);

        ArrayList<String> listaInstalaciones = new ArrayList<>();
        for(Instalacion i : acceso.listarInstalaciones()){
            listaInstalaciones.add(i.getNombreInstalacion());
        }

        ArrayAdapter<String> adapterInstalacion =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaInstalaciones);
        adapterInstalacion.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerInstalacion.setAdapter(adapterInstalacion);



        ArrayList<String> listaResiduos = new ArrayList<>();
        for(TipoResiduo r : acceso.listarTipoResiduos()){
            listaResiduos.add(r.getNombreResiduo());
        }

        ArrayAdapter<String> adapterResiduo =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaResiduos);
        adapterResiduo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerResiduo.setAdapter(adapterResiduo);

    }

    private void cargarDatosRegistro(){
        Registro r = acceso.buscarRegistroPorID(idRegistro);

        if(r == null){
            Toast.makeText(this,"Registro no encontrado",Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        edtFecha.setText(r.getFecha());
        edtCantidad.setText(String.valueOf(r.getCantidad()));
        edtArea.setText(r.getArea());
        edtObservaciones.setText(r.getObservaciones());
    }

    private void abrirCalendario(){
        Calendar calendario = Calendar.getInstance();

        int año = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {

                    String fecha = String.format("%02d/%02d/%d",
                            dayOfMonth, month+1, year);

                    edtFecha.setText(fecha);

                }, año, mes, dia);

        datePickerDialog.show();
    }

    private void actualizarRegistro(){
        String fecha = edtFecha.getText().toString();
        String cantidadStr = edtCantidad.getText().toString();
        String area = edtArea.getText().toString();
        String observaciones = edtObservaciones.getText().toString();

        if(fecha.isEmpty() || cantidadStr.isEmpty()){
            Toast.makeText(this,"Complete los campos",Toast.LENGTH_SHORT).show();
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

        boolean resultado = acceso.actualizarRegistro(
                idRegistro,
                new Registro(fecha,cantidad,area,observaciones,
                        idTrabajador,idInstalacion,idResiduo)
        );

        if(resultado){

            Toast.makeText(this,"Registro actualizado",Toast.LENGTH_SHORT).show();
            finish();

        }else{

            Toast.makeText(this,"Error al actualizar",Toast.LENGTH_SHORT).show();

        }

    }


}