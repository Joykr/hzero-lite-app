package org.hzero.app.demo.api.controller.v1;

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
 * 二次开发接口简单示例
 *
 * @author xianzhi.chen@hand-china.com 2021/03/10 13:32
 */
@Api(tags= AppSwaggerApiConfig.TAG_DEMO_API)
@RestController("demoController.v1")
@RequestMapping({"/demo/v1/{organizationId}"})
public class DemoController extends BaseController {

    @Permission(permissionLogin = true, level = ResourceLevel.ORGANIZATION)
    @ApiOperation("获取当前时间")
    @GetMapping("/current-date")
    public ResponseEntity<Map<String, Date>> getCurrentDate(@ApiParam(value = "租户ID",required = true) @PathVariable Long organizationId) {
        Map<String, Date> dateMap = new HashMap<>(1);
        dateMap.put("date",new Date());
        return Results.success(dateMap);

    }

}
