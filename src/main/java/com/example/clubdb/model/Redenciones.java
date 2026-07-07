package com.example.clubdb.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "redenciones")

public class Redenciones {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "red_seq_gen")
    @SequenceGenerator(name = "red_seq_gen", sequenceName = "red_seq", allocationSize = 1)
    private Long id;

    private String code;

    private Integer redimido;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "id_promocion")
    private Promociones promociones;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuarios usuarios;
}