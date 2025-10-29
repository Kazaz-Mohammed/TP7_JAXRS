package ma.ws.jaxrs.repositories;

import ma.ws.jaxrs.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;


public interface CompteRepository extends JpaRepository<Compte, Long>{

    // Recherche d'un compte par son identifiant
    Compte findById(long id);

    // Requête personnalisée pour compter les comptes par type
    @Query("SELECT c.type, COUNT(c) FROM Compte c GROUP BY c.type")
    Collection<Object[]> findNbrCompteByType();

    // Requête personnalisée pour calculer la somme des soldes par type
    @Query("SELECT c.type, SUM(c.solde) FROM Compte c GROUP BY c.type")
    Collection<Object[]> findSommeSoldeByType();

    // Requête personnalisée pour compter les comptes par année de création
    @Query("SELECT YEAR(c.dateCreation), COUNT(c) FROM Compte c GROUP BY YEAR(c.dateCreation)")
    Collection<Object[]> findNbrCompteByYear();

}
