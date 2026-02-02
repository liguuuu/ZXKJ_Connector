package org.ex.service.device;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.ex.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DeviceService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<DeviceStatusDTO> getDeviceStatus() {
        String sql = "SELECT d.id AS device_id, d.device_no, d.device_addr, d.device_status, d.status_msg, d.create_time AS device_create_time, d.update_time AS device_update_time, "
                + "dd.a_v1, dd.a_v2, dd.a_v3, dd.a_a1, dd.a_a2, dd.a_a3, "
                + "dd.b_t1, dd.b_t2, dd.b_t3, dd.b_t4, dd.b_t5, dd.b_t6, dd.b_h1, dd.b_h2, "
                + "dd.b_at1, dd.b_at2, dd.c_co, dd.c_ch4, dd.c_o2, dd.c_t, dd.c_h, "
                + "dd.d_x, dd.d_x_value, dd.d_y, dd.d_y_value, dd.d_z, dd.d_z_value, "
                + "dd.create_time AS data_create_time "
                + "FROM device d "
                + "LEFT JOIN records dd ON d.device_no = dd.device_no "
                + "WHERE dd.create_time = (SELECT MAX(create_time) FROM records WHERE device_no = d.device_no) ";

        // 使用 queryForList 获取多个记录
        List<Map<String, Object>> result = jdbcTemplate.queryForList(sql);

        List<DeviceStatusDTO> list = new ArrayList<>();
        // 用于去重的 Set，根据 device_no 去重
        java.util.Set<Integer> seenDeviceNos = new java.util.HashSet<>();

        for (Map<String, Object> map : result) {
            Integer deviceNo = (Integer) map.get("device_no");
            // 如果 device_no 为空或已存在，跳过（去重）
            if (deviceNo == null || seenDeviceNos.contains(deviceNo)) {
                continue;
            }
            seenDeviceNos.add(deviceNo);
            DeviceStatusDTO dto = new DeviceStatusDTO();

            // 填充 DeviceStatusDTO
            dto.setId((Integer) map.get("device_id"));
            int displayIndex = deviceNo != null ? deviceNo + 1 : 0;
            dto.setName("连接器 " + displayIndex);
//            dto.setLocation("生产区域A"); // 可以根据需求动态设置
            dto.setLocation((String) map.get("device_addr"));
            dto.setStatus(mapDeviceStatus((Integer) map.get("device_status")));

            dto.setDevice_no((Integer) map.get("device_no"));
            LocalDateTime localDateTime = (LocalDateTime) map.get("data_create_time");
            Timestamp timestamp = Timestamp.valueOf(localDateTime);
            dto.setLastUpdate(calculateLastUpdate(timestamp));
//            dto.setLastUpdate(calculateLastUpdate((Timestamp) map.get("data_create_time")));

            // 填充 EnvironmentA
            EnvironmentA environmentA = new EnvironmentA();
            environmentA.setVoltage1((Integer) map.get("a_v1"));
            environmentA.setVoltage2((Integer) map.get("a_v2"));
            environmentA.setVoltage3((Integer) map.get("a_v3"));
            environmentA.setCurrent1((Integer) map.get("a_a1"));
            environmentA.setCurrent2((Integer) map.get("a_a2"));
            environmentA.setCurrent3((Integer) map.get("a_a3"));
            dto.setEnvironmentA(environmentA);

            // 填充 EnvironmentB
            EnvironmentB environmentB = new EnvironmentB();
            environmentB.setTemperature1((Double) map.get("b_t1"));
            environmentB.setTemperature2((Double) map.get("b_t2"));
            environmentB.setTemperature3((Double) map.get("b_t3"));
            environmentB.setTemperature4((Double) map.get("b_t4"));
            environmentB.setTemperature5((Double) map.get("b_t5"));
            environmentB.setTemperature6((Double) map.get("b_t6"));
            environmentB.setHumidity1((Double) map.get("b_h1"));
            environmentB.setHumidity2((Double) map.get("b_h2"));
            environmentB.setAtmosphericPressure1((Integer) map.get("b_at1"));
            environmentB.setAtmosphericPressure2((Integer) map.get("b_at2"));
            dto.setEnvironmentB(environmentB);

            // 填充 EnvironmentC
            EnvironmentC environmentC = new EnvironmentC();
            environmentC.setCo((Integer) map.get("c_co"));
            environmentC.setCh4((Integer) map.get("c_ch4"));
            environmentC.setO2((Double) map.get("c_o2"));
            environmentC.setTemperature((Double) map.get("c_t"));
            environmentC.setHumidity((Double) map.get("c_h"));
            dto.setEnvironmentC(environmentC);

            // 填充 EnvironmentD
            EnvironmentD environmentD = new EnvironmentD();

            environmentD.setD_x(new Axis((Integer) map.get("d_x") == 1, (Double) map.get("d_x_value")));
            environmentD.setD_y(new Axis((Integer) map.get("d_y") == 1, (Double) map.get("d_y_value")));
            environmentD.setD_z(new Axis((Integer) map.get("d_z") == 1, (Double) map.get("d_z_value")));

            dto.setEnvironmentD(environmentD);

            // 将 DTO 添加到列表
            list.add(dto);
        }

        return list;
    }

    private String mapDeviceStatus(int status) {
        // Map the device status based on the value
        // 状态映射：1-正常(normal), 2-离线/警告(warning), 其他-异常(error)
        if (status == 1) return "normal";
        else if (status == 2) return "warning";  // 修改为 warning，与前端一致
        else return "error";  // 修改为 error，与前端一致
    }

    private String calculateLastUpdate(Timestamp lastUpdate) {
        // Calculate the time difference between now and the last update timestamp
        long diffMillis = System.currentTimeMillis() - lastUpdate.getTime();
        long diffMinutes = diffMillis / (1000 * 60);
        return diffMinutes + "分钟前";
    }





    public List<DeviceHistory> findHistoryByDeviceNo(int deviceNo) {
        String sql = "SELECT r.id, DATE_FORMAT(r.create_time, '%H:%i:%s') AS time, DATE_FORMAT(r.create_time, '%Y-%m-%d') AS date, " +
                "d.device_status AS status, r.a_v1 AS voltage1, r.a_v2 AS voltage2, r.a_v3 AS voltage3, " +
                "r.a_a1 AS current1, r.a_a2 AS current2, r.a_a3 AS current3, r.b_t1 AS temperature1, " +
                "r.b_t2 AS temperature2, r.b_t3 AS temperature3, r.b_t4 AS temperature4, r.b_t5 AS temperature5, " +
                "r.b_t6 AS temperature6, r.b_h1 AS humidity1, r.b_h2 AS humidity2, r.b_at1 AS atmosphericPressure1, " +
                "r.b_at2 AS atmosphericPressure2, r.c_co AS co, r.c_ch4 AS ch4, r.c_o2 AS o2, r.c_t AS temperature, " +
                "r.c_h AS humidity, r.d_x AS xAxis_positive, r.d_x_value AS xAxis_value, " +
                "r.d_y AS yAxis_positive, r.d_y_value AS yAxis_value, " +
                "r.d_z AS zAxis_positive, r.d_z_value AS zAxis_value, r.create_time " +
                "FROM records r LEFT JOIN device d ON r.device_no = d.device_no WHERE r.device_no = ? " +
                "ORDER BY r.create_time DESC LIMIT 500";


        return jdbcTemplate.query(sql, new Object[]{deviceNo}, (rs, rowNum) -> {
            DeviceHistory history = new DeviceHistory();
            history.setId(rs.getInt("id"));
            history.setTime(rs.getString("time"));
            history.setDate(rs.getString("date"));
            // 转换设备状态：将数字状态转换为字符串
            int statusInt = rs.getInt("status");
            history.setStatus(mapDeviceStatus(statusInt));

            EnvironmentA envA = new EnvironmentA();
            envA.setVoltage1(rs.getInt("voltage1"));
            envA.setVoltage2(rs.getInt("voltage2"));
            envA.setVoltage3(rs.getInt("voltage3"));
            envA.setCurrent1(rs.getInt("current1"));
            envA.setCurrent2(rs.getInt("current2"));
            envA.setCurrent3(rs.getInt("current3"));
            history.setEnvironmentA(envA);

            EnvironmentB envB = new EnvironmentB();
            envB.setTemperature1(rs.getDouble("temperature1"));
            envB.setTemperature2(rs.getDouble("temperature2"));
            envB.setTemperature3(rs.getDouble("temperature3"));
            envB.setTemperature4(rs.getDouble("temperature4"));
            envB.setTemperature5(rs.getDouble("temperature5"));
            envB.setTemperature6(rs.getDouble("temperature6"));
            envB.setHumidity1(rs.getDouble("humidity1"));
            envB.setHumidity2(rs.getDouble("humidity2"));
            envB.setAtmosphericPressure1(rs.getInt("atmosphericPressure1"));
            envB.setAtmosphericPressure2(rs.getInt("atmosphericPressure2"));
            history.setEnvironmentB(envB);

            EnvironmentC envC = new EnvironmentC();
            envC.setCo(rs.getInt("co"));
            envC.setCh4(rs.getInt("ch4"));
            envC.setO2(rs.getDouble("o2"));
            envC.setTemperature(rs.getDouble("temperature"));
            envC.setHumidity(rs.getDouble("humidity"));
            history.setEnvironmentC(envC);

            EnvironmentD envD = new EnvironmentD();
            Axis xAxis = new Axis();
            xAxis.setPositive(rs.getBoolean("xAxis_positive"));
            xAxis.setValue(rs.getDouble("xAxis_value"));
            envD.setD_x(xAxis);

            Axis yAxis = new Axis();
            yAxis.setPositive(rs.getBoolean("yAxis_positive"));
            yAxis.setValue(rs.getDouble("yAxis_value"));
            envD.setD_y(yAxis);

            Axis zAxis = new Axis();
            zAxis.setPositive(rs.getBoolean("zAxis_positive"));
            zAxis.setValue(rs.getDouble("zAxis_value"));
            envD.setD_z(zAxis);

            history.setEnvironmentD(envD);

            return history;
        });
    }



}

