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
    public ResponseEntity<Object> register(@Validated User user){
        user.setId(System.currentTimeMillis()+"");
        System.out.println("UserApi->register执行完成");
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public List<User2> getList() {
        Specification<User2> specification=new Specification<User2>() {
            @Override
            public Predicate toPredicate(Root<User2> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> listAnd=new ArrayList<>(); //组装and语句
                listAnd.add(criteriaBuilder.equal(root.get("age"), 24)); //年龄

                Predicate predicateAnd = criteriaBuilder.and(listAnd.toArray(new Predicate[listAnd.size()])); //AND查询加入查询条件
                List<Predicate> listOr = new ArrayList<>();///组装or语句

                //爱好多选 用OR链接
                listOr.add(criteriaBuilder.equal(root.get("name"), "Mok"));
                listOr.add(criteriaBuilder.equal(root.get("name"), "Billie"));

                Predicate predicateOR = criteriaBuilder.or(listOr.toArray(new Predicate[listOr.size()])); //OR查询加入查询条件
                return criteriaQuery.where(predicateAnd,predicateOR).getRestriction();
            }
        };

        List<User2> list = userRepository.findAll(specification);

        return list;
    }
}
