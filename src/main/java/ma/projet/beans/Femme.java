package ma.projet.beans;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "femme")
@PrimaryKeyJoinColumn(name = "id")
@NamedQuery(name = "Femme.findMarriedTwiceOrMore", 
            query = "SELECT f FROM Femme f WHERE SIZE(f.mariages) >= 2")
public class Femme extends Personne {
    
    @OneToMany(mappedBy = "femme", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Mariage> mariages;

    public Femme() {
        super();
    }

    public Femme(String nom, String prenom, String telephone, String adresse, java.util.Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }
}

