package integration.repository;


import annotation.IT;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Transient;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.test.annotation.Commit;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import spring.database.entity.Company;
import spring.database.repository.CompanyRepository;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@IT
@RequiredArgsConstructor
@Rollback // used for testing for the changes to be rolled back after every test, so that we don't change the db
//@Commit // the opposite to @Rollback, all the test will run on the db
public class CompanyRepositoryTest {

    private static final Integer APPLE_ID = 5;
    private final EntityManager entityManager;
    private final CompanyRepository companyRepository;


    @Test
    @Transactional(isolation = Isolation.SERIALIZABLE, // overwrites the @Transactional over class, so that the isolation level would be serializable only for this test
                   propagation = Propagation.REQUIRED) // What to do in case when one transactional method calls another transactional method.
                                                       // Use the transaction from the first method (.REQUIRED) or create a new one (.REQUIRED_NEW)?
    void findById(){
        var company = entityManager.find(Company.class, 1);

        assertNotNull(company);
        assertThat(company.getLocales()).hasSize(2);
    }

    @Test
    void save() {
        var company = Company.builder()
                .name("Apple1")
                .locales(Map.of(
                        "ru", "Apple описание",
                        "en", "Apple description"
                ))
                .build();
        entityManager.persist(company);
        assertNotNull(company.getId());
    }


//    @Test
//    void checkFindByQueries() {
//        companyRepository.findByName("Google");
////        var companies = companyRepository.findAllByNameContainingIgnoreCase("a");
////        assertThat(companies).hasSize(3);
//
//    }
//
//    @Test
//    void delete() {
//        var maybeCompany = companyRepository.findById(APPLE_ID);
//        assertTrue(maybeCompany.isPresent());
//        maybeCompany.ifPresent(companyRepository::delete);
//        entityManager.flush();
//        assertTrue(companyRepository.findById(APPLE_ID).isEmpty());
//    }
//
//
//    @Test
//    void findById() {
//        var company = entityManager.find(Company.class, 1);
//        assertNotNull(company);
//        assertThat(company.getLocales()).hasSize(2);
//    }
}