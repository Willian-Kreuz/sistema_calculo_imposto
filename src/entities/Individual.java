package entities;

import entities.TaxPayer;

public class Individual extends TaxPayer {

    private double despesasSaude;

    public Individual() {
        super();
    }

    public Individual(String nome, Double rendaAnual, double despesasSaude) {
        super(nome, rendaAnual);
        this.despesasSaude = despesasSaude;
    }

    public double getDespesasSaude() {
        return despesasSaude;
    }

    public void setDespesasSaude(double despesasSaude) {
        this.despesasSaude = despesasSaude;
    }

    @Override
    public double tax() {

        double aliquota = (getRendaAnual() < 20000.0) ? 0.15 : 0.25; // Faz a comparação para trazer a taxa
        double imposto = getRendaAnual() * aliquota - getDespesasSaude() * 0.50;
        return imposto;
    }
}