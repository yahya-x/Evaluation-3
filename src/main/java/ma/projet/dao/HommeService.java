package ma.projet.dao;

import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class HommeService implements IDao<Homme> {

    @Override
    public boolean create(Homme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Homme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Homme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Homme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Homme.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Homme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("FROM Homme", Homme.class).list();
        } finally {
            session.close();
        }
    }

    /**
     * Afficher les épouses d'un homme entre deux dates
     */
    public List<Mariage> getEpousesBetweenDates(int hommeId, Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery(
                "SELECT m FROM Mariage m WHERE m.homme.id = :hommeId " +
                "AND m.dateDebut >= :dateDebut AND m.dateDebut <= :dateFin",
                Mariage.class
            )
            .setParameter("hommeId", hommeId)
            .setParameter("dateDebut", dateDebut)
            .setParameter("dateFin", dateFin)
            .list();
        } finally {
            session.close();
        }
    }

    /**
     * Afficher les mariages d'un homme avec tous les détails
     */
    public void afficherMariagesAvecDetails(int hommeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // Charger l'homme avec ses mariages et leurs femmes en une seule requête
            Homme homme = session.createQuery(
                "SELECT h FROM Homme h LEFT JOIN FETCH h.mariages m LEFT JOIN FETCH m.femme WHERE h.id = :hommeId",
                Homme.class
            )
            .setParameter("hommeId", hommeId)
            .uniqueResult();
            
            if (homme == null) {
                System.out.println("Homme non trouvé avec l'ID: " + hommeId);
                return;
            }

            List<Mariage> mariages = homme.getMariages();
            
            if (mariages == null || mariages.isEmpty()) {
                System.out.println("\nNom : " + homme.getNom() + " " + homme.getPrenom());
                System.out.println("Aucun mariage trouvé.");
                return;
            }

            System.out.println("\nNom : " + homme.getNom() + " " + homme.getPrenom());
            System.out.println("\nMariages En Cours :");

            int countEnCours = 1;
            int countEchoues = 1;

            // Afficher les mariages en cours
            for (Mariage m : mariages) {
                if (m.isEnCours()) {
                    System.out.println(countEnCours + ". Femme : " + m.getFemme().getNom() + " " + 
                                     m.getFemme().getPrenom() + 
                                     "   Date Début : " + formatDate(m.getDateDebut()) + 
                                     "    Nbr Enfants : " + m.getNbrEnfant());
                    countEnCours++;
                }
            }

            System.out.println("\nMariages échoués :");

            // Afficher les mariages échoués
            for (Mariage m : mariages) {
                if (!m.isEnCours()) {
                    System.out.println(countEchoues + ". Femme : " + m.getFemme().getNom() + " " + 
                                     m.getFemme().getPrenom() + 
                                     "   Date Début : " + formatDate(m.getDateDebut()) + 
                                     "    Date Fin : " + formatDate(m.getDateFin()) + 
                                     "    Nbr Enfants : " + m.getNbrEnfant());
                    countEchoues++;
                }
            }
        } finally {
            session.close();
        }
    }

    private String formatDate(Date date) {
        if (date == null) return "";
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(date);
    }
}

