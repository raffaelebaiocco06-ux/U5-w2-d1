package raffaele.u5w2d1.entities;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString

public class Autore {
    private long id;
    private String nome;
    private String cognome;
    private String email;
    private LocalDate nascita;
    private String avatar;

    public Autore(long id, String avatar, LocalDate nascita, String email, String cognome, String nome) {
        this.id = id;
        this.avatar = avatar;
        this.nascita = nascita;
        this.email = email;
        this.cognome = cognome;
        this.nome = nome;
    }
}

