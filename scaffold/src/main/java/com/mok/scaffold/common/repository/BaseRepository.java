package com.mok.scaffold.common.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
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
   * 软删除
   *
   * @param id ID
   * @param deleted 删除状态
   */
  @Modifying
  @Transactional
  void updateDeletedById(ID id, Integer deleted);

  /**
   * 根据ID软删除
   *
   * @param id 记录ID
   */
  default void deleteLogic(ID id) {
    updateDeletedById(id, 1);
  }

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
   * 真删除
   *
   * @param ids ID
   * @return
   */
  @Modifying
  @Transactional
  int realDelete(Iterable<ID> ids);

  /**
   * 真删除-删除全部
   *
   * @return
   */
  @Modifying
  @Transactional
  int realDeleteAll();

  /**
   * 公共分页查询
   *
   * @param predicate
   * @param pageable
   * @param orders
   * @return
   */
  Page<T> selectPage(
      Predicate predicate,
      org.springframework.data.domain.Pageable pageable,
      OrderSpecifier... orders);
}
