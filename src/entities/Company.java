package entities;

import entities.TaxPayer;

public class Company extends TaxPayer {

    private int numeroFuncionarios;

    public Company() {
        super();
    }

    public Company(String nome, Double rendaAnual, int numeroFuncionarios) {
        super(nome, rendaAnual);
        this.numeroFuncionarios = numeroFuncionarios;
    }

    public int getNumeroFuncionarios() {
        return numeroFuncionarios;
    }

    public void setNumeroFuncionarios(int numeroFuncionarios) {
        this.numeroFuncionarios = numeroFuncionarios;
    }

    @Override
    public double tax() {
        double aliquota = (getNumeroFuncionarios() > 10) ? 0.14 : 0.16;
        double imposto = getRendaAnual() * aliquota;

        return imposto;
    }
}