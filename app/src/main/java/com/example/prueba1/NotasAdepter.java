package com.example.prueba1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NotasAdepter extends RecyclerView.Adapter<NotasAdepter.NotaViewHolder> {

    private List<String> listaDeNotas;

    public NotasAdepter(List<String> listaDeNotas) {
        this.listaDeNotas = listaDeNotas;
    }

    @NonNull
    @Override
    public NotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_nota, parent, false);
        return new NotaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotaViewHolder holder, int position) {
        String nota = listaDeNotas.get(position);
        holder.textViewNotaContenido.setText(nota);
    }

    @Override
    public int getItemCount() {
        return listaDeNotas.size();
    }

    public static class NotaViewHolder extends RecyclerView.ViewHolder {
        TextView textViewNotaContenido;

        public NotaViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewNotaContenido = itemView.findViewById(R.id.textViewNotaContenido);
        }
    }
}
