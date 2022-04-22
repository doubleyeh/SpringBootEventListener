package com.mok.scaffold.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mok.scaffold.common.JwtTokenUtils;
import com.mok.scaffold.common.ServletUtils;
import com.mok.scaffold.common.entity.ResultInfo;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

/** 登录验证 */
public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

  private final AuthenticationManager authenticationManager;

  public JWTAuthenticationFilter(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  @Override
  public Authentication attemptAuthentication(
      HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {

    // 从输入流中获取到登录的信息
    try {
      AuthenticationBean loginUser =
          new ObjectMapper().readValue(request.getInputStream(), AuthenticationBean.class);
      return authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(
              loginUser.getUsername(), loginUser.getPassword(), new ArrayList<>()));
    } catch (IOException e) {
      e.printStackTrace();
      return null;
    }
  }

  // 成功验证后调用的方法
  // 如果验证成功，就生成token并返回
  @Override
  protected void successfulAuthentication(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain chain,
      Authentication authResult)
      throws IOException {

    // 查看源代码会发现调用getPrincipal()方法会返回一个实现了`UserDetails`接口的对象
    // 所以就是JwtUser啦
    AuthUser jwtUser = (AuthUser) authResult.getPrincipal();
    System.out.println("jwtUser:" + jwtUser.toString());
    String token = JwtTokenUtils.createToken(jwtUser.getUsername(), false);
    // 返回创建成功的token
    // 但是这里创建的token只是单纯的token
    // 按照jwt的规定，最后请求的格式应该是 `Bearer token`
    // response.setHeader("token", JwtTokenUtils.TOKEN_PREFIX + token);
    ServletUtils.render(request, response, ResultInfo.ok(JwtTokenUtils.TOKEN_PREFIX + token));
  }

  // 这是验证失败时候调用的方法
  @Override
  protected void unsuccessfulAuthentication(
      HttpServletRequest request, HttpServletResponse response, AuthenticationException failed)
      throws IOException {
    ServletUtils.render(request, response, ResultInfo.fail("用户名不存在或登录密码错误"));
  }
}
