package raffaele.u5w2d1.entities;

import lombok.*;


@Getter
@Setter
@ToString
public class Blog {
    private long id;
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;
    private int tempoLettura;

    public Blog(long id, String categoria, String titolo, String contenuto, int tempoLettura) {
        this.id = id;//vediamo eh
        this.categoria = categoria;
        this.titolo = titolo;
        this.cover = "https://picsum.photos/200/300";
        this.contenuto = contenuto;
        this.tempoLettura = tempoLettura;
    }
}
