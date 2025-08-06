package com.example.apigeek.ui.inicio;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.apigeek.GeekActivity;
import com.example.apigeek.R;

public class InicioFragment extends Fragment {
   ImageButton botaoLinks1 ,botaoLinks2 ,botaoLinks3 ;
    String link1 = "https://mangabr.org/";
    String link2 = "https://mangaonline.blog/";
    String link3 = "https://visionary-sorbet-c398e2.netlify.app/";







    @SuppressLint("MissingInflatedId")
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_inicio, container, false);

        // Configura o botão com a imagem
        botaoLinks1 = view.findViewById(R.id.botaoLink1);
        Glide.with(this)
                .load(R.drawable.manga_online_2)
                .into(botaoLinks1);




botaoLinks2=view.findViewById(R.id.botaoLink2);
        botaoLinks3=view.findViewById(R.id.BotaoLink3);

        // Adiciona o evento de clique para abrir a GeekActivity
        botaoLinks1 .setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            //Navegar de um fragmento para um activity
                Intent intent = new Intent(getActivity(), GeekActivity.class);
                intent.putExtra("url_do_site", link1);
                startActivity(intent);
            }

        });
        // Adiciona o evento de clique para abrir a GeekActivity
        botaoLinks2 .setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Navegar de um fragmento para um activity
                Intent intent = new Intent(getActivity(), GeekActivity.class);
                intent.putExtra("url_do_site", link2);
                startActivity(intent);
            }

        });
        // Adiciona o evento de clique para abrir a GeekActivity
        botaoLinks3 .setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Navegar de um fragmento para um activity
                Intent intent = new Intent(getActivity(), GeekActivity.class);
                intent.putExtra("url_do_site", link3);
                startActivity(intent);
            }

        });






        return view;
    }
}
