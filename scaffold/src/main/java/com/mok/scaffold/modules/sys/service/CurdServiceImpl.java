package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.entity.BaseEntity;
import com.mok.scaffold.common.repository.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;
import java.util.List;

public abstract class CurdServiceImpl<T, ID extends Serializable, R extends BaseRepository<T, ID>>
    implements CurdService<T, ID> {

  @Autowired private R repository;

  /**
   * 新增
   *
   * @param entity
   * @return
   */
  @Override
  public T add(T entity) {
    return repository.save(entity);
  }

  /**
   * 软删除
   *
   * @param entity
   */
  @Override
  public void delete(T entity) {
    repository.deleteLogic((ID) ((BaseEntity) entity).getId());
  }

  /**
   * 批量软删除
   *
   * @param ids
   */
  @Override
  public void deleteByIds(Iterable<ID> ids) {
    for (ID id : ids) {
      repository.deleteLogic(id);
    }
  }

  /**
   * 真删除
   *
   * @param entity
   * @return
   */
  @Override
  public int realDelete(T entity) {
    return repository.realDelete((ID) ((BaseEntity) entity).getId());
  }

  /**
   * 批量-真删除
   *
   * @param ids
   * @return
   */
  @Override
  public int realDelete(Iterable<ID> ids) {
    return repository.realDelete(ids);
  }

  /**
   * 真删除-删除全部
   *
   * @return
   */
  @Override
  public int realDeleteAll() {
    return repository.realDeleteAll();
  }

  /**
   * 修改记录信息
   *
   * @param record 要修改的对象
   * @return 返回修改的记录
   */
  @Override
  public T update(T record) {
    return repository.save(record);
  }

  /**
   * 添加或修改记录
   *
   * @param record 要添加或修改的对象
   * @return 返回添加或修改的记录
   */
  @Override
  public T saveOrUpdate(T record) {
    return repository.save(record);
  }

  /**
   * 根据主键查询
   *
   * @param id 主键
   * @return 查询结果, 无结果时返回{@code null}
   */
  @Override
  public T get(ID id) {
    return repository.getById(id);
  }

  /**
   * 根据多个主键查询
   *
   * @param ids 主键集合
   * @return 查询结果, 如果无结果返回空集合
   */
  @Override
  public List<T> query(Iterable<ID> ids) {
    return repository.findAllById(ids);
  }

  /**
   * 查询所有结果
   *
   * @return 所有结果, 如果无结果则返回空集合
   */
  @Override
  public List<T> queryAll() {
    return repository.findAll();
  }
}
