package com.example.prueba1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Pagina2 extends AppCompatActivity {

    private EditText editTextNota;
    private RecyclerView recyclerViewNotas;
    private NotasAdepter notasAdapter;
    private ArrayList<String> listaDeNotas;

    private static final String PREFS_NAME = "MisNotasPrefs";
    private static final String KEY_NOTAS = "listaDeNotasGuardadas";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        // 1. Encontrar las vistas
        editTextNota = findViewById(R.id.editTextNota);
        Button btnGuardarNota = findViewById(R.id.btnGuardarNota);
        recyclerViewNotas = findViewById(R.id.recyclerViewNotas);

        // 2. Cargar las notas guardadas previamente
        cargarNotas();

        // 3. Configurar el RecyclerView
        notasAdapter = new NotasAdepter(listaDeNotas);
        recyclerViewNotas.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewNotas.setAdapter(notasAdapter);

        // 4. Configurar el listener del botón para guardar
        btnGuardarNota.setOnClickListener(v -> guardarNuevaNota());
    }

    private void cargarNotas() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        // Usamos un Set para guardar/cargar desde SharedPreferences
        Set<String> notasGuardadas = prefs.getStringSet(KEY_NOTAS, new HashSet<>());
        // Convertimos el Set a un ArrayList para el Adapter
        listaDeNotas = new ArrayList<>(notasGuardadas);
    }

    private void guardarNuevaNota() {
        String notaActual = editTextNota.getText().toString().trim();

        if (notaActual.isEmpty()) {
            Toast.makeText(this, "No puedes guardar una nota vacía", Toast.LENGTH_SHORT).show();
            return;
        }

        // Añadir la nueva nota a nuestra lista
        listaDeNotas.add(0, notaActual); // Se añade al principio para que aparezca arriba

        // Notificar al adaptador que un nuevo item fue insertado en la posición 0.
        notasAdapter.notifyItemInserted(0);

        //  Hacer scroll para que la nueva nota sea visible
        recyclerViewNotas.scrollToPosition(0);


        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putStringSet(KEY_NOTAS, new HashSet<>(listaDeNotas)); // Guardamos la lista actualizada
        editor.apply();

        // 5. Limpiar el campo de texto y confirmar al usuario
        editTextNota.setText("");
        Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show();
    }
}
