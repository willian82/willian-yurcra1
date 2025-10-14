package com.example.prueba1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button; // Import para Button
import android.widget.Toast; // Import para Toast

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    // Declara las variables
    private TextInputEditText editTextUsuario;
    private TextInputEditText editTextPassword;
    private Button btnIniciarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // --- INICIO DE NUESTRO CÓDIGO DE LOGIN ---

        //  Encontrar las vistas por su ID del archivo XML

        editTextUsuario = findViewById(R.id.editTextUsuario);
        editTextPassword = findViewById(R.id.editTextPassword);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);

        // . Configurar el listener para el clic del botón
        btnIniciarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                iniciarSesion();
            }
        });





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return WindowInsetsCompat.CONSUMED; // Devuelve los insets consumidos
        });

    }

    // Método privado para organizar mejor la lógica del login
    private void iniciarSesion() {
        //  Obtener el texto ingresado por el usuario
        String usuario = editTextUsuario.getText().toString().trim();    String password = editTextPassword.getText().toString().trim();

        //  Validación de campos vacíos
        if (usuario.isEmpty()) {
            editTextUsuario.setError("El campo de usuario es requerido");
            return;
        } else {
            editTextUsuario.setError(null);
        }

        if (password.isEmpty()) {
            editTextPassword.setError("El campo de contraseña es requerido");
            return;
        }

        // 5. Lógica de autenticación (ejemplo simple)
        if (usuario.equals("admin") && password.equals("1234")) {
            // Credenciales correctas
            Toast.makeText(this, "¡Inicio de sesión exitoso!", Toast.LENGTH_SHORT).show();


            Intent intent = new Intent(MainActivity.this, Pagina2.class);
            startActivity(intent);

            startActivity(intent);

            // Finalizar MainActivity para que el usuario no pueda volver con el botón "atrás"
            finish();

        } else {
            // Credenciales incorrectas
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
        }
    }
}
