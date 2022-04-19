package com.mok.scaffold.modules.sys.entity;

import com.mok.scaffold.common.BaseEntity;
import lombok.*;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;

@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = Role.TABLE_NAME)
@Where(clause = " deleted = 0 ")
@Entity
public class Role extends BaseEntity {
    protected static final String TABLE_NAME = "sys_role";

    @Column(length = 50)
    @Length(max = 50, message = "角色名称最长50字符")
    @NotEmpty(message = "角色名称不允许为空")
    private String roleName;

    /**
     * 禁用 启用
     */
    private Boolean disabled;
}
