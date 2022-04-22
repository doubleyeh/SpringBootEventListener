package com.mok.scaffold.common.security;

import com.mok.scaffold.common.ServletUtils;
import com.mok.scaffold.common.entity.ResultInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Component
public class LoginFailureHandler implements AuthenticationFailureHandler {

  @Override
  public void onAuthenticationFailure(
      HttpServletRequest request, HttpServletResponse response, AuthenticationException e)
      throws IOException, ServletException {
    ResultInfo result;
    String username = "";
    if (e instanceof AccountExpiredException) {
      // 账号过期
      log.info("[登录失败] - 用户[{}]账号过期", username);
      result = ResultInfo.fail("账号已过期");

    } else if (e instanceof BadCredentialsException) {
      // 密码错误
      log.info("[登录失败] - 用户[{}]密码错误", username);
      result = ResultInfo.fail("用户不存在或密码错误");

    } else if (e instanceof CredentialsExpiredException) {
      // 密码过期
      log.info("[登录失败] - 用户[{}]密码过期", username);
      result = ResultInfo.fail("登录密码已过期");

    } else if (e instanceof DisabledException) {
      // 用户被禁用
      log.info("[登录失败] - 用户[{}]被禁用", username);
      result = ResultInfo.fail("用户被禁用");

    } else if (e instanceof LockedException) {
      // 用户被锁定
      log.info("[登录失败] - 用户[{}]被锁定", username);
      result = ResultInfo.fail("用户被锁定");

    } else if (e instanceof InternalAuthenticationServiceException) {
      // 内部错误
      log.error(String.format("[登录失败] - [%s]内部错误", username), e);
      result = ResultInfo.fail("登录失败");

    } else {
      // 其他错误
      log.error(String.format("[登录失败] - [%s]其他错误", username), e);
      result = ResultInfo.fail("登录失败");
    }
    // TODO 登录失败 记录日志
    ServletUtils.render(request, response, result);
  }
}
