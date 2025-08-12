package org.hzero.app.order.api.controller.v1;

import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.hzero.app.config.AppSwaggerApiConfig;
import org.hzero.core.base.BaseController;
import org.hzero.core.util.Results;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 项目开发接口简单示例
 *
 * @author xianzhi.chen@hand-china.com 2021/03/10 13:32
 */
@Api(tags= AppSwaggerApiConfig.TAG_ORDER_API)
@RestController("orderController.v1")
@RequestMapping({"/order/v1/{organizationId}"})
public class OrderController extends BaseController {

    @Permission(permissionLogin = true, level = ResourceLevel.ORGANIZATION)
    @ApiOperation("获取订单汇总信息")
    @GetMapping("/sale-orders")
    public ResponseEntity<Map<String, Object>> getSaleOrder(@ApiParam(value = "租户ID",required = true) @PathVariable Long organizationId) {
        Map<String, Object> orderMap = new HashMap<>(1);
        orderMap.put("orderId",10001);
        orderMap.put("orderNum","SO20210310001");
        orderMap.put("customName","汉得信息");
        orderMap.put("orderAmount",88888.66);
        orderMap.put("organizationId",organizationId);
        return Results.success(orderMap);
    }

}
