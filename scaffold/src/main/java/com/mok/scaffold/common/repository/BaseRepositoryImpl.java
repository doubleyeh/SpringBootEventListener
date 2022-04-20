package com.mok.scaffold.common.repository;

import com.mok.scaffold.common.entity.BaseEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.io.Serializable;

public class BaseRepositoryImpl<T, ID extends Serializable> extends SimpleJpaRepository<T, ID>
    implements BaseRepository<T, ID> {

  private final Class<T> domainClass;
  private final EntityManager em;

  public BaseRepositoryImpl(Class<T> domainClass, EntityManager entityManager) {
    super(domainClass, entityManager);
    this.domainClass = domainClass;
    this.em = entityManager;
  }

  @Override
  public boolean support(String modelType) {
    return domainClass.getName().equals(modelType);
  }

  /**
   * 软删除
   *
   * @param id ID
   * @param deleted 删除状态
   */
  @Override
  @Modifying
  @Transactional
  public void updateDeletedById(ID id, Integer deleted) {
    BaseEntity t = (BaseEntity) this.getById(id);
    t.setDeleted(deleted);
    this.saveAndFlush((T) t);
  }

  @Override
  @Modifying
  @Transactional
  public int realDelete(ID id) {
    Query query = this.em.createQuery("DELETE from " + domainClass.getName() + " WHERE id = ?1");
    query.setParameter(1, id);
    return query.executeUpdate();
  }

  /**
   * 真删除
   *
   * @param ids ID
   * @return
   */
  @Override
  @Modifying
  @Transactional
  public int realDelete(Iterable<ID> ids) {
    Query query = this.em.createQuery("DELETE from " + domainClass.getName() + " WHERE id in ?1");
    query.setParameter(1, ids);
    return query.executeUpdate();
  }

  /**
   * 真删除-删除全部
   *
   * @return
   */
  @Override
  @Modifying
  @Transactional
  public int realDeleteAll() {
    Query query = this.em.createQuery("DELETE from " + domainClass.getName());
    return query.executeUpdate();
  }
}
