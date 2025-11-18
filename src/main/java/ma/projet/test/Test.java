package ma.projet.test;

import ma.projet.beans.*;
import ma.projet.dao.*;

import java.text.SimpleDateFormat;
import java.util.List;

public class Test {
    
    public static void main(String[] args) {
        try {
            // Initialisation des services
            HommeService hommeService = new HommeService();
            FemmeService femmeService = new FemmeService();
            MariageService mariageService = new MariageService();
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            
            System.out.println("=== Création des données de test ===\n");
            
            // Créer 10 femmes
            Femme f1 = new Femme("SAFI", "SALIMA", "0612345678", "Rabat", sdf.parse("15/05/1970"));
            Femme f2 = new Femme("RAMI", "AMAL", "0612345679", "Casablanca", sdf.parse("20/06/1975"));
            Femme f3 = new Femme("ALAOUI", "WAFA", "0612345680", "Fès", sdf.parse("10/07/1980"));
            Femme f4 = new Femme("ALAMI", "KARIMA", "0612345681", "Marrakech", sdf.parse("25/08/1965"));
            Femme f5 = new Femme("BENALI", "FATIMA", "0612345682", "Tanger", sdf.parse("30/09/1972"));
            Femme f6 = new Femme("CHERIF", "NADIA", "0612345683", "Agadir", sdf.parse("05/10/1978"));
            Femme f7 = new Femme("DRISSI", "HIND", "0612345684", "Meknès", sdf.parse("12/11/1982"));
            Femme f8 = new Femme("ELAMI", "YASMIN", "0612345685", "Oujda", sdf.parse("18/12/1976"));
            Femme f9 = new Femme("FADIL", "SOUAD", "0612345686", "Tétouan", sdf.parse("22/01/1985"));
            Femme f10 = new Femme("GHAZI", "LEILA", "0612345687", "Salé", sdf.parse("28/02/1973"));
            
            femmeService.create(f1);
            femmeService.create(f2);
            femmeService.create(f3);
            femmeService.create(f4);
            femmeService.create(f5);
            femmeService.create(f6);
            femmeService.create(f7);
            femmeService.create(f8);
            femmeService.create(f9);
            femmeService.create(f10);
            
            System.out.println("10 femmes créées avec succès.");
            
            // Créer 5 hommes
            Homme h1 = new Homme("SAFI", "SAID", "0623456789", "Rabat", sdf.parse("10/01/1965"));
            Homme h2 = new Homme("BENANI", "AHMED", "0623456790", "Casablanca", sdf.parse("15/02/1970"));
            Homme h3 = new Homme("ALAOUI", "MOHAMED", "0623456791", "Fès", sdf.parse("20/03/1968"));
            Homme h4 = new Homme("ELAMI", "HASSAN", "0623456792", "Marrakech", sdf.parse("25/04/1972"));
            Homme h5 = new Homme("FADIL", "YOUSSEF", "0623456793", "Tanger", sdf.parse("30/05/1975"));
            
            hommeService.create(h1);
            hommeService.create(h2);
            hommeService.create(h3);
            hommeService.create(h4);
            hommeService.create(h5);
            
            System.out.println("5 hommes créés avec succès.\n");
            
            // Recharger les entités depuis la base de données pour éviter les problèmes de détachement
            h1 = hommeService.findById(h1.getId());
            h2 = hommeService.findById(h2.getId());
            h3 = hommeService.findById(h3.getId());
            h4 = hommeService.findById(h4.getId());
            f1 = femmeService.findById(f1.getId());
            f2 = femmeService.findById(f2.getId());
            f3 = femmeService.findById(f3.getId());
            f4 = femmeService.findById(f4.getId());
            f5 = femmeService.findById(f5.getId());
            f6 = femmeService.findById(f6.getId());
            f7 = femmeService.findById(f7.getId());
            f8 = femmeService.findById(f8.getId());
            
            // Créer des mariages
            // Homme 1 (SAFI SAID) - 4 mariages
            Mariage m1 = new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4); // Échoué
            Mariage m2 = new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1); // En cours
            Mariage m3 = new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2); // En cours
            Mariage m4 = new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3); // En cours
            
            mariageService.create(m1);
            mariageService.create(m2);
            mariageService.create(m3);
            mariageService.create(m4);
            
            // Homme 2 - 2 mariages (pour tester femmes mariées 2 fois ou plus)
            Mariage m5 = new Mariage(sdf.parse("01/01/1995"), null, 2, h2, f5);
            Mariage m6 = new Mariage(sdf.parse("01/01/2000"), null, 1, h2, f6);
            mariageService.create(m5);
            mariageService.create(m6);
            
            // Homme 3 - 2 mariages
            Mariage m7 = new Mariage(sdf.parse("01/01/1998"), null, 3, h3, f7);
            Mariage m8 = new Mariage(sdf.parse("01/01/2005"), null, 2, h3, f8);
            mariageService.create(m7);
            mariageService.create(m8);
            
            // Homme 4 - 4 mariages entre 1990 et 2010
            Mariage m9 = new Mariage(sdf.parse("01/01/1992"), null, 2, h4, f4);
            Mariage m10 = new Mariage(sdf.parse("01/01/1996"), null, 1, h4, f5);
            Mariage m11 = new Mariage(sdf.parse("01/01/2000"), null, 3, h4, f6);
            Mariage m12 = new Mariage(sdf.parse("01/01/2008"), null, 2, h4, f7);
            mariageService.create(m9);
            mariageService.create(m10);
            mariageService.create(m11);
            mariageService.create(m12);
            
            // Femme 5 mariée 2 fois (avec h2 et h4)
            // Femme 6 mariée 2 fois (avec h2 et h4)
            
            System.out.println("=== Tests ===\n");
            
            // 1. Afficher la liste des femmes
            System.out.println("1. Liste des femmes :");
            List<Femme> femmes = femmeService.findAll();
            for (int i = 0; i < femmes.size(); i++) {
                Femme f = femmes.get(i);
                System.out.println((i + 1) + ". " + f.getPrenom() + " " + f.getNom() + 
                                 " - Date de naissance: " + sdf.format(f.getDateNaissance()));
            }
            System.out.println();
            
            // 2. Afficher la femme la plus âgée
            System.out.println("2. Femme la plus âgée :");
            Femme plusAgee = femmeService.getFemmeLaPlusAgee();
            if (plusAgee != null) {
                System.out.println(plusAgee.getPrenom() + " " + plusAgee.getNom() + 
                                 " - Date de naissance: " + sdf.format(plusAgee.getDateNaissance()));
            }
            System.out.println();
            
            // 3. Afficher les épouses d'un homme donné
            System.out.println("3. Épouses de l'homme SAID SAFI (ID: " + h1.getId() + ") :");
            List<ma.projet.beans.Mariage> epouses = hommeService.getEpousesBetweenDates(
                h1.getId(), 
                sdf.parse("01/01/1990"), 
                sdf.parse("31/12/2000")
            );
            for (ma.projet.beans.Mariage m : epouses) {
                System.out.println("- " + m.getFemme().getPrenom() + " " + m.getFemme().getNom() + 
                                 " (Mariage le " + sdf.format(m.getDateDebut()) + ")");
            }
            System.out.println();
            
            // 4. Afficher le nombre d'enfants d'une femme entre deux dates
            System.out.println("4. Nombre d'enfants de la femme SALIMA SAFI (ID: " + f1.getId() + 
                             ") entre 1990 et 2000 :");
            int nbrEnfants = femmeService.getNombreEnfantsEntreDates(
                f1.getId(), 
                sdf.parse("01/01/1990"), 
                sdf.parse("31/12/2000")
            );
            System.out.println("Nombre d'enfants: " + nbrEnfants);
            System.out.println();
            
            // 5. Afficher les femmes mariées deux fois ou plus
            System.out.println("5. Femmes mariées deux fois ou plus :");
            List<Femme> femmesMariesMultiple = femmeService.getFemmesMarieesAuMoinsDeuxFois();
            for (Femme f : femmesMariesMultiple) {
                System.out.println("- " + f.getPrenom() + " " + f.getNom());
            }
            System.out.println();
            
            // 6. Afficher les hommes mariés à quatre femmes entre deux dates
            System.out.println("6. Nombre d'hommes mariés à 4 femmes entre 1990 et 2010 :");
            long nombreHommes = femmeService.getNombreHommesMariesQuatreFemmesEntreDates(
                sdf.parse("01/01/1990"), 
                sdf.parse("31/12/2010")
            );
            System.out.println("Nombre d'hommes: " + nombreHommes);
            System.out.println();
            
            // 7. Afficher les mariages d'un homme avec tous les détails
            System.out.println("7. Mariages de l'homme SAID SAFI avec tous les détails :");
            hommeService.afficherMariagesAvecDetails(h1.getId());
            System.out.println();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Fermer Hibernate
            ma.projet.util.HibernateUtil.shutdown();
        }
    }
}

