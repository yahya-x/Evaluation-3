package ma.projet.beans;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "mariage")
@NamedNativeQuery(
    name = "Mariage.countEnfantsByFemmeBetweenDates",
    query = "SELECT COALESCE(SUM(m.nbrEnfant), 0) FROM mariage m " +
            "WHERE m.femme_id = :femmeId " +
            "AND m.dateDebut >= :dateDebut AND m.dateDebut <= :dateFin",
    resultClass = Long.class
)
public class Mariage implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "dateDebut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    
    @Column(name = "dateFin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    
    @Column(name = "nbrEnfant")
    private int nbrEnfant;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "homme_id")
    private Homme homme;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "femme_id")
    private Femme femme;

    public Mariage() {
    }

    public Mariage(Date dateDebut, Date dateFin, int nbrEnfant, Homme homme, Femme femme) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
        this.homme = homme;
        this.femme = femme;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public int getNbrEnfant() {
        return nbrEnfant;
    }

    public void setNbrEnfant(int nbrEnfant) {
        this.nbrEnfant = nbrEnfant;
    }

    public Homme getHomme() {
        return homme;
    }

    public void setHomme(Homme homme) {
        this.homme = homme;
    }

    public Femme getFemme() {
        return femme;
    }

    public void setFemme(Femme femme) {
        this.femme = femme;
    }
    
    public boolean isEnCours() {
        return dateFin == null;
    }
}

