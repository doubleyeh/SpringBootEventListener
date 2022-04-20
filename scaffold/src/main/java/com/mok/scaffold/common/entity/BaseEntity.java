package com.mok.scaffold.common.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mok.scaffold.common.Constant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.MappedSuperclass;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public abstract class BaseEntity extends AbstractBaseEntity {

  @CreatedBy
  @Column(length = 64)
  private String createdBy = "";

  @LastModifiedBy
  @Column(length = 64)
  private String updatedBy = "";

  @CreatedDate
  @DateTimeFormat(pattern = Constant.FMT_YMD_HMS)
  @JsonFormat(pattern = Constant.FMT_YMD_HMS)
  private LocalDateTime createdTime;

  @LastModifiedDate
  @DateTimeFormat(pattern = Constant.FMT_YMD_HMS)
  @JsonFormat(pattern = Constant.FMT_YMD_HMS)
  private LocalDateTime updatedTime;

  @JsonIgnore
  @Column(length = 1, nullable = false)
  private Integer deleted = 0;
}
