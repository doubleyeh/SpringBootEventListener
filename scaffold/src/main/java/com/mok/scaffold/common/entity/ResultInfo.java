package com.mok.scaffold.common.entity;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class ResultInfo implements Serializable {

  private int code;

  private String msg;

  private Object body;

  private LocalDateTime time = LocalDateTime.now();

  public static ResultInfo ok(Object body) {
    return new ResultInfo(HttpStatus.OK.value(), "OK", body);
  }

  public static ResultInfo ok(String msg, Object body) {
    return new ResultInfo(HttpStatus.OK.value(), msg, body);
  }

  public static ResultInfo fail(String msg) {
    return new ResultInfo(HttpStatus.BAD_REQUEST.value(), msg, "");
  }

  public static ResultInfo fail(HttpStatus status, String msg) {
    return new ResultInfo(status.value(), msg, "");
  }

  public ResultInfo() {}

  public ResultInfo(int code, String msg, Object body) {
    this.code = code;
    this.msg = msg;
    this.body = body;
  }
}
