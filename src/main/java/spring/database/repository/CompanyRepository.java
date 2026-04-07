package spring.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import spring.database.entity.Company;

import java.util.List;
import java.util.Optional;


public interface CompanyRepository extends JpaRepository<Company, Integer> { // Entity and Id-datatype

    //PartTreeJpaQuery: Spring writes the method-body itself according to the given method-name
                      //interface RepositoryQuery -> PartTreeJpaQuery -> PartTree
                      // how to write the method-names: https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
    List<Company> findAllByNameContainingIgnoreCase(String fragment);
    @Query("select c from Company c " +
            "join fetch c.locales cl " +
            "where c.name = :name")
    Optional<Company> findByName(String name);

}
