package org.ex.device.service;

import org.ex.utils.DeviceDataPushService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 定时推送设备状态，确保前端在无主动事件时也能收到最新数据
 */
@Component
public class DeviceStatusPushScheduler {

    private static final Logger logger = LoggerFactory.getLogger(DeviceStatusPushScheduler.class);

    private final DeviceDataPushService deviceDataPushService;
    private final boolean schedulerEnabled;

    public DeviceStatusPushScheduler(DeviceDataPushService deviceDataPushService,
                                     @Value("${device.websocket.push-enabled:true}") boolean schedulerEnabled) {
        this.deviceDataPushService = deviceDataPushService;
        this.schedulerEnabled = schedulerEnabled;
    }

    @Scheduled(
            initialDelayString = "${device.websocket.push-initial-delay:2000}",
            fixedDelayString = "${device.websocket.push-interval:5000}"
    )
    public void pushLatestStatus() {
        if (!schedulerEnabled) {
            return;
        }
        try {
            deviceDataPushService.pushDeviceStatusUpdate();
        } catch (Exception ex) {
            logger.error("定时推送设备状态失败", ex);
        }
    }
}


