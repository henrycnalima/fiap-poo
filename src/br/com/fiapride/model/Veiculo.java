package br.com.fiapride.model;

public class Veiculo {

    private String dono;
    private String placa;
    private double gasolina;

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    public void setGasolina(double gasolina) {
        if (gasolina >= 0) {
            this.gasolina = gasolina;
        }
    }

    public void adicionarGasolina(double valor) {
        if (valor > 0) {
            gasolina += valor;
        }
    }

    public void gastarGasolina(double valor) {
        if (valor > 0 && gasolina >= valor) {
            gasolina -= valor;
        }
    }
}