package com.example.apigeek;

import static android.widget.Toast.LENGTH_LONG;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Menu;
import android.widget.TextView;
import android.widget.Toast;

import com.example.apigeek.databinding.NavHeaderMainBinding;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.navigation.NavigationView;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;

import com.example.apigeek.databinding.ActivityMainBinding;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    TextView usuarioLogado;
    TextView emailusuario;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);
        binding.appBarMain.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null)
                        .setAnchorView(R.id.fab).show();
            }
        });

        usuarioLogado = findViewById(R.id.usuarioLogado);
        emailusuario = findViewById(R.id.emailusuario);


        try {
            // Recuperando o e-mail do usuário logado salvo no SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String usuarioLogado = sharedPreferences.getString("Usuario", "");


            Connection con = ConexaoBanco.conectar();
            String sql = "SELECT * FROM usuario";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
               //j Toast.makeText(getApplication(),,LENGTH_LONG).show();
                //usuarioLogado.setText(rs.getString("nome"));

                NavHeaderMainBinding navHeaderMainBinding = NavHeaderMainBinding.inflate(getLayoutInflater());
                // Aqui estamos pegando o NavigationView
                NavigationView navigationView = findViewById(R.id.nav_view);
                // Inflar o cabeçalho de navegação com o ViewBinding
                View headerView = navigationView.getHeaderView(0);
                // Agora você pode acessar o TextView dentro do cabeçalho
                TextView Usuario = headerView.findViewById(R.id.usuarioLogado);
                TextView EmailUsuario = headerView.findViewById(R.id.emailusuario);
                Usuario.setText(rs.getString("nome")); // Atualize o texto do TextView

                EmailUsuario.setText(rs.getString("email"));

            }
            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_inicio, R.id.nav_inicio)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}