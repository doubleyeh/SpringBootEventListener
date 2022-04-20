package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.modules.sys.entity.Role;
import com.querydsl.core.types.Predicate;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RoleRepositoryTest {

  @Autowired private RoleRepository repository;

  @Test
  @Order(1)
  void testAdd() {
    Role role = new Role();
    role.setRoleName("Test");
    role.setDisabled(false);
    role.setDeleted(0);

    repository.save(role);

    Assertions.assertNotNull(role.getId());
  }

  @Test
  @Order(2)
  void testPage() {
    Role role = new Role();
    role.setRoleName("Test");
    Predicate predicate = null;

    Page<Role> page = repository.selectPage(predicate, PageRequest.of(0, 10));
    System.out.println(page.getContent().toString());
    Assertions.assertFalse(page.getContent().isEmpty());
  }

  @Test
  @Order(3)
  void testDeleteLogic() {
    Role role = repository.findAll().get(0);

    repository.deleteLogic(role.getId());

    Assertions.assertThrows(
        LazyInitializationException.class,
        () -> {
          Role r = repository.getById(role.getId());
          System.out.println(r);
        });
  }

  @Test
  @Order(100)
  void testDelete() {
    int res = repository.realDeleteAll();
    Assertions.assertTrue(res > 0);
  }
}
