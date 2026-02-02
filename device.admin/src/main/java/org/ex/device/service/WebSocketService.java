package org.ex.device.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.ex.model.DeviceStatusDTO;
import org.ex.service.device.DeviceService;
import org.ex.utils.DeviceDataPushService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/**
 * WebSocket消息推送服务
 */
@Service
public class WebSocketService implements DeviceDataPushService {

    private static final Logger logger = LoggerFactory.getLogger(WebSocketService.class);

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private ObjectMapper objectMapper;

    private final AtomicReference<String> lastPayloadHash = new AtomicReference<>("");

    /**
     * 推送设备状态更新到所有客户端
     */
    @Override
    public void pushDeviceStatusUpdate() {
        try {
            // 获取最新的设备状态数据
            List<DeviceStatusDTO> deviceStatusList = deviceService.getDeviceStatus();

            if (deviceStatusList == null || deviceStatusList.isEmpty()) {
                logger.debug("暂无设备状态数据可推送，跳过广播");
                return;
            }

            String payloadHash = calculatePayloadHash(deviceStatusList);
            String previousHash = lastPayloadHash.get();

            if (payloadHash.equals(previousHash)) {
                logger.debug("设备状态未变化，跳过推送");
                return;
            }
            
            // 通过 WebSocket 推送到所有订阅 /topic/device/status 的客户端
            messagingTemplate.convertAndSend("/topic/device/status", deviceStatusList);
            lastPayloadHash.set(payloadHash);
            
            logger.info("已推送设备状态更新，设备数量: {}", deviceStatusList.size());
        } catch (Exception e) {
            logger.error("推送设备状态更新失败", e);
        }
    }

    private String calculatePayloadHash(List<DeviceStatusDTO> deviceStatusList) throws JsonProcessingException {
        byte[] payloadBytes = objectMapper.writeValueAsBytes(deviceStatusList);
        return org.springframework.util.DigestUtils.md5DigestAsHex(payloadBytes);
    }
}

