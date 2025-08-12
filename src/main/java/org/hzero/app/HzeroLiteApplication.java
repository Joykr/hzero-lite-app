package org.hzero.app;

import org.hzero.autoconfigure.lite.EnableHZeroLite;
import org.hzero.autoconfigure.report.EnableHZeroReport;
import org.hzero.autoconfigure.scheduler.EnableHZeroScheduler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * hzero-lite HZERO轻量版启动类
 *
 * @author xianzhi.chen@hand-china.com
 */
@EnableHZeroLite
@EnableHZeroScheduler
@EnableHZeroReport
//@EnableHZeroInterface
//@EnableHzeroWorkflow
@SpringBootApplication
@EnableCaching
public class HzeroLiteApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(HzeroLiteApplication.class, args);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

}
