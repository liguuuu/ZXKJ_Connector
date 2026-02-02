package org.ex.service.device;

import org.ex.domain.device.ConnectorWarning;
import org.ex.mapper.device.WarningMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 报警信息服务类
 */
@Service
public class WarningService {

    @Autowired
    private WarningMapper warningMapper;
    private SimpMessagingTemplate template;

    /**
     * 创建报警信息
     */
    public ConnectorWarning createWarning(Integer deviceNo, String info) {
        ConnectorWarning warning = new ConnectorWarning();
        warning.setDeviceNo(deviceNo);
        warning.setInfo(info);
        warning.setCreateTime(new Date());
        warning.setState("未解决");
        
        warningMapper.insert(warning);

        // 新增报警后，推送设备报警次数统计更新
        Map<Integer, Long> deviceWarningCount = getDeviceWarningCount(); // 获取最新统计
        template.convertAndSend("/topic/warning/deviceUpdate", deviceWarningCount); // 推送更新

        return warning;
    }

    /**
     * 获取报警列表
     */
    public List<ConnectorWarning> getWarningList(String state) {
        return warningMapper.findList(state);
    }

    /**
     * 获取一周内的报警信息
     */
    public List<ConnectorWarning> getWarningListForWeek() {
        return warningMapper.findListForWeek();
    }

    /**
     * 处理报警信息
     */
    public boolean handleWarning(Integer id, String person, String state) {
        ConnectorWarning warning = warningMapper.findById(id);
        if (warning == null) {
            return false;
        }
        
        warning.setPerson(person);
        warning.setState(state);
        if ("已解除".equals(state)) {
            warning.setSolveTime(new Date());
        }
        
        return warningMapper.update(warning) > 0;
    }

    /**
     * 统计各类报警类型数量（按 info 文本关键词分组）
     */
    public Map<String, Long> getWarningSummary() {
        List<ConnectorWarning> warnings = warningMapper.findList(null);
        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("电压", 0L);
        summary.put("电流", 0L);
        summary.put("气压", 0L);
        summary.put("气体浓度", 0L);
        summary.put("温度", 0L);
        summary.put("湿度", 0L);
        summary.put("位置", 0L);
        summary.put("其他", 0L);

        if (warnings == null || warnings.isEmpty()) {
            return summary;
        }

        for (ConnectorWarning warning : warnings) {
            String category = classifyWarning(warning != null ? warning.getInfo() : null);
            summary.merge(category, 1L, Long::sum);
        }
        return summary;
    }

    private String classifyWarning(String info) {
        if (info == null || info.isEmpty()) {
            return "其他";
        }
        String text = info.toLowerCase();
        if (text.contains("电压")) return "电压";
        if (text.contains("电流")) return "电流";
        if (text.contains("气压") || text.contains("压力")) return "气压";
        if (text.contains("气体") || text.contains("co") || text.contains("ch4") || text.contains("o2")) return "气体浓度";
        if (text.contains("温度")) return "温度";
        if (text.contains("湿度")) return "湿度";
        if (text.contains("位置") || text.contains("偏移")) return "位置";
        return "其他";
    }

    /**
     * 统计各设备的报警次数
     */
    public Map<Integer, Long> getDeviceWarningCount() {
        List<ConnectorWarning> warnings = warningMapper.findList(null);
        Map<Integer, Long> deviceCount = new LinkedHashMap<>();

        if (warnings != null && !warnings.isEmpty()) {
            for (ConnectorWarning warning : warnings) {
                Integer deviceNo = warning.getDeviceNo();
                deviceCount.merge(deviceNo, 1L, Long::sum);
            }
        }
        return deviceCount;
    }
}







