package ma.projet.dao;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;
import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme> {

    @Override
    public boolean create(Femme o) {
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
    public boolean delete(Femme o) {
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
    public boolean update(Femme o) {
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
    public Femme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Femme.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Femme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("FROM Femme", Femme.class).list();
        } finally {
            session.close();
        }
    }

    /**
     * Requête native nommée retournant le nombre d'enfants d'une femme entre deux dates
     */
    @SuppressWarnings("unchecked")
    public int getNombreEnfantsEntreDates(int femmeId, Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Long> query = (Query<Long>) session.getNamedQuery("Mariage.countEnfantsByFemmeBetweenDates");
            query.setParameter("femmeId", femmeId);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            Long result = query.uniqueResult();
            return result != null ? result.intValue() : 0;
        } finally {
            session.close();
        }
    }

    /**
     * Requête nommée retournant les femmes mariées au moins deux fois
     */
    public List<Femme> getFemmesMarieesAuMoinsDeuxFois() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Femme> query = session.createNamedQuery("Femme.findMarriedTwiceOrMore", Femme.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    /**
     * Utilisant l'API Criteria pour afficher le nombre d'hommes mariés à quatre femmes entre deux dates
     */
    public long getNombreHommesMariesQuatreFemmesEntreDates(Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            
            // Requête principale pour compter les hommes
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<Homme> homme = query.from(Homme.class);
            
            // Sous-requête pour compter les femmes distinctes par homme
            Subquery<Long> countSubQuery = query.subquery(Long.class);
            Root<Mariage> mariage = countSubQuery.from(Mariage.class);
            countSubQuery.select(cb.countDistinct(mariage.get("femme")))
                        .where(
                            cb.equal(mariage.get("homme").get("id"), homme.get("id")),
                            cb.greaterThanOrEqualTo(mariage.get("dateDebut"), dateDebut),
                            cb.lessThanOrEqualTo(mariage.get("dateDebut"), dateFin)
                        );
            
            query.select(cb.count(homme))
                 .where(cb.equal(countSubQuery, 4L));
            
            Query<Long> hibernateQuery = session.createQuery(query);
            Long result = hibernateQuery.uniqueResult();
            return result != null ? result : 0L;
        } finally {
            session.close();
        }
    }

    /**
     * Retourne la femme la plus âgée
     */
    public Femme getFemmeLaPlusAgee() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Femme> query = session.createQuery(
                "FROM Femme f ORDER BY f.dateNaissance ASC",
                Femme.class
            );
            query.setMaxResults(1);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }
}

