package com.mok.scaffold.modules.sys.repository;

import com.mok.scaffold.common.repository.BaseRepository;
import com.mok.scaffold.common.repository.DeletableRepository;
import com.mok.scaffold.modules.sys.entity.Role;
import com.mok.scaffold.modules.sys.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends BaseRepository<User, Long>, DeletableRepository<Role> {}
