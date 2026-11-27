package com.pccwglobal.insight.te.job;

import com.pccwglobal.insight.te.service.CacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClearCacheJob {

  private CacheService cacheService;

  @Autowired
  public ClearCacheJob(CacheService cacheService) {
    this.cacheService = cacheService;
  }

  @Scheduled(cron = "${cron.clear.all.cache: 0 1 1 * * ?}")
  public void clearAllCache() {
    cacheService.clearAllCache();
  }
}
