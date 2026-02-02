package org.ex.device.controller;

import org.ex.domain.device.ConnectorWarning;
import org.ex.model.ApiResult;
import org.ex.service.device.WarningService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 报警信息控制器
 */
@RestController
@RequestMapping("/warning")
public class WarningController {

    private static final Logger logger = LoggerFactory.getLogger(WarningController.class);

    @Autowired
    private WarningService warningService;

    /**
     * 获取报警列表
     * GET /api/warning/list
     */
    @GetMapping("/list")
    public ApiResult<List<ConnectorWarning>> getWarningList(@RequestParam(required = false) String state) {
        try {
            List<ConnectorWarning> warnings = warningService.getWarningList(state);
            return ApiResult.success(warnings);
        } catch (Exception e) {
            logger.error("获取报警列表失败", e);
            return ApiResult.error("获取报警列表失败：" + e.getMessage());
        }
    }

    /**
     * 获取一周内的报警信息
     * GET /api/warning/week
     */
    @GetMapping("/week")
    public ApiResult<List<ConnectorWarning>> getWarningListForWeek() {
        try {
            List<ConnectorWarning> warnings = warningService.getWarningListForWeek();
            return ApiResult.success(warnings);
        } catch (Exception e) {
            logger.error("获取一周内报警信息失败", e);
            return ApiResult.error("获取一周内报警信息失败：" + e.getMessage());
        }
    }

    /**
     * 处理报警信息
     * POST /api/warning/handle/:id
     */
    @PostMapping("/handle/{id}")
    public ApiResult<String> handleWarning(
            @PathVariable Integer id,
            @RequestBody Map<String, String> requestBody) {
        try {
            String person = requestBody.get("person");
            String state = requestBody.get("state");
            
            if (!StringUtils.hasText(person)) {
                return ApiResult.error("处理人姓名不能为空");
            }
            if (!StringUtils.hasText(state)) {
                return ApiResult.error("处理状态不能为空");
            }
            
            boolean success = warningService.handleWarning(id, person, state);
            if (success) {
                return ApiResult.success("处理成功");
            } else {
                return ApiResult.error("处理失败，报警信息不存在");
            }
        } catch (Exception e) {
            logger.error("处理报警信息失败", e);
            return ApiResult.error("处理报警信息失败：" + e.getMessage());
        }
    }

    /**
     * 创建报警信息
     * POST /api/warning/create
     */
    @PostMapping("/create")
    public ApiResult<ConnectorWarning> createWarning(@RequestBody Map<String, Object> requestBody) {
        try {
            Integer deviceNo = null;
            String info = null;
            
            if (requestBody.get("device_no") != null) {
                deviceNo = Integer.valueOf(requestBody.get("device_no").toString());
            }
            if (requestBody.get("info") != null) {
                info = requestBody.get("info").toString();
            }
            
            if (deviceNo == null) {
                return ApiResult.error("连接器编号不能为空");
            }
            if (!StringUtils.hasText(info)) {
                return ApiResult.error("报警信息不能为空");
            }
            
            ConnectorWarning warning = warningService.createWarning(deviceNo, info);
            logger.info("创建报警信息成功，连接器编号: {}, 信息: {}", deviceNo, info);
            return ApiResult.success(warning);
        } catch (Exception e) {
            logger.error("创建报警信息失败", e);
            return ApiResult.error("创建报警信息失败：" + e.getMessage());
        }
    }

    /**
     * 获取报警类型分布概要
     * GET /api/warning/summary
     */
    @GetMapping("/summary")
    public ApiResult<Map<String, Long>> getWarningSummary() {
        try {
            Map<String, Long> summary = warningService.getWarningSummary();
            return ApiResult.success(summary);
        } catch (Exception e) {
            logger.error("获取报警类型分布失败", e);
            return ApiResult.error("获取报警类型分布失败：" + e.getMessage());
        }
    }

    /**
     * 获取设备报警次数统计
     * GET /api/warning/deviceCount
     */
    @GetMapping("/deviceCount")
    public ApiResult<Map<Integer, Long>> getDeviceWarningCount() {
        try {
            Map<Integer, Long> countMap = warningService.getDeviceWarningCount();
            return ApiResult.success(countMap);
        } catch (Exception e) {
            logger.error("获取设备报警次数失败", e);
            return ApiResult.error("获取设备报警次数失败：" + e.getMessage());
        }
    }
}



