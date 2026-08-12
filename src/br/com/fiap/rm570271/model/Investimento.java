package br.com.fiap.rm570271.model;

import java.time.LocalDate;

public class Investimento {

    private Integer codigoInvestimento;
    private Integer codigoUsuario;
    private Integer codigoTipoInvestimento;
    private String nomeInvestimento;
    private Double valorInvestido;
    private LocalDate dataAplicacao;
    private LocalDate dataVencimento;

    public Investimento() {
    }

    public Investimento(Integer codigoInvestimento, Integer codigoUsuario,
                        Integer codigoTipoInvestimento, String nomeInvestimento,
                        Double valorInvestido, LocalDate dataAplicacao,
                        LocalDate dataVencimento) {
        this.codigoInvestimento = codigoInvestimento;
        this.codigoUsuario = codigoUsuario;
        this.codigoTipoInvestimento = codigoTipoInvestimento;
        this.nomeInvestimento = nomeInvestimento;
        this.valorInvestido = valorInvestido;
        this.dataAplicacao = dataAplicacao;
        this.dataVencimento = dataVencimento;
    }

    public Integer getCodigoInvestimento() {
        return codigoInvestimento;
    }

    public void setCodigoInvestimento(Integer codigoInvestimento) {
        this.codigoInvestimento = codigoInvestimento;
    }

    public Integer getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(Integer codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public Integer getCodigoTipoInvestimento() {
        return codigoTipoInvestimento;
    }

    public void setCodigoTipoInvestimento(Integer codigoTipoInvestimento) {
        this.codigoTipoInvestimento = codigoTipoInvestimento;
    }

    public String getNomeInvestimento() {
        return nomeInvestimento;
    }

    public void setNomeInvestimento(String nomeInvestimento) {
        this.nomeInvestimento = nomeInvestimento;
    }

    public Double getValorInvestido() {
        return valorInvestido;
    }

    public void setValorInvestido(Double valorInvestido) {
        this.valorInvestido = valorInvestido;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public void setDataAplicacao(LocalDate dataAplicacao) {
        this.dataAplicacao = dataAplicacao;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }
}
