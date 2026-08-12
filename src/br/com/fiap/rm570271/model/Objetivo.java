package br.com.fiap.rm570271.model;

import java.time.LocalDate;

public class Objetivo {

    private Integer codigoObjetivo;
    private Integer codigoUsuario;
    private String nomeObjetivo;
    private String descricao;
    private Double valorAlvo;
    private LocalDate dataLimite;

    public Objetivo() {
    }

    public Objetivo(Integer codigoObjetivo, Integer codigoUsuario, String nomeObjetivo,
                    String descricao, Double valorAlvo, LocalDate dataLimite) {
        this.codigoObjetivo = codigoObjetivo;
        this.codigoUsuario = codigoUsuario;
        this.nomeObjetivo = nomeObjetivo;
        this.descricao = descricao;
        this.valorAlvo = valorAlvo;
        this.dataLimite = dataLimite;
    }

    public Integer getCodigoObjetivo() {
        return codigoObjetivo;
    }

    public void setCodigoObjetivo(Integer codigoObjetivo) {
        this.codigoObjetivo = codigoObjetivo;
    }

    public Integer getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(Integer codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public String getNomeObjetivo() {
        return nomeObjetivo;
    }

    public void setNomeObjetivo(String nomeObjetivo) {
        this.nomeObjetivo = nomeObjetivo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValorAlvo() {
        return valorAlvo;
    }

    public void setValorAlvo(Double valorAlvo) {
        this.valorAlvo = valorAlvo;
    }

    public LocalDate getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(LocalDate dataLimite) {
        this.dataLimite = dataLimite;
    }
}
