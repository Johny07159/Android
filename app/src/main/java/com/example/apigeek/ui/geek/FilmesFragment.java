package com.example.apigeek.ui.geek;// InicioFragment.java
// Este fragmento carrega um WebView para exibir um site dentro do app

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.apigeek.R;

public class FilmesFragment extends Fragment {
    // Declaração do WebView
    private WebView webView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Infla o layout do fragmento
        View view = inflater.inflate(R.layout.fragment_filmes, container, false);

        // Inicializa o WebView
        webView = view.findViewById(R.id.geek);
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true); // Ativa o JavaScript para melhor compatibilidade


        // Define um WebViewClient para que o site seja carregado dentro do app
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://mangadex.org/"); // Substitui pelo URL desejado

        return view; // Retorna a view com o WebView configurado
    }
}
