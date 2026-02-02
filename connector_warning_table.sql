-- 连接器报警信息表
-- 表名: connector_warning
-- 用途: 存储连接器报警信息及其处理情况

CREATE TABLE IF NOT EXISTS `connector_warning` (
  `id` INT(11) NOT NULL AUTO_INCREMENT COMMENT '警报信息id，主键自增',
  `device_no` INT(11) NOT NULL COMMENT '连接器编号',
  `info` VARCHAR(500) NOT NULL COMMENT '警报信息内容',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '警报发生时间',
  `state` VARCHAR(20) NOT NULL DEFAULT '未解决' COMMENT '警报处理情况：已解决/未解决',
  `person` VARCHAR(50) DEFAULT NULL COMMENT '处理人姓名',
  `solve_time` DATETIME DEFAULT NULL COMMENT '解决时间',
  PRIMARY KEY (`id`),
  INDEX `idx_device_no` (`device_no`),
  INDEX `idx_create_time` (`create_time`),
  INDEX `idx_state` (`state`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='连接器报警信息表';

-- 插入示例数据（可选）
-- INSERT INTO `connector_warning` (`device_no`, `info`, `create_time`, `state`) 
-- VALUES (0, '电压异常，数值为15V', NOW(), '未解决');


