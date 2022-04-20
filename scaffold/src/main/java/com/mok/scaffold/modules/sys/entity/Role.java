package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.entity.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;

@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Role.TABLE_NAME)
@Where(clause = " deleted = 0 ")
@Entity
public class Role extends BaseEntity {
  protected static final String TABLE_NAME = "sys_role";

  @Column(length = 50)
  @Length(max = 50, message = "{sys.role.max.length}")
  @NotBlank(message = "{sys.role.not_empty}")
  private String roleName;

  /** 禁用 启用 */
  private Boolean disabled;
}
