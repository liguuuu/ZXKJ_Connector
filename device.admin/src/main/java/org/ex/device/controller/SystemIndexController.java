package org.ex.device.controller;


import cn.hutool.json.JSONUtil;
import org.ex.domain.device.DeviceFrameRecord;
import org.ex.domain.device.Records;
import org.ex.model.DeviceHistory;
import org.ex.model.DeviceStatusDTO;
import org.ex.service.device.DeviceFrameRecordService;
import org.ex.service.device.DeviceService;
import org.ex.service.device.RecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/device")
public class SystemIndexController {


    @Autowired
    private RecordsService recordsService;

    @Autowired
    private DeviceService deviceService;


    @GetMapping("/records")
    public List<Records> index(){

        List<Records> all = recordsService.findAll();
        return all ;
    }

    @GetMapping("/list")
    public ResponseEntity<List<DeviceStatusDTO>> getDeviceStatus() {
        List<DeviceStatusDTO> deviceStatus = deviceService.getDeviceStatus();
        return ResponseEntity.ok(deviceStatus);
    }


    @GetMapping("/history/{deviceId}")
    public List<DeviceHistory> getDeviceHistory(@PathVariable int deviceId) {
        return deviceService.findHistoryByDeviceNo(deviceId);
    }
}
