package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNumero1, etNumero2;
    private TextView tvResultado;
    private Button btnSumar, btnRestar, btnMultiplicar, btnDividir, btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar las vistas
        initializeViews();

        // Configurar los listeners para los botones
        setButtonListeners();
    }

    private void initializeViews() {
        etNumero1 = findViewById(R.id.etNumero1);
        etNumero2 = findViewById(R.id.etNumero2);
        tvResultado = findViewById(R.id.tvResultado);
        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);
        btnLimpiar = findViewById(R.id.btnLimpiar);
    }

    private void setButtonListeners() {
        // Botón Sumar
        btnSumar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realizarOperacion("suma");
            }
        });

        // Botón Restar
        btnRestar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realizarOperacion("resta");
            }
        });

        // Botón Multiplicar
        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realizarOperacion("multiplicacion");
            }
        });

        // Botón Dividir
        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realizarOperacion("division");
            }
        });

        // Botón Limpiar
        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarCampos();
            }
        });
    }

    private void realizarOperacion(String operacion) {
        try {
            // Obtener los valores de los EditText
            String num1Str = etNumero1.getText().toString().trim();
            String num2Str = etNumero2.getText().toString().trim();

            // Validar que los campos no estén vacíos
            if (num1Str.isEmpty() || num2Str.isEmpty()) {
                mostrarMensaje("Por favor, ingrese ambos números");
                return;
            }

            // Convertir a double para permitir decimales
            double numero1 = Double.parseDouble(num1Str);
            double numero2 = Double.parseDouble(num2Str);
            double resultado = 0;

            // Realizar la operación según el tipo
            switch (operacion) {
                case "suma":
                    resultado = numero1 + numero2;
                    break;
                case "resta":
                    resultado = numero1 - numero2;
                    break;
                case "multiplicacion":
                    resultado = numero1 * numero2;
                    break;
                case "division":
                    if (numero2 == 0) {
                        mostrarMensaje("Error: No se puede dividir entre cero");
                        return;
                    }
                    resultado = numero1 / numero2;
                    break;
                default:
                    mostrarMensaje("Operación no válida");
                    return;
            }

            // Mostrar el resultado
            mostrarResultado(resultado);

        } catch (NumberFormatException e) {
            mostrarMensaje("Error: Por favor ingrese números válidos");
        } catch (Exception e) {
            mostrarMensaje("Error: " + e.getMessage());
        }
    }

    private void mostrarResultado(double resultado) {
        // Si el resultado es un número entero, mostrarlo sin decimales
        if (resultado == (long) resultado) {
            tvResultado.setText(String.valueOf((long) resultado));
        } else {
            // Mostrar con 2 decimales máximo
            tvResultado.setText(String.format("%.2f", resultado));
        }
    }

    private void limpiarCampos() {
        etNumero1.setText("");
        etNumero2.setText("");
        tvResultado.setText("0");
        etNumero1.requestFocus();
    }

    private void mostrarMensaje(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}