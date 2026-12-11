package com.example.listanorberto;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;

public class DetalleActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "id";
    private static final String TAG = "DetalleActivity";
    private static final String URL_VER = "http://10.0.2.2/api/ver.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        cargarVideojuego(id);
    }

    private void cargarVideojuego(int id) {
        String url = Uri.parse(URL_VER).buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> {
                    try {
                        String titulo = respuesta.getString("titulo");
                        TextView tvTitulo = findViewById(R.id.tvDetalleTitulo);
                        TextView tvPlataforma = findViewById(R.id.tvDetallePlataforma);
                        ImageView ivDetalle = findViewById(R.id.ivDetalle);

                        tvTitulo.setText(titulo);
                        tvPlataforma.setText(respuesta.getString("plataforma"));
                        Glide.with(this).load(respuesta.getString("imagen")).into(ivDetalle);
                        getSupportActionBar().setTitle(titulo);
                    } catch (JSONException e) {
                        Log.e(TAG, "JSON inesperado", e);
                    }
                },
                error -> {
                    Log.e(TAG, "Error al pedir " + url, error);
                    TextView tvMensaje = findViewById(R.id.tvDetalleTitulo);
                    if (error.networkResponse != null
                            && error.networkResponse.statusCode == 404) {
                        tvMensaje.setText(R.string.error_no_existe);
                    } else {
                        tvMensaje.setText(R.string.error_conexion);
                    }
                });

        RequestQueue cola = Volley.newRequestQueue(this);
        cola.add(peticion);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}