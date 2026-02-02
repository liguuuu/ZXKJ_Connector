package org.ex.services;

import io.netty.channel.ChannelHandlerContext;
import org.ex.domain.device.Records;
import org.ex.mapper.device.RecordsMapper;
import org.ex.service.device.WarningService;
import org.ex.utils.DeviceDataPushService;
import org.ex.utils.ToolUntil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ReceiveDataService {

    @Resource
    private RecordsMapper recordsMapper;

    @Autowired(required = false)
    private DeviceDataPushService deviceDataPushService;

    @Autowired(required = false)
    private WarningService warningService;

    public Runnable  receiveData(String msg, ChannelHandlerContext ctx){
        return ()->{
            System.out.println("接收到消息："+msg);
            String header = msg.substring(0,4);
            String ender = msg.substring(msg.length() - 4,msg.length());

            if("434E".equalsIgnoreCase(header) && "0D0A".equalsIgnoreCase(ender) && msg.length()>=134){

                try {
                    Records records = new Records();
                    String deviceNo =  msg.substring(4,8);
                    records.setDeviceNo(Integer.parseInt(deviceNo));

                    String flagA =  msg.substring(8,10);

                    String A_V1 = ToolUntil.HexToDec( msg.substring(10,14));
                    String A_V2 = ToolUntil.HexToDec( msg.substring(14,18));
                    String A_V3 = ToolUntil.HexToDec( msg.substring(18,22));
                    String A_A1 = ToolUntil.HexToDec( msg.substring(22,26));
                    String A_A2 = ToolUntil.HexToDec( msg.substring(26,30));
                    String A_A3 = ToolUntil.HexToDec( msg.substring(30,34));

                    records.setaA1(Integer.parseInt(A_A1));
                    records.setaA2(Integer.parseInt(A_A2));
                    records.setaA3(Integer.parseInt(A_A3));
                    records.setaV1(Integer.parseInt(A_V1));
                    records.setaV2(Integer.parseInt(A_V2));
                    records.setaV3(Integer.parseInt(A_V3));


                    String flagAEnd = msg.substring(34,38); // 0D0A


                    String flagB =  msg.substring(38,40);

                    String B_T1 = ToolUntil.HexToDec(msg.substring(40,42))+"."+ToolUntil.HexToDec(msg.substring(42,44));
                    String B_T2 = ToolUntil.HexToDec(msg.substring(44,46))+"."+ToolUntil.HexToDec(msg.substring(46,48));
                    String B_T3 = ToolUntil.HexToDec(msg.substring(48,50))+"."+ToolUntil.HexToDec(msg.substring(50,52));
                    String B_T4 = ToolUntil.HexToDec(msg.substring(52,54))+"."+ToolUntil.HexToDec(msg.substring(54,56));
                    String B_T5 = ToolUntil.HexToDec(msg.substring(56,58))+"."+ToolUntil.HexToDec(msg.substring(58,60));
                    String B_T6 = ToolUntil.HexToDec(msg.substring(60,62))+"."+ToolUntil.HexToDec(msg.substring(62,64));
                    String B_H1 = ToolUntil.HexToDec(msg.substring(64,66))+"."+ToolUntil.HexToDec(msg.substring(66,68));
                    String B_H2 = ToolUntil.HexToDec(msg.substring(68,70))+"."+ToolUntil.HexToDec(msg.substring(70,72));

                    records.setbT1(Double.parseDouble(B_T1));
                    records.setbT2(Double.parseDouble(B_T2));
                    records.setbT3(Double.parseDouble(B_T3));
                    records.setbT4(Double.parseDouble(B_T4));
                    records.setbT5(Double.parseDouble(B_T5));
                    records.setbT6(Double.parseDouble(B_T6));
                    records.setbH1(Double.parseDouble(B_H1));
                    records.setbH2(Double.parseDouble(B_H2));


                    String B_AT1 = ToolUntil.HexToDec(msg.substring(72,76));
                    String B_AT2 = ToolUntil.HexToDec(msg.substring(76,80));

                    records.setbAt1(Integer.parseInt(B_AT1));
                    records.setbAt2(Integer.parseInt(B_AT2));


                    String flagBEnd = msg.substring(80,84); // 0D0A


                    String flagC =  msg.substring(84,86);


                    String C_CO = ToolUntil.HexToDec(msg.substring(86,90));
                    String C_CH4 = ToolUntil.HexToDec(msg.substring(90,94));

                    records.setcCo(Integer.parseInt(C_CO));
                    records.setcCh4(Integer.parseInt(C_CH4));


                    String C_O2 = ToolUntil.HexToDec(msg.substring(94,96))+"."+ToolUntil.HexToDec(msg.substring(96,98));
                    String C_T = ToolUntil.HexToDec(msg.substring(98,100))+"."+ToolUntil.HexToDec(msg.substring(100,102));
                    String C_H = ToolUntil.HexToDec(msg.substring(102,104))+"."+ToolUntil.HexToDec(msg.substring(104,106));

                    records.setcO2(Double.parseDouble(C_O2));
                    records.setcT(Double.parseDouble(C_T));
                    records.setcH(Double.parseDouble(C_H));


                    String flagCEnd = msg.substring(106,110); // 0D0A


                    String flagD =  msg.substring(110,112);

                    String D_X = ToolUntil.HexToDec(msg.substring(112,114));
                    String D_X_Value = ToolUntil.HexToDec(msg.substring(114,116))+"."+ToolUntil.HexToDec(msg.substring(116,118));


                    String D_Y = ToolUntil.HexToDec(msg.substring(118,120));
                    String D_Y_Value = ToolUntil.HexToDec(msg.substring(120,122))+"."+ToolUntil.HexToDec(msg.substring(122,124));


                    String D_Z = ToolUntil.HexToDec(msg.substring(124,126));
                    String D_Z_Value = ToolUntil.HexToDec(msg.substring(126,128))+"."+ToolUntil.HexToDec(msg.substring(128,130));

                    records.setdX(Integer.parseInt(D_X));
                    records.setdY(Integer.parseInt(D_Y));
                    records.setdZ(Integer.parseInt(D_Z));
                    records.setdXValue(Double.parseDouble(D_X_Value));
                    records.setdYValue(Double.parseDouble(D_Y_Value));
                    records.setdZValue(Double.parseDouble(D_Z_Value));


                    String flagDEnd = msg.substring(130,134); //

                    records.setFrame(msg);

                    recordsMapper.insert(records);
                    System.out.println("处理完成");

                    // 检测并创建报警信息
                    checkAndCreateWarning(records);

                    // 推送设备状态更新到前端（通过 WebSocket）
                    if (deviceDataPushService != null) {
                        try {
                            deviceDataPushService.pushDeviceStatusUpdate();
                        } catch (Exception pushEx) {
                            System.err.println("推送设备状态更新失败: " + pushEx.getMessage());
                        }
                    } else {
                        System.err.println("推送设备状态更新失败: DeviceDataPushService 未注入");
                    }

                    String answerStr = ToolUntil.asciiToHex("SUCCESS");
                    ctx.channel().write(header + answerStr);
                    ctx.channel().flush();
                } catch (NumberFormatException e) {
                    String answerStr = ToolUntil.asciiToHex("ERROR");
                    ctx.channel().write(header + answerStr);
                    ctx.channel().flush();
                }
            }else {

                String answerStr = ToolUntil.asciiToHex("FAIL");
                ctx.channel().write(header + answerStr);
                ctx.channel().flush();
            }
        };
    }

    /**
     * 检测设备数据并创建报警信息
     * 当电压、电流等值超过一定范围时自动创建报警
     */
    private void checkAndCreateWarning(Records records) {
        if (warningService == null) {
            return;
        }

        Integer deviceNo = records.getDeviceNo();
        StringBuilder warningInfo = new StringBuilder();

        // 电压检测范围：正常范围 0-15V，超过15V或低于0V报警
        int voltageThreshold = 15;
        if (records.getaV1() != null && records.getaV1() > voltageThreshold) {
            warningInfo.append("电压1异常，数值为").append(records.getaV1()).append("V；");
        }
        if (records.getaV2() != null && records.getaV2() > voltageThreshold) {
            warningInfo.append("电压2异常，数值为").append(records.getaV2()).append("V；");
        }
        if (records.getaV3() != null && records.getaV3() > voltageThreshold) {
            warningInfo.append("电压3异常，数值为").append(records.getaV3()).append("V；");
        }

        // 电流检测范围：正常范围 0-10A，超过10A报警
        int currentThreshold = 10;
        if (records.getaA1() != null && records.getaA1() > currentThreshold) {
            warningInfo.append("电流1异常，数值为").append(records.getaA1()).append("A；");
        }
        if (records.getaA2() != null && records.getaA2() > currentThreshold) {
            warningInfo.append("电流2异常，数值为").append(records.getaA2()).append("A；");
        }
        if (records.getaA3() != null && records.getaA3() > currentThreshold) {
            warningInfo.append("电流3异常，数值为").append(records.getaA3()).append("A；");
        }

        // 温度检测范围：正常范围 -20~80℃，超过80℃或低于-20℃报警
        double tempHighThreshold = 80.0;
        double tempLowThreshold = -20.0;
        if (records.getbT1() != null && (records.getbT1() > tempHighThreshold || records.getbT1() < tempLowThreshold)) {
            warningInfo.append("温度1异常，数值为").append(records.getbT1()).append("℃；");
        }
        if (records.getbT2() != null && (records.getbT2() > tempHighThreshold || records.getbT2() < tempLowThreshold)) {
            warningInfo.append("温度2异常，数值为").append(records.getbT2()).append("℃；");
        }
        if (records.getcT() != null && (records.getcT() > tempHighThreshold || records.getcT() < tempLowThreshold)) {
            warningInfo.append("环境温度异常，数值为").append(records.getcT()).append("℃；");
        }

        // 气体浓度检测：CO超过100ppm报警，CH4超过50ppm报警，O2低于19%或高于23%报警
        if (records.getcCo() != null && records.getcCo() > 100) {
            warningInfo.append("CO浓度异常，数值为").append(records.getcCo()).append("ppm；");
        }
        if (records.getcCh4() != null && records.getcCh4() > 50) {
            warningInfo.append("CH4浓度异常，数值为").append(records.getcCh4()).append("ppm；");
        }
        if (records.getcO2() != null && (records.getcO2() < 19.0 || records.getcO2() > 23.0)) {
            warningInfo.append("O2浓度异常，数值为").append(records.getcO2()).append("%；");
        }

        // 如果有报警信息，创建报警记录
        if (warningInfo.length() > 0) {
            String info = warningInfo.toString();
            // 移除最后的分号
            if (info.endsWith("；")) {
                info = info.substring(0, info.length() - 1);
            }
            try {
                warningService.createWarning(deviceNo, info);
                System.out.println("创建报警信息：连接器" + deviceNo + " - " + info);
            } catch (Exception e) {
                System.err.println("创建报警信息失败: " + e.getMessage());
            }
        }
    }

}
