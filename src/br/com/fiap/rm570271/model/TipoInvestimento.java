package br.com.fiap.rm570271.model;

public class TipoInvestimento {

    private Integer codigoTipoInvestimento;
    private String nomeTipoInvestimento;

    public TipoInvestimento() {
    }

    public TipoInvestimento(Integer codigoTipoInvestimento, String nomeTipoInvestimento) {
        this.codigoTipoInvestimento = codigoTipoInvestimento;
        this.nomeTipoInvestimento = nomeTipoInvestimento;
    }

    public Integer getCodigoTipoInvestimento() {
        return codigoTipoInvestimento;
    }

    public void setCodigoTipoInvestimento(Integer codigoTipoInvestimento) {
        this.codigoTipoInvestimento = codigoTipoInvestimento;
    }

    public String getNomeTipoInvestimento() {
        return nomeTipoInvestimento;
    }

    public void setNomeTipoInvestimento(String nomeTipoInvestimento) {
        this.nomeTipoInvestimento = nomeTipoInvestimento;
    }
}
