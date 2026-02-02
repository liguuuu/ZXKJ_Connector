package org.ex.mapper.device;


import org.ex.domain.device.Records;

import java.util.Date;
import java.util.List;

/**
 * 设备记录Mapper接口
 */
public interface RecordsMapper {

    /**
     * 新增记录
     */
    int insert(Records records);

    /**
     * 批量新增记录
     */
    int batchInsert(List<Records> recordsList);

    /**
     * 根据ID删除记录
     */
    int deleteById(Integer id);

    /**
     * 根据条件删除记录
     */
    int deleteByCondition(Records condition);

    /**
     * 根据设备编号删除记录
     */
    int deleteByDeviceNo(Integer deviceNo);

//    /**
//     * 根据创建时间范围删除记录
//     */
//    int deleteByCreateTimeRange(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 查询所有记录
     */
    List<Records> selectAll();

    /**
     * 根据ID查询记录
     */
    Records selectById(Integer id);

    /**
     * 根据条件查询记录列表
     */
    List<Records> selectByCondition(Records condition);

    /**
     * 根据设备编号查询记录
     */
    List<Records> selectByDeviceNo(Integer deviceNo);

//    /**
//     * 根据创建时间范围查询记录
//     */
//    List<Records> selectByCreateTimeRange(@Param("startTime") Date startTime, @Param("endTime") Date endTime);
//
//    /**
//     * 分页查询记录
//     */
//    List<Records> selectByPage(@Param("offset") Integer offset, @Param("limit") Integer limit);

    /**
     * 统计记录总数
     */
    Long countTotal();

    /**
     * 根据条件统计记录数
     */
    Long countByCondition(Records condition);
}
