package dev.need.Cadastro.Entregas;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "tb_entrega")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EntregaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private int os_nf;
    private String finalidade;
    private String status;
    private String responsavel;


}
