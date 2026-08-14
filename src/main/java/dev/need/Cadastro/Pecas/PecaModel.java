package dev.need.Cadastro.Pecas;

import dev.need.Cadastro.Entregas.EntregaModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table (name = "tb_cadastro")
public class PecaModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Aqui escolhe a estrategia da criação
    private Long id;

    private String codigo;
    private String descricao;
    private String quantidade;
    private String locacao;
    private List<EntregaModel> entregas;


    public PecaModel() {
    }

    public PecaModel(String codigo, String descricao, String locacao, String quantidade) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.locacao = locacao;
        this.quantidade = quantidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLocacao() {
        return locacao;
    }

    public void setLocacao(String locacao) {
        this.locacao = locacao;
    }

    public String getQuantidade() { return quantidade; }

    public void setQuantidade(String quantidade) { this.quantidade = quantidade; }
}



