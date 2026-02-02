package org.ex.mapper.device;

import org.ex.domain.device.DeviceFrameRecord;

import java.util.List;

public interface DeviceFrameRecordMapper {

    // 插入记录
    int insert(DeviceFrameRecord deviceFrameRecord);

    // 查询所有记录
    List<DeviceFrameRecord> selectAll();
}
