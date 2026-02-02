package org.ex.service.device;

import org.ex.domain.device.DeviceFrameRecord;
import org.ex.mapper.device.DeviceFrameRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DeviceFrameRecordService {

    @Resource
    private DeviceFrameRecordMapper deviceFrameRecordMapper;

    public int save(DeviceFrameRecord deviceFrameRecord) {
        return deviceFrameRecordMapper.insert(deviceFrameRecord);
    }

    public List<DeviceFrameRecord> findAll() {
        return deviceFrameRecordMapper.selectAll();
    }
}
