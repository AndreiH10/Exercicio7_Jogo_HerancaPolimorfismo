package org.example;

public class Arqueiro extends Personagem{
    @Override
    public void atacar() {
        vida = vida -8;
        System.out.println("O dano foi 8");
    }
}
