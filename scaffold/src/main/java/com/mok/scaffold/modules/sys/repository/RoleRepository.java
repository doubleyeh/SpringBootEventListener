package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.BaseRepository;
import com.mok.scaffold.common.DeletableRepository;
import com.mok.scaffold.modules.sys.entity.Role;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends BaseRepository<Role, Long>, DeletableRepository<Role> {
}
