package com.example.demo.api;

import com.example.demo.entity.User;
import com.example.demo.entity.User2;
import com.example.demo.event.LogAnnotation;
import com.example.demo.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping(value = "user")
public class UserApi {


    private final UserRepository userRepository;

    @LogAnnotation
    @PostMapping(value = "/register")
    public ResponseEntity<Object> register(@Validated User user) {
        user.setId(System.currentTimeMillis() + "");
        System.out.println("UserApi->register执行完成");
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public List<User2> getList() {
        Specification<User2> specification = new Specification<User2>() {
            @Override
            public Predicate toPredicate(Root<User2> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                //封装and语句
                List<Predicate> listAnd = new ArrayList<>();
                //这里是hql，所以root.get(),方法里面必须是对应的实体属性
                listAnd.add(criteriaBuilder.equal(root.get("age").as(Integer.class), 24));
                Predicate[] array_and = new Predicate[listAnd.size()];
                Predicate Pre_And = criteriaBuilder.and(listAnd.toArray(array_and));

                //封装or语句
                List<Predicate> listOr = new ArrayList<>();
                Predicate orAnd = criteriaBuilder.and(criteriaBuilder.equal(root.get("name").as(String.class), "Mok"),
                        criteriaBuilder.equal(root.get("id").as(Integer.class), 6));
                listOr.add(orAnd);
                listOr.add(criteriaBuilder.equal(root.get("name").as(String.class), "Billie"));
                Predicate[] arrayOr = new Predicate[listOr.size()];
                Predicate Pre_Or = criteriaBuilder.or(listOr.toArray(arrayOr));
                return criteriaQuery.where(Pre_And, Pre_Or).getRestriction();
            }
        };

        List<User2> list = userRepository.findAll(specification);

        return list;
    }
}
