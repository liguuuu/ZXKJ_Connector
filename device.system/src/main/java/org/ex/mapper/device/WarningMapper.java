package org.ex.mapper.device;

import org.ex.domain.device.ConnectorWarning;

import java.util.Date;
import java.util.List;

/**
 * 报警信息Mapper接口
 */
public interface WarningMapper {
    
    /**
     * 插入报警信息
     */
    int insert(ConnectorWarning warning);
    
    /**
     * 根据ID查询报警信息
     */
    ConnectorWarning findById(Integer id);
    
    /**
     * 查询报警列表（支持按状态筛选）
     */
    List<ConnectorWarning> findList(String state);
    
    /**
     * 查询一周内的报警信息
     */
    List<ConnectorWarning> findListForWeek();
    
    /**
     * 更新报警信息（处理）
     */
    int update(ConnectorWarning warning);
}



