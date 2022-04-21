package com.mok.scaffold.modules.sys.api;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.entity.ResultInfo;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.RoleService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping(value = Constant.API_PREFIX + "role")
public class RoleApi {

  private final RoleService roleService;

  @PostMapping
  public ResultInfo add(@RequestBody @Validated Role role) {
    return ResultInfo.ok(roleService.add(role));
  }

  @GetMapping
  public ResultInfo search(
      @QuerydslPredicate(root = Role.class) Predicate predicate, final Pageable pageable) {
    if (predicate == null) predicate = new BooleanBuilder();
    Page<Role> page = roleService.searchPage(predicate, pageable);
    return ResultInfo.ok(page);
  }

  @GetMapping("/{id}")
  public ResultInfo detail(@PathVariable Long id) {
    Optional<Role> role = roleService.get(id);
    return role.map(ResultInfo::ok).orElseGet(() -> ResultInfo.fail("未找到记录"));
  }

  @PutMapping
  public ResultInfo update(@RequestBody @Validated Role role) {
    return ResultInfo.ok(roleService.update(role));
  }

  @DeleteMapping("/{id}")
  public ResultInfo delete(@PathVariable Long id) {
    return ResultInfo.ok(roleService.deleteById(id));
  }
}
