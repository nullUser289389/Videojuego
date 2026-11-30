package modelo;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "objetos")
public class Objeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 60, nullable = false, unique = true)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column( length = 10, nullable = false)
    private TipoObjeto tipo;


    @Column(precision = 5, scale = 2)
    private BigDecimal peso;


    @Column(columnDefinition = "LONGTEXT")
    private String descripcion;

}
