package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        List<Personagem> personagens = new ArrayList<>();

        personagens.add(new Guerreiro());
        personagens.add(new Mago());
        personagens.add(new Arqueiro());

        for (Personagem p: personagens){
            p.atacar();
        }
    }
}
