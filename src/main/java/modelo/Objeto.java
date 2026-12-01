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

    private int precio;

    protected Objeto(){}

    public Objeto(String nombre, TipoObjeto tipo, BigDecimal peso, String descripcion, int precio) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.peso = peso;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoObjeto getTipo() {
        return tipo;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public String toString(){
        return id +" | "+ nombre+" | "+tipo+" | "+precio +"monedas";
    }
}
