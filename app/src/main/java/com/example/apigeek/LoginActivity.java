package com.example.apigeek;

import static android.app.PendingIntent.getActivity;
import static android.view.View.GONE;
import static android.widget.Toast.LENGTH_SHORT;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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

import com.example.apigeek.ui.geek.FilmesFragment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginActivity extends AppCompatActivity {

    EditText email;
    EditText nome;
    EditText senha;
    TextView cadastro;
    Button entrar;

    Button cadastra;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        email = findViewById(R.id.email);
        nome = findViewById(R.id.nome);
        senha = findViewById(R.id.senha);
        cadastro = findViewById(R.id.cadastro);
        entrar = findViewById(R.id.entrar);
        cadastra = findViewById(R.id.Cadastra);

        email.setVisibility(GONE);
        cadastra.setVisibility(GONE);

        Connection conexao = ConexaoBanco.conectar();
        if (conexao != null) {
            Log.d("Conexão", "Conexão estabelecida com sucesso!");

            // Faça suas operações de banco de dados aqui
            ConexaoBanco.fecharConexao(conexao);
        } else {
            Log.d("Conexão", "Erro ao conectar ao banco de dados!");
        }

        entrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Connection con = ConexaoBanco.conectar();
                    String Sql = "Select * from usuario where nome = ? and senha = ? ";
                    PreparedStatement stmt = con.prepareStatement(Sql);
                    stmt.setString(1, nome.getText().toString());
                    stmt.setString(2, senha.getText().toString());
                    ResultSet Rs = stmt.executeQuery();
                    if (Rs.next()) {


                        Toast.makeText(getApplicationContext(), "Senha correta", LENGTH_SHORT).show();
                        Intent menu = new Intent(LoginActivity.this,MainActivity.class);
                        startActivity(menu);
                        finish();

                        stmt.close();
                    }
                    else {
                        Toast.makeText(getApplicationContext(), "Usuario ou Senha incorreta", LENGTH_SHORT).show();
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }

        });
        cadastro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cadastra.setVisibility(View.VISIBLE);
                email.setVisibility(View.VISIBLE);
                entrar.setVisibility(View.GONE);
                cadastro.setVisibility(GONE);

            }
        });

        cadastra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                try {
                    Connection con = ConexaoBanco.conectar();
                    String Sql = "Insert into usuario (nome,senha,email) VALUES(?,?,?); ";
                    PreparedStatement stmt = con.prepareStatement(Sql);
                    stmt.setString(1, nome.getText().toString());
                    stmt.setString(2, senha.getText().toString());
                    stmt.setString(3, email.getText().toString());
                    stmt.execute();

                    Intent menu = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(menu);
                    finish();

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }

        });
    }
    private String getActivity() {
        return null;
    }
}