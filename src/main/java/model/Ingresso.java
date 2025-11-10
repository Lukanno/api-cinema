package model;

import enums.TipoIngresso;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import vo.Assento;

import java.time.LocalDate;

@Entity
public class Ingresso extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;

    public Cliente cliente;
    public Sessao sessao;
    public Assento assento;
    public TipoIngresso tipoIngresso;
    boolean foiUtilizado = false;

}
