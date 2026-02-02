package org.ex.utils;

/**
 * 设备数据推送服务接口
 * 用于解耦设备数据接收和数据推送功能
 */
public interface DeviceDataPushService {
    /**
     * 推送设备状态更新
     * 当设备数据存储到数据库后，调用此方法推送更新到前端
     */
    void pushDeviceStatusUpdate();
}









