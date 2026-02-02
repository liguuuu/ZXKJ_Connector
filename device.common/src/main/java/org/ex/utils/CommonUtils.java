package org.ex.utils;

import java.math.BigDecimal;

/**
 * weather-permit -- CommonUtils
 *
 * @author lYJ
 * @create: 2024/8/21
 */

public class CommonUtils {

    /**
     * 计算两个经纬度坐标之间的距离 单位 公里
     *
     * @param centerLng
     * @param centerLat
     * @param lng
     * @param lat
     * @return
     */
    public static double getDistance(BigDecimal centerLng, BigDecimal centerLat, BigDecimal lng, BigDecimal lat) {
        // 地球半径，单位：千米
        int r = 6371;
        double radLat1 = Math.toRadians(centerLat.doubleValue());
        double radLat2 = Math.toRadians(lat.doubleValue());
        double a = radLat1 - radLat2;
        double b = Math.toRadians(centerLng.doubleValue()) - Math.toRadians(lng.doubleValue());
        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2)
                + Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
        s *= r;
        return s;
    }
}
