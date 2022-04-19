package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.modules.sys.entity.Role;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RoleRepositoryTest {

    @Autowired
    private RoleRepository repository;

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
    void testDeleteLogic(){
        Role role = repository.findAll().get(0);

        repository.deleteLogic(role.getId());

        Role role1 = repository.getById(role.getId());
        Assertions.assertEquals(1, role1.getDeleted());
        System.out.println(role1.toString());
    }

    @Test
    @Order(100)
    void testDelete(){
        repository.deleteAll();
    }
}