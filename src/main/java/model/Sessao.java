package model;

import enums.TipoAudio;
import enums.TipoVideo;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Sessao extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;

    public LocalDateTime horario;
    public Filme filme;
    public Sala sala;
    public TipoVideo tipoVideo;
    public TipoAudio tipoAudio;
    public BigDecimal precoInteira;

}
