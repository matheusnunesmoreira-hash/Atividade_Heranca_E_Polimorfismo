package br.com.fiap.rm570271.model;

import java.time.LocalDate;

public class Receita extends Transacao {

    private Integer codigoReceita;

    public Receita() {
    }

    public Receita(Integer codigoReceita, Integer codigoUsuario, Integer codigoCategoria,
                   Double valor, LocalDate data, String descricao) {
        super(codigoUsuario, codigoCategoria, valor, data, descricao);
        this.codigoReceita = codigoReceita;
    }

    public Integer getCodigoReceita() {
        return codigoReceita;
    }

    public void setCodigoReceita(Integer codigoReceita) {
        this.codigoReceita = codigoReceita;
    }

    @Override
    public double calcularImpactoNoSaldo() {
        return getValor();
    }
}
