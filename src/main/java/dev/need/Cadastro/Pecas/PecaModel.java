package dev.need.Cadastro.Pecas;

import dev.need.Cadastro.Entregas.EntregaModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table (name = "tb_cadastro")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PecaModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Aqui escolhe a estrategia da criação
    private Long id;

    @Column (unique = true)
    private String codigo;
    private String descricao;
    private String quantidade;
    private String locacao;
    private List<EntregaModel> entregas;

}



