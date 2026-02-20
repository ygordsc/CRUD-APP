package org.infnet.crudapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "funcionario")
@NoArgsConstructor
@AllArgsConstructor
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cargo;
    private Double salario;
}
