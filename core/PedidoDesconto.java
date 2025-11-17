package core;

public class PedidoDesconto {
    private double percentualDescontoSolicitado;
    private String nomeFuncionarioSolicitante;
    private boolean aprovado;

    public PedidoDesconto(double percentualDescontoSolicitado, String nomeFuncionarioSolicitante) {
        this.percentualDescontoSolicitado = percentualDescontoSolicitado;
        this.nomeFuncionarioSolicitante = nomeFuncionarioSolicitante;
        this.aprovado = false; // Começa como não aprovado
    }

    // Getters
    public double getPercentualDescontoSolicitado() {
        return percentualDescontoSolicitado;
    }

    public String getNomeFuncionarioSolicitante() {
        return nomeFuncionarioSolicitante;
    }

    public boolean isAprovado() {
        return aprovado;
    }

    // Setter
    public void setAprovado(boolean aprovado) {
        this.aprovado = aprovado;
    }
}