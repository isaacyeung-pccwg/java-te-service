package com.pccwglobal.insight.te;

import com.pccwglobal.insight.te.controller.v2.ConfigController;
import java.util.Calendar;
import java.util.TimeZone;
import javax.annotation.PostConstruct;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling
@ComponentScan(
    basePackages = {
      "com.pccwglobal.insight.te",
      "com.pccwglobal.insight.te.controller.v2",
      "com.pccwglobal.insight.te.configuration",
    })
@MapperScan({"com.pccwglobal.insight.te.jdbc.mapper"})
public class InsightTravelAndEntertainmentApiApplication implements CommandLineRunner {

  private static final Logger log = LoggerFactory.getLogger(InsightTravelAndEntertainmentApiApplication.class);

  public static void main(String[] args) throws Exception {
    new SpringApplication(InsightTravelAndEntertainmentApiApplication.class).run(args);
  }

  @Override
  public void run(String... arg0) throws Exception {
    if (arg0.length > 0 && arg0[0].equals("exitcode")) {
      throw new ExitException();
    }
  }

  static class ExitException extends RuntimeException implements ExitCodeGenerator {

    private static final long serialVersionUID = 1L;

    @Override
    public int getExitCode() {
      return 10;
    }
  }

  @PostConstruct
  public void changeTimezone() {
    log.debug("Before, Timezone = {}, Current Timestamp = {}", TimeZone.getDefault().getID(), Calendar.getInstance().getTime());
    TimeZone.setDefault(TimeZone.getTimeZone("Asia/Hong_Kong"));
    log.debug("After, Timezone = {}, Current Timestamp = {}", TimeZone.getDefault().getID(), Calendar.getInstance().getTime());
  }
}
