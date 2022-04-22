package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.entity.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = User.TABLE_NAME)
@Where(clause = " deleted = 0 ")
@Entity
public class User extends BaseEntity {
  protected static final String TABLE_NAME = "sys_user";

  @Column(length = 64)
  @Length(max = 50, message = "用户名称最长50字符")
  @NotEmpty(message = "用户名称不允许为空")
  private String userName;

  @Column(length = 64)
  @Length(max = 64, message = "密码最长64字符")
  @NotEmpty(message = "密码不允许为空")
  private String password;

  @Column(length = 20)
  private String salt;

  @Column(length = 20)
  @Length(max = 20, message = "昵称最长20字符")
  @NotEmpty(message = "昵称不允许为空")
  private String nickName;

  @Column(length = 20)
  @Length(max = 64, message = "手机号最长20字符")
  @NotEmpty(message = "手机不允许为空")
  private String phone;

  /** 性别：0 女， 1男 */
  @Column(length = 1)
  private Integer gender;

  /** 状态：0 禁用, 1正常 */
  @Column(length = 1, nullable = false)
  private Integer state = 1;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
      name = "sys_user_role",
      joinColumns = {@JoinColumn(name = "user_id")},
      inverseJoinColumns = {@JoinColumn(name = "role_id")})
  private List<Role> roles;
}
