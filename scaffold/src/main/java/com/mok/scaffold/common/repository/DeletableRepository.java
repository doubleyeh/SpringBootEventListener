package com.mok.scaffold.common.repository;

import com.mok.scaffold.common.entity.BaseEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;

@NoRepositoryBean
public interface DeletableRepository<T extends BaseEntity> {

  /**
   * 软删除
   *
   * @param id ID
   * @param deleted 删除状态
   */
  @Modifying
  @Transactional
  @Query("UPDATE #{#entityName} t SET t.deleted = ?2 WHERE t.id = ?1 ")
  void updateDeletedById(Serializable id, Integer deleted);

  /**
   * 根据ID软删除
   *
   * @param id 记录ID
   */
  default void deleteLogic(Serializable id) {
    updateDeletedById(id, 1);
  }
}
