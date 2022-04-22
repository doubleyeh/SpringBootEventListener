package com.mok.scaffold.common.security;

import com.mok.scaffold.common.ServletUtils;
import com.mok.scaffold.common.entity.ResultInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.web.session.SessionInformationExpiredEvent;
import org.springframework.security.web.session.SessionInformationExpiredStrategy;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class SessionInformationExpiredHandler implements SessionInformationExpiredStrategy {

  @Override
  public void onExpiredSessionDetected(
      SessionInformationExpiredEvent sessionInformationExpiredEvent) throws IOException {

    ServletUtils.render(
        sessionInformationExpiredEvent.getRequest(),
        sessionInformationExpiredEvent.getResponse(),
        ResultInfo.fail("用户同时登录超过限制"));
  }
}
