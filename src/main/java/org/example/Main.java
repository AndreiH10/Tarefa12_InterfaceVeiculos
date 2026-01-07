package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        List<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro());
        veiculos.add(new Moto());
        veiculos.add(new Bicicleta());

        for(Veiculo v : veiculos){
            v.acelerar();
            v.frear();
            System.out.println("-------------------");
        }
    }
}
