package com.example.pedrapapeltesoura;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;


public class MainActivity extends AppCompatActivity {


    TextView txtJogador;
    TextView txtComputador;
    TextView txtJogadaPC;
    TextView txtResultado;


    int jogador = 0;
    int computador = 0;


    String[] jogadas = {"Pedra", "Papel", "Tesoura"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);



        txtJogador = findViewById(R.id.txtJogador);
        txtComputador = findViewById(R.id.txtComputador);
        txtJogadaPC = findViewById(R.id.txtJogadaPC);
        txtResultado = findViewById(R.id.txtResultado);



        ImageButton pedra = findViewById(R.id.btnPedra);
        ImageButton papel = findViewById(R.id.btnPapel);
        ImageButton tesoura = findViewById(R.id.btnTesoura);


        Button nova = findViewById(R.id.btnNova);
        Button finalizar = findViewById(R.id.btnFinalizar);



        pedra.setOnClickListener(v -> jogar("Pedra"));

        papel.setOnClickListener(v -> jogar("Papel"));

        tesoura.setOnClickListener(v -> jogar("Tesoura"));



        nova.setOnClickListener(v -> {


            jogador = 0;

            computador = 0;


            mostrarPontos();


            txtJogadaPC.setText("Jogada do computador:");

            txtResultado.setText("Nova partida!");


        });



        finalizar.setOnClickListener(v -> finish());


    }



    public void jogar(String escolha) {


        Random sorteio = new Random();


        String pc = jogadas[sorteio.nextInt(3)];



        txtJogadaPC.setText("Computador escolheu: " + pc);



        if (escolha.equals(pc)) {


            txtResultado.setText("Empate!");


        }


        else if (

                escolha.equals("Pedra") && pc.equals("Tesoura")

                        ||

                        escolha.equals("Papel") && pc.equals("Pedra")

                        ||

                        escolha.equals("Tesoura") && pc.equals("Papel")

        ) {


            jogador++;


            txtResultado.setText("Você venceu!");


        }


        else {


            computador++;


            txtResultado.setText("Você perdeu!");


        }



        mostrarPontos();


    }



    public void mostrarPontos() {


        txtJogador.setText("Jogador: " + jogador);


        txtComputador.setText("Computador: " + computador);


    }


}