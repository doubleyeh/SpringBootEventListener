package com.mok.scaffold.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

/**
 * AuthenticationFilter that supports rest login(json login) and form login.
 *
 * @author chenhuanming
 */
public class CustomAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

  @Override
  public Authentication attemptAuthentication(
      HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {

    final String contentType = request.getContentType();
    if (MediaType.APPLICATION_JSON_UTF8_VALUE.equalsIgnoreCase(contentType)
        || MediaType.APPLICATION_JSON_VALUE.equalsIgnoreCase(contentType)) {

      // use jackson to deserialize json
      ObjectMapper mapper = new ObjectMapper();
      UsernamePasswordAuthenticationToken authRequest = null;
      try (InputStream is = request.getInputStream()) {
        AuthenticationBean authenticationBean = mapper.readValue(is, AuthenticationBean.class);
        authRequest =
            new UsernamePasswordAuthenticationToken(
                authenticationBean.getUsername(), authenticationBean.getPassword());
      } catch (IOException e) {
        e.printStackTrace();
        authRequest = new UsernamePasswordAuthenticationToken("", "");
      } finally {
        setDetails(request, authRequest);
      }

      return this.getAuthenticationManager().authenticate(authRequest);
    } else {
      return super.attemptAuthentication(request, response);
    }
  }
}
