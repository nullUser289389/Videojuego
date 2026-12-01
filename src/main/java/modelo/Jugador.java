package modelo;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "jugadores")
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(length = 20, nullable = false, unique = true)
    String nick;

    @Column(length = 100, nullable = false, unique = true)
    String email;

    @Column(nullable = false, updatable = false)
    LocalDate fechaRegistro;
    int monedas;

    @Transient
    boolean conectado;

    protected Jugador(){}

    public Jugador(String nick, String email, LocalDate fechaRegistro, int monedas) {
        this.nick = nick;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
        this.monedas = monedas;
    }

    @Override
    public String toString(){
        return id +" | "+ nick+" | "+email+" | "+fechaRegistro +" | "+ "conectado: "+conectado;
    }
}
