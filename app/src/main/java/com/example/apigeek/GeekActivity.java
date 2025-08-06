package com.example.apigeek;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GeekActivity extends AppCompatActivity {

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_geek);

        // Ajusta os insets do sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent = getIntent();
        String UrlDoSite = intent.getStringExtra("url_do_site"); // com isso aqui vou opegar o nome utilizado no intent.putExtra

        // Inicializa o WebView
        webView = findViewById(R.id.geekTela);
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true); // Ativa o JavaScript para melhor compatibilidade

        // Define um WebViewClient para que o site abra dentro do app
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(UrlDoSite); // Substitui pelo URL desejado





    }
}
