package com.example.proyecto2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    private List<Usuario> listaUsuarios;

    public UsuarioAdapter(List<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el layout para cada elemento de la lista
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        // Obtenemos un usuario de la lista por su posición
        Usuario usuario = listaUsuarios.get(position);
        // Asignamos los datos del usuario a los TextViews del layout
        holder.tvNombre.setText(usuario.getNombre());
        holder.tvApellido.setText(usuario.getApellido());
        holder.tvCorreo.setText(usuario.getCorreo());
    }

    @Override
    public int getItemCount() {
        // Devolvemos el número total de elementos en la lista
        return listaUsuarios.size();
    }

    // Clase interna para guardar las referencias de las vistas
    public static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvApellido, tvCorreo;

        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvApellido = itemView.findViewById(R.id.tvApellido);
            tvCorreo = itemView.findViewById(R.id.tvCorreo);
        }
    }
}