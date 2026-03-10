package com.example.appecolim;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.app.AlertDialog;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appecolim.entidades.Registro;

import java.util.ArrayList;

public class RegistroAdapter extends RecyclerView.Adapter<RegistroAdapter.ViewHolder> {

    private ArrayList<Registro> registros;
    public RegistroAdapter(ArrayList<Registro> registros) {
        this.registros = registros;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Registro r = registros.get(position);

        holder.tvTrabajador.setText("Trabajador: " + r.getNombreTrabajador());
        holder.tvInstalacion.setText("Instalación: " + r.getNombreInstalacion());
        holder.tvResiduo.setText("Residuo: " + r.getNombreResiduo());
        holder.tvFecha.setText("Fecha: " + r.getFecha());
        holder.tvCantidad.setText("Cantidad: " + r.getCantidad() + " kg");
        holder.tvArea.setText("Área: " + r.getArea());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), Editar_Registro.class);

            intent.putExtra("id", r.getIdRegistro());

            v.getContext().startActivity(intent);
        });

        holder.itemView.setOnLongClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());

            builder.setTitle("Eliminar registro");
            builder.setMessage("¿Desea eliminar este registro?");
            builder.setPositiveButton("SI", (dialog, which) -> {

                DBAccess db = new DBAccess(v.getContext());

                db.eliminarRegistro(r.getIdRegistro());

                registros.remove(holder.getAdapterPosition());

                notifyItemRemoved(holder.getAdapterPosition());

            });

            builder.setNegativeButton("NO", null);
            builder.show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return registros.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTrabajador, tvInstalacion, tvResiduo, tvFecha, tvCantidad, tvArea;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTrabajador = itemView.findViewById(R.id.tvTrabajador);
            tvInstalacion = itemView.findViewById(R.id.tvInstalacion);
            tvResiduo = itemView.findViewById(R.id.tvResiduo);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
            tvArea = itemView.findViewById(R.id.tvArea);
        }
    }
}