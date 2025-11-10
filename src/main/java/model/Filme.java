package model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.Duration;
import java.time.LocalDate;

@Entity
public class Filme extends PanacheEntityBase {

    @Id
    public long idTmdb;

    @Lob
    public String titulo;

    public String sinopse;
    public Duration duracao;

}
