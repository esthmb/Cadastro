package dev.need.Cadastro.Entregas;

import jakarta.persistence.*;

@Entity
@Table (name = "tb_entrega")
public class EntregaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private int os_nf;
    private String finalidade;
    private String status;
    private String responsavel;

    public EntregaModel() {
    }

    public EntregaModel(int os_nf, String finalidade, String status, String responsavel) {
        this.os_nf = os_nf;
        this.finalidade = finalidade;
        this.status = status;
        this.responsavel = responsavel;
    }

    public int getOs_nf() {
        return os_nf;
    }

    public void setOs_nf(int os_nf) {
        this.os_nf = os_nf;
    }

    public String getFinalidade() {
        return finalidade;
    }

    public void setFinalidade(String finalidade) {
        this.finalidade = finalidade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
}
