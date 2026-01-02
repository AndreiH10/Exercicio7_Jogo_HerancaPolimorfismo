package org.example;

public class Mago extends Personagem{
    @Override
    public void atacar() {
        vida = vida -10;
        System.out.println("O dano foi 10");
    }
}
