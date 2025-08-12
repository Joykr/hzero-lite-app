package org.hzero.app.config;

import org.hzero.lite.config.BaseSwaggerApiConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.service.Tag;
import springfox.documentation.spring.web.plugins.Docket;

/**
 * Swagger 描述及分组配置
 *
 * @author xianzhi.chen@hand-china.com 2021/03/10 14:22
 */
@Configuration
public class AppSwaggerApiConfig extends BaseSwaggerApiConfig {

    //====================Tags标识======================
    /**
     * Demo模块：示例功能API
     */
    public static final String TAG_DEMO_API = "Demo Simple";

    /**
     * 订单模块：订单功能API
     */
    public static final String TAG_ORDER_API = "Order Info";

    /**
     * Demo模块Docket定义
     *
     * @return Docket
     */
    @Bean
    public Docket groupDemo() {
        // 模块文档信息
        Docket docket =
                getDocket(getApiInfo("Demo Manage", "示例管理模块", "1.0.0"),
                        "demo");
        // 模块功能Tags
        docket.tags(
                new Tag(TAG_DEMO_API, "Demo示例")
        );
        return docket;
    }

    /**
     * 订单模块Docket定义
     *
     * @return Docket
     */
    @Bean
    public Docket groupOrder() {
        // 模块文档信息
        Docket docket =
                getDocket(getApiInfo("Order Manage", "订单管理模块", "1.0.0"),
                        "order");
        // 模块功能Tags
        docket.tags(
                new Tag(TAG_ORDER_API, "销售订单")
        );
        return docket;
    }

}
