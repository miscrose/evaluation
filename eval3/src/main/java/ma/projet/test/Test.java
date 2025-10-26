package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;
import ma.projet.util.HibernateUtil;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.util.Arrays;

public class Test {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateUtil.class);

        FemmeService femmeService = context.getBean(FemmeService.class);
        HommeService hommeService = context.getBean(HommeService.class);
        MariageService mariageService = context.getBean(MariageService.class);


        Femme f1 = new Femme(); f1.setCin("F101"); f1.setNom("Lina"); f1.setPrenom("Mehdi"); f1.setDateNaissance(LocalDate.of(1967, 2, 15));
        Femme f2 = new Femme(); f2.setCin("F102"); f2.setNom("Nadia"); f2.setPrenom("Sami"); f2.setDateNaissance(LocalDate.of(1972, 8, 21));
        Femme f3 = new Femme(); f3.setCin("F103"); f3.setNom("Hana"); f3.setPrenom("Yassine"); f3.setDateNaissance(LocalDate.of(1982, 12, 7));
        Femme f4 = new Femme(); f4.setCin("F104"); f4.setNom("Meryem"); f4.setPrenom("Ilyas"); f4.setDateNaissance(LocalDate.of(1969, 5, 18));
        Femme f5 = new Femme(); f5.setCin("F105"); f5.setNom("Sofia"); f5.setPrenom("Rachid"); f5.setDateNaissance(LocalDate.of(1976, 11, 2));

        Arrays.asList(f1, f2, f3, f4, f5).forEach(femmeService::create);

        Homme h1 = new Homme(); h1.setNom("Tarek"); h1.setPrenom("Nabil");
        Homme h2 = new Homme(); h2.setNom("Youssef"); h2.setPrenom("Anas");
        Homme h3 = new Homme(); h3.setNom("Rami"); h3.setPrenom("Khalid");

        Arrays.asList(h1, h2, h3).forEach(hommeService::create);

        Mariage m1 = new Mariage(); m1.setHomme(h1); m1.setFemme(f1); m1.setDateDebut(LocalDate.of(1991,4,5)); m1.setNbrEnfant(3);
        Mariage m2 = new Mariage(); m2.setHomme(h1); m2.setFemme(f2); m2.setDateDebut(LocalDate.of(1996,6,7)); m2.setNbrEnfant(1);
        Mariage m3 = new Mariage(); m3.setHomme(h1); m3.setFemme(f3); m3.setDateDebut(LocalDate.of(2001,10,10)); m3.setNbrEnfant(2);
        Mariage m4 = new Mariage(); m4.setHomme(h1); m4.setFemme(f4); m4.setDateDebut(LocalDate.of(1990,1,15)); m4.setDateFin(LocalDate.of(1991,4,5)); m4.setNbrEnfant(0);

        Mariage m5 = new Mariage(); m5.setHomme(h2); m5.setFemme(f1); m5.setDateDebut(LocalDate.of(1993,3,12)); m5.setNbrEnfant(2);
        Mariage m6 = new Mariage(); m6.setHomme(h2); m6.setFemme(f2); m6.setDateDebut(LocalDate.of(1997,9,18)); m6.setNbrEnfant(3);
        Mariage m7 = new Mariage(); m7.setHomme(h2); m7.setFemme(f3); m7.setDateDebut(LocalDate.of(2002,2,25)); m7.setNbrEnfant(1);
        Mariage m8 = new Mariage(); m8.setHomme(h2); m8.setFemme(f4); m8.setDateDebut(LocalDate.of(2004,7,30)); m8.setNbrEnfant(2);

        Mariage m9 = new Mariage(); m9.setHomme(h3); m9.setFemme(f1); m9.setDateDebut(LocalDate.of(2011,8,9)); m9.setNbrEnfant(1);
        Mariage m10 = new Mariage(); m10.setHomme(h3); m10.setFemme(f2); m10.setDateDebut(LocalDate.of(2013,5,20)); m10.setNbrEnfant(0);

        Arrays.asList(m1,m2,m3,m4,m5,m6,m7,m8,m9,m10).forEach(mariageService::create);


        System.out.println("\n--- Liste des Femmes ---");
        femmeService.findAll().forEach(f -> System.out.printf("%-5s %-25s %-25s %-12s%n",
                f.getCin(), f.getNom(), f.getPrenom(), f.getDateNaissance()));


        Femme plusAgee = femmeService.findAll().stream()
                .min((fA, fB) -> fA.getDateNaissance().compareTo(fB.getDateNaissance()))
                .orElse(null);
        System.out.println("\nFemme la plus âgée : " + (plusAgee != null ? plusAgee.getCin() + " " + plusAgee.getNom() + " " + plusAgee.getPrenom() : "N/A"));


        System.out.println("\n--- Épouses de l'homme " + h1.getNom() + " ---");
        hommeService.afficherEpousesEntreDates(h1.getId(), LocalDate.of(1980,1,1), LocalDate.of(2025,12,31));


        System.out.println("\n--- Nombre d'enfants de " + f1.getNom() + " entre 1980 et 2020 ---");
        int nbEnfants = femmeService.nombreEnfantsEntreDates(f1.getId(), LocalDate.of(1980,1,1), LocalDate.of(2020,12,31));
        System.out.println("Nombre d'enfants : " + nbEnfants);


        System.out.println("\n--- Femmes mariées deux fois ou plus ---");
        femmeService.femmesMarieesAuMoinsDeuxFois().forEach(f -> System.out.printf("%-5s %-25s %-25s%n", f.getCin(), f.getNom(), f.getPrenom()));


        System.out.println("\n--- Hommes mariés à 4 femmes entre 1980 et 2025 ---");
        hommeService.afficherNombreHommesAvecQuatreFemmes(LocalDate.of(1980,1,1), LocalDate.of(2025,12,31));


        System.out.println("\n--- Mariages de l'homme " + h1.getNom() + " avec détails ---");
        mariageService.afficherMariagesAvecDetails(h1.getId());

        context.close();
    }
}
