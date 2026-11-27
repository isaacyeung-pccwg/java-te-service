package com.pccwglobal.insight.te.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
public class CacheServiceImpl implements CacheService {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private CacheManager cacheManager;

  @Autowired
  public CacheServiceImpl(CacheManager cacheManager) {
    this.cacheManager = cacheManager;
  }

  @Override
  public void clearAllCache() {
    log.debug("clearing all cache");
    cacheManager
        .getCacheNames()
        .stream()
        .sequential()
        .forEach(
            name -> {
              log.debug("clearing cache {}", name);
              cacheManager.getCache(name).clear();
              log.debug("cleared cache {}", name);
            });
    log.debug("cleared all cache");
  }
}
