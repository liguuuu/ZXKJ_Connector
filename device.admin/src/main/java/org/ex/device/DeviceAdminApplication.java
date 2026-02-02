package org.ex.device;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.TimeZone;

@SpringBootApplication(scanBasePackages = "org.ex")
@MapperScan("org.ex.**.mapper")
@EnableScheduling
public class DeviceAdminApplication {
    public static void main(String[] args) {

        TimeZone.setDefault(TimeZone.getTimeZone("GMT+8"));
        SpringApplication.run(DeviceAdminApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  设备服务端启动成功   ლ(´ڡ`ლ)ﾞ  \n" +
                " ''-'   `'-'    `-..-'              ");
    }
}
