package com.mok.scaffold.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;

@NoRepositoryBean
public interface BaseRepository<T, ID extends Serializable>
    extends JpaRepository<T, ID>, PagingAndSortingRepository<T, ID>, JpaSpecificationExecutor<T> {

  boolean support(String modelType);

  /**
   * 真删除
   *
   * @param id ID
   * @return
   */
  @Modifying
  @Transactional
  int realDelete(ID id);

  /**
   * 真删除-删除全部
   *
   * @return
   */
  @Modifying
  @Transactional
  int realDeleteAll();
}
