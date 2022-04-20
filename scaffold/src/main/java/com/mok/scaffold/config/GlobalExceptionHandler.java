package com.mok.scaffold.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Validated验证失败异常
   *
   * @param e 异常
   * @return 返回错误信息
   */
  @ExceptionHandler(value = MethodArgumentNotValidException.class)
  @ResponseBody
  public ResponseEntity<String> jsonErrorHandler(MethodArgumentNotValidException e) {
    BindingResult br = e.getBindingResult();
    List<FieldError> fieldErrors = br.getFieldErrors();
    List<String> strings = new ArrayList<>(fieldErrors.size());
    for (FieldError fe : fieldErrors) {
      strings.add(fe.getDefaultMessage());
    }

    return new ResponseEntity<>(String.join(",", strings), HttpStatus.BAD_REQUEST);
  }
}
