package com.mok.scaffold.modules.sys.api;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.service.RoleService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping(value = Constant.API_PREFIX + "role")
public class RoleApi {

  private final RoleService roleService;

  @PostMapping()
  public ResponseEntity<Role> add(@RequestBody @Validated Role role) {
    return ResponseEntity.ok(roleService.add(role));
  }
}
