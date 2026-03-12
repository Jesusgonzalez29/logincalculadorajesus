package com.example.myapplication;; // Asegúrate de que coincida con tu proyecto

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Variables para el Login
    EditText etUsuario, etPassword;
    Button btnEntrar;
    LinearLayout layoutLogin, layoutCalculadora;
    TextView tvUsuarioLogueado;

    // Variables para Calculadora
    EditText etNum1, etNum2;
    Button btnSuma, btnResta, btnResto;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Enlazar componentes de la UI
        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnEntrar = findViewById(R.id.btnEntrar);
        layoutLogin = findViewById(R.id.layoutLogin);
        layoutCalculadora = findViewById(R.id.layoutCalculadora);
        tvUsuarioLogueado = findViewById(R.id.tvUsuarioLogueado);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnResto = findViewById(R.id.btnResto);
        tvResultado = findViewById(R.id.tvResultado);

        // Lógica del botón Entrar
        btnEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etUsuario.getText().toString();
                String pass = etPassword.getText().toString();

                // Validación: nombre jesus y clave 12345678
                if (nombre.equalsIgnoreCase("jesus") && pass.equals("12345678")) {
                    layoutLogin.setVisibility(View.GONE);
                    layoutCalculadora.setVisibility(View.VISIBLE);
                    tvUsuarioLogueado.setText("Usuario: " + nombre);
                } else {
                    Toast.makeText(MainActivity.this, "Error: Datos incorrectos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Lógica de Operaciones
        btnSuma.setOnClickListener(v -> calcular("suma"));
        btnResta.setOnClickListener(v -> calcular("resta"));
        btnResto.setOnClickListener(v -> calcular("resto"));
    }

    private void calcular(String operacion) {
        String s1 = etNum1.getText().toString();
        String s2 = etNum2.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        double n1 = Double.parseDouble(s1);
        double n2 = Double.parseDouble(s2);
        double res = 0;

        switch (operacion) {
            case "suma": res = n1 + n2; break;
            case "resta": res = n1 - n2; break;
            case "resto": res = n1 % n2; break;
        }

        tvResultado.setText("Resultado: " + res);
    }
}
