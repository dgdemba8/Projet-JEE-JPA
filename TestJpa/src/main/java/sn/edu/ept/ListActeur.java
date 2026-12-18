package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.edu.ept.entities.Actor;

import java.util.List;


public class ListActeur {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestPU");
        EntityManager em = emf.createEntityManager();

        // on recupere tous les acteurs
        List<Actor> liste = em.createQuery("SELECT a FROM Actor a ORDER BY a.id", Actor.class)
                .getResultList();


        System.out.println("Liste des acteurs :");
        for (Actor a : liste) {
            System.out.println(a.getId() + " - " + a.getFirstName() + " " + a.getLastName());
        }
        System.out.println("Total : " + liste.size() + " acteurs");

        em.close();
        emf.close();
    }
}
