package integration.repository;

import annotation.IT;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import spring.database.entity.Role;
import spring.database.repository.UserRepository;
import spring.dto.PersonalInfo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@IT
@RequiredArgsConstructor
public class UserRepositoryTest {
    private final UserRepository userRepository;


    @Test
    void findAllByFirstnameContainingAndLastnameContainingTest() {
        var user = userRepository.findAllByFirstnameContainingAndLastnameContaining("a", "a");
        assertFalse(user.isEmpty());
        assertThat(user).hasSize(3);
    }

    @Test
    void updateRoleTest() {
        var entity1 = userRepository.findById(1L);
        assertEquals(Role.ADMIN, entity1.get().getRole());
        var result = userRepository.updateRole(Role.USER, 1L, 5L);
        assertEquals(2, result);
        var entity2 = userRepository.findById(1L);
        assertEquals(Role.USER, entity2.get().getRole());
    }

        @Test
    void checkProjections() {
//      var users = userRepository.findAllByCompanyId(1);
        var users = userRepository.findAllByCompanyId(1, PersonalInfo.class);
        assertThat(users).hasSize(2);
    }

//    @Test
//    void findFirst3ByCompanyIsNotNullOrderByIdDescTest(){
//        var users = userRepository.findFirst3ByCompanyIsNotNullOrderByIdDesc();
//        assertTrue(users.isEmpty());
//        assertThat(users).hasSize(3);
//        //user.ifPresent(u -> assertEquals("Kate", u.getFirstname()));
//    }

    @Test
    void findFirst3ByTest(){
        var users = userRepository.findFirst3By(Sort.by("firstname")
                                           .and(Sort.by("lastname")).descending());
        assertTrue(!users.isEmpty());
        assertThat(users).hasSize(3);
        //user.ifPresent(u -> assertEquals("Kate", u.getFirstname()));
    }


    @Test
    void checkPageable() {
        var pageable = PageRequest.of(1, 2, Sort.by("id"));
        var page = userRepository.findAllBy(pageable);
        page.forEach(u -> System.out.println(u.getId()));

        while (page.hasNext()) {
            page = userRepository.findAllBy(page.nextPageable());
            page.forEach(u -> System.out.println(u.getId()));
            System.out.println(page.getTotalPages());
        }

    }

}