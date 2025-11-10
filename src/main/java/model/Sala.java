package model;

import enums.TipoVideo;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import vo.Assento;

import java.util.Set;

@Entity
public class Sala extends PanacheEntityBase {

    @Id
    public long id;

    public TipoVideo tipoTela;
    public int numeroFileiras;
    public int numeroColunas;
    public Set<Assento> assentosPreferenciais;

}
