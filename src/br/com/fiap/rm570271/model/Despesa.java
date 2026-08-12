package br.com.fiap.rm570271.model;

import java.time.LocalDate;

public class Despesa extends Transacao {

    private Integer codigoDespesa;

    public Despesa() {
    }

    public Despesa(Integer codigoDespesa, Integer codigoUsuario, Integer codigoCategoria,
                   Double valor, LocalDate data, String descricao) {
        super(codigoUsuario, codigoCategoria, valor, data, descricao);
        this.codigoDespesa = codigoDespesa;
    }

    public Integer getCodigoDespesa() {
        return codigoDespesa;
    }

    public void setCodigoDespesa(Integer codigoDespesa) {
        this.codigoDespesa = codigoDespesa;
    }

    @Override
    public double calcularImpactoNoSaldo() {
        return -getValor();
    }
}
