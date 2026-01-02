package org.example;

public class Guerreiro extends Personagem{
    @Override
    public void atacar() {
        vida = vida -5;
        System.out.println("O dano foi 5");
    }
}
