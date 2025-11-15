package com.example.proyecto2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Registro extends AppCompatActivity {

    EditText edtnombre, edtapellido, edtcorreo, edtcontra, edtconfircontra;
    Button btregistrar;
    DBUser dbUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        edtnombre = findViewById(R.id.nombres);
        edtapellido = findViewById(R.id.apellidos);
        edtcorreo = findViewById(R.id.correo);
        edtcontra = findViewById(R.id.contra);
        edtconfircontra = findViewById(R.id.confirmar);
        btregistrar = findViewById(R.id.nextButton);
        //Instancia de la clase de la base de datos SQLite
        dbUser = new DBUser(this);
        //Llamada al evento click del boton
        btregistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = edtnombre.getText().toString();
                String apellido = edtapellido.getText().toString();
                String correo = edtcorreo.getText().toString();
                String contrasena = edtcontra.getText().toString();
                String confirmar = edtconfircontra.getText().toString();

                if (!contrasena.equals(confirmar)) {
                    Toast.makeText(getApplicationContext(), "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
                    return;
                }
                Usuario usuario = new Usuario(nombre, apellido, correo, contrasena);
                //Llamada y respuesta de la insercion con SQLite
                boolean exito = dbUser.insertarUsuario(usuario);
                if (exito) {
                    Toast.makeText(getApplicationContext(), "Registro exitoso", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(getApplicationContext(), ListaUsuarios.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(getApplicationContext(), "Error al registrar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}