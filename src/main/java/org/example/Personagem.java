package org.example;

public class Personagem {
    protected String nome;
    protected double vida;

    public void atacar(){
        vida = vida-1;
        System.out.println("O dano foi de 1");
    }

}
