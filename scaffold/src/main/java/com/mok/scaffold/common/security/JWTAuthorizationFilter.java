package com.mok.scaffold.common.security;

import com.mok.scaffold.common.JwtProperties;
import com.mok.scaffold.common.JwtTokenUtils;
import com.mok.scaffold.common.entity.ResultInfo;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** 权限验证 */
public class JWTAuthorizationFilter extends BasicAuthenticationFilter {

  private final JwtTokenUtils jwtTokenUtils;

  public JWTAuthorizationFilter(
      AuthenticationManager authenticationManager, JwtTokenUtils jwtTokenUtils) {
    super(authenticationManager);
    this.jwtTokenUtils = jwtTokenUtils;
  }

  @Override
  protected void doFilterInternal(
      HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    JwtProperties jwtProperties = jwtTokenUtils.getProperties();
    String tokenHeader = request.getHeader(jwtProperties.getHeader());
    // 如果请求头中没有Authorization信息则直接放行了
    if (tokenHeader == null || !tokenHeader.startsWith(jwtProperties.getPrefix())) {
      chain.doFilter(request, response);
      return;
    } else if (jwtTokenUtils.isExpiration(tokenHeader.replace(jwtProperties.getPrefix(), ""))) {
      ServletUtils.render(
          request, response, ResultInfo.fail(HttpStatus.UNAUTHORIZED, "登录已超时，请重新登录"));
      return;
    }

    // 如果请求头中有token，则进行解析，并且设置认证信息
    SecurityContextHolder.getContext().setAuthentication(getAuthentication(tokenHeader));
    super.doFilterInternal(request, response, chain);
  }

  // 这里从token中获取用户信息并新建一个token
  private UsernamePasswordAuthenticationToken getAuthentication(String tokenHeader) {
    String token = tokenHeader.replace(jwtTokenUtils.getProperties().getPrefix(), "");

    String username = jwtTokenUtils.getUsername(token);
    if (username != null) {
      return new UsernamePasswordAuthenticationToken(
          username, null, jwtTokenUtils.getAuthoritys(token));
    }
    return null;
  }
}
