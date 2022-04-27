package com.mok.scaffold.common;

import com.mok.scaffold.common.security.ScaffoldAuthority;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Data
@Component
@AllArgsConstructor
public class JwtTokenUtils {

  private final JwtProperties properties;

  private static final String ISS = "satan";

  private static final String AUTHORITY_CLAIMS = "authority";

  // 创建token
  public String generateToken(
      String username, Collection<? extends GrantedAuthority> authorityList) {
    long expiration = this.properties.getExpired() * 60;
    Map<String, Object> authorityMap = new HashMap<>(16);
    authorityMap.put(AUTHORITY_CLAIMS, authorityList);
    return Jwts.builder()
        .signWith(SignatureAlgorithm.HS512, this.properties.getSecret())
        .setClaims(authorityMap)
        .setIssuer(ISS)
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + expiration * 1000))
        .compact();
  }

  // 从token中获取用户名
  public String getUsername(String token) {
    return getTokenBody(token).getSubject();
  }

  // 是否已过期
  public boolean isExpiration(String token) {
    try {
      return getTokenBody(token).getExpiration().before(new Date());
    } catch (ExpiredJwtException e) {
      return true;
    }
  }

  private Claims getTokenBody(String token) {
    return Jwts.parser().setSigningKey(this.properties.getSecret()).parseClaimsJws(token).getBody();
  }

  public Collection<? extends GrantedAuthority> getAuthoritys(String token) {
    List<LinkedHashMap> claims = getTokenBody(token).get(AUTHORITY_CLAIMS, List.class);
    if (Objects.nonNull(claims)) {
      return claims.stream()
          .map(x -> new ScaffoldAuthority(x.get("value").toString()))
          .collect(Collectors.toList());
    }
    return Collections.emptyList();
  }
}
