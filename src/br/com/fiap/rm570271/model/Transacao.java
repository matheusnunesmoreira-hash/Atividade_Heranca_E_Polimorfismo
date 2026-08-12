package br.com.fiap.rm570271.model;

import java.time.LocalDate;

public abstract class Transacao {

    private Integer codigoUsuario;
    private Integer codigoCategoria;
    private Double valor;
    private LocalDate data;
    private String descricao;
    private boolean registrada;

    protected Transacao() {
        this.registrada = false;
    }

    protected Transacao(Integer codigoUsuario, Integer codigoCategoria, Double valor,
                        LocalDate data, String descricao) {
        this.codigoUsuario = codigoUsuario;
        this.codigoCategoria = codigoCategoria;
        this.valor = valor;
        this.data = data;
        this.descricao = descricao;
        this.registrada = false;
    }

    public Integer getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(Integer codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public Integer getCodigoCategoria() {
        return codigoCategoria;
    }

    public void setCodigoCategoria(Integer codigoCategoria) {
        this.codigoCategoria = codigoCategoria;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isRegistrada() {
        return registrada;
    }

    public void registrar() {
        registrada = true;
    }

    public String gerarResumo() {
        String quebraLinha = System.lineSeparator();
        StringBuilder resumo = new StringBuilder();

        resumo.append("=== Resumo da ")
                .append(getClass().getSimpleName())
                .append(" ===")
                .append(quebraLinha)
                .append("Código do usuário: ")
                .append(codigoUsuario)
                .append(quebraLinha)
                .append("Código da categoria: ")
                .append(codigoCategoria)
                .append(quebraLinha)
                .append("Valor: ")
                .append(valor)
                .append(quebraLinha)
                .append("Data: ")
                .append(data)
                .append(quebraLinha)
                .append("Descrição: ")
                .append(descricao)
                .append(quebraLinha)
                .append("Registrada: ")
                .append(registrada)
                .append(quebraLinha)
                .append("-------------------------");

        return resumo.toString();
    }

    public abstract double calcularImpactoNoSaldo();
}
