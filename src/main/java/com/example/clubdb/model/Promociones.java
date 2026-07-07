package com.example.clubdb.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "promociones")
public class Promociones {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "promo_seq_gen")
    @SequenceGenerator(name = "promo_seq_gen", sequenceName = "prom_seq", allocationSize = 1)
    private Long id;

    @NotNull(message = "debe ingresar un titulo")
    private String titulo;

    @Column(columnDefinition = "CLOB")
    private String descripcion;

    @Column(columnDefinition = "CLOB")
    private String terminos;

    private Date fecha_expiracion;

    private Integer limite_personas;
}
