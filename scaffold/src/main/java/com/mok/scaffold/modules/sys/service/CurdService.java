package com.mok.scaffold.modules.sys.service;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface CurdService<T, ID> {

  /**
   * 新增
   *
   * @param entity
   * @return
   */
  T add(T entity);

  /**
   * 软删除
   *
   * @param entity
   */
  void delete(T entity);

  /**
   * 批量软删除
   *
   * @param ids
   */
  void deleteByIds(Iterable<ID> ids);

  /**
   * 真删除
   *
   * @param entity
   * @return
   */
  int realDelete(T entity);

  /**
   * 批量-真删除
   *
   * @param ids
   * @return
   */
  int realDelete(Iterable<ID> ids);

  /**
   * 真删除-删除全部
   *
   * @return
   */
  int realDeleteAll();

  /**
   * 修改记录信息
   *
   * @param record 要修改的对象
   * @return 返回修改的记录
   */
  T update(T record);

  /**
   * 添加或修改记录
   *
   * @param record 要添加或修改的对象
   * @return 返回添加或修改的记录
   */
  T saveOrUpdate(T record);

  /**
   * 根据主键查询
   *
   * @param id 主键
   * @return 查询结果,无结果时返回{@code null}
   */
  Optional<T> get(ID id);

  /**
   * 根据多个主键查询
   *
   * @param ids 主键集合
   * @return 查询结果,如果无结果返回空集合
   */
  List<T> query(Iterable<ID> ids);

  /**
   * 查询所有结果
   *
   * @return 所有结果,如果无结果则返回空集合
   */
  List<T> queryAll();

  Page<T> searchPage(
      Predicate predicate,
      org.springframework.data.domain.Pageable pageable,
      OrderSpecifier... orders);
}
