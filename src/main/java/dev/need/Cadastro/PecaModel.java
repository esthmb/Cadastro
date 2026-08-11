package dev.need.Cadastro;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PecaModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Aqui escolhe a estrategia da criação

    private Long id;
    private String codigo;
    private String descricao;
    private String locacao;

    Long id;
    String codigo;
    String descricao;
    String locacao;


    public PecaModel() {
    }

    public PecaModel(String codigo, String descricao, String locacao) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.locacao = locacao;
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
}

