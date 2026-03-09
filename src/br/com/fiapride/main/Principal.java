package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {

        Veiculo v1 = new Veiculo();

        v1.setDono("Carlos");
        v1.setPlaca("ABC-1234");
        v1.setGasolina(0);

        v1.adicionarGasolina(50);
        v1.gastarGasolina(20);

        System.out.println(
            "Dono: " + v1.getDono() +
            " | Placa: " + v1.getPlaca() +
            " | Gasolina: " + v1.getGasolina()
        );
    }
}