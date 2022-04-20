package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.modules.sys.entity.Role;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class RoleServiceTest {

  @Autowired private RoleService roleService;

  @Test
  @Order(1)
  void testAdd() {
    Role role = new Role();
    role.setRoleName("Test");
    role.setDisabled(false);
    role.setDeleted(0);

    roleService.add(role);

    Assertions.assertNotNull(role.getId());
  }

  @Test
  @Order(2)
  void testDeleteLogic() {
    Role role = roleService.queryAll().get(0);

    roleService.delete(role);

    Assertions.assertThrows(
        LazyInitializationException.class,
        () -> {
          Optional<Role> r = roleService.get(role.getId());
          System.out.println(r.get());
        });
  }

  @Test
  @Order(100)
  void testDelete() {
    int res = roleService.realDeleteAll();
    Assertions.assertTrue(res > 0);
  }
}
