package org.ex.domain.device;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * 设备记录实体类
 */
public class Records {
    private Integer id;
    private Integer deviceNo;
    private Integer aV1;
    private Integer aV2;
    private Integer aV3;
    private Integer aA1;
    private Integer aA2;
    private Integer aA3;
    private Double bT1;
    private Double bT2;
    private Double bT3;
    private Double bT4;
    private Double bT5;
    private Double bT6;
    private Double bH1;
    private Double bH2;
    private Integer bAt1;
    private Integer bAt2;
    private Integer cCo;
    private Integer cCh4;
    private Double cO2;
    private Double cT;
    private Double cH;


    private Integer dX;
    private Integer dY;
    private Integer dZ;


    private Double dXValue;
    private Double dYValue;
    private Double dZValue;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    private String frame;

    // 构造方法
    public Records() {
    }

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getDeviceNo() {
        return deviceNo;
    }

    public void setDeviceNo(Integer deviceNo) {
        this.deviceNo = deviceNo;
    }

    public Integer getaV1() {
        return aV1;
    }

    public void setaV1(Integer aV1) {
        this.aV1 = aV1;
    }

    public Integer getaV2() {
        return aV2;
    }

    public void setaV2(Integer aV2) {
        this.aV2 = aV2;
    }

    public Integer getaV3() {
        return aV3;
    }

    public void setaV3(Integer aV3) {
        this.aV3 = aV3;
    }

    public Integer getaA1() {
        return aA1;
    }

    public void setaA1(Integer aA1) {
        this.aA1 = aA1;
    }

    public Integer getaA2() {
        return aA2;
    }

    public void setaA2(Integer aA2) {
        this.aA2 = aA2;
    }

    public Integer getaA3() {
        return aA3;
    }

    public void setaA3(Integer aA3) {
        this.aA3 = aA3;
    }

    public Double getbT1() {
        return bT1;
    }

    public void setbT1(Double bT1) {
        this.bT1 = bT1;
    }

    public Double getbT2() {
        return bT2;
    }

    public void setbT2(Double bT2) {
        this.bT2 = bT2;
    }

    public Double getbT3() {
        return bT3;
    }

    public void setbT3(Double bT3) {
        this.bT3 = bT3;
    }

    public Double getbT4() {
        return bT4;
    }

    public void setbT4(Double bT4) {
        this.bT4 = bT4;
    }

    public Double getbT5() {
        return bT5;
    }

    public void setbT5(Double bT5) {
        this.bT5 = bT5;
    }

    public Double getbT6() {
        return bT6;
    }

    public void setbT6(Double bT6) {
        this.bT6 = bT6;
    }

    public Double getbH1() {
        return bH1;
    }

    public void setbH1(Double bH1) {
        this.bH1 = bH1;
    }

    public Double getbH2() {
        return bH2;
    }

    public void setbH2(Double bH2) {
        this.bH2 = bH2;
    }

    public Integer getbAt1() {
        return bAt1;
    }

    public void setbAt1(Integer bAt1) {
        this.bAt1 = bAt1;
    }

    public Integer getbAt2() {
        return bAt2;
    }

    public void setbAt2(Integer bAt2) {
        this.bAt2 = bAt2;
    }

    public Integer getcCo() {
        return cCo;
    }

    public void setcCo(Integer cCo) {
        this.cCo = cCo;
    }

    public Integer getcCh4() {
        return cCh4;
    }

    public void setcCh4(Integer cCh4) {
        this.cCh4 = cCh4;
    }

    public Double getcO2() {
        return cO2;
    }

    public void setcO2(Double cO2) {
        this.cO2 = cO2;
    }

    public Double getcT() {
        return cT;
    }

    public void setcT(Double cT) {
        this.cT = cT;
    }

    public Double getcH() {
        return cH;
    }

    public void setcH(Double cH) {
        this.cH = cH;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getFrame() {
        return frame;
    }

    public void setFrame(String frame) {
        this.frame = frame;
    }

    public Integer getdX() {
        return dX;
    }

    public void setdX(Integer dX) {
        this.dX = dX;
    }

    public Integer getdY() {
        return dY;
    }

    public void setdY(Integer dY) {
        this.dY = dY;
    }

    public Integer getdZ() {
        return dZ;
    }

    public void setdZ(Integer dZ) {
        this.dZ = dZ;
    }

    public Double getdXValue() {
        return dXValue;
    }

    public void setdXValue(Double dXValue) {
        this.dXValue = dXValue;
    }

    public Double getdYValue() {
        return dYValue;
    }

    public void setdYValue(Double dYValue) {
        this.dYValue = dYValue;
    }

    public Double getdZValue() {
        return dZValue;
    }

    public void setdZValue(Double dZValue) {
        this.dZValue = dZValue;
    }

    @Override
    public String toString() {
        return "Records{" +
                "id=" + id +
                ", deviceNo=" + deviceNo +
                ", aV1=" + aV1 +
                ", aV2=" + aV2 +
                ", aV3=" + aV3 +
                ", aA1=" + aA1 +
                ", aA2=" + aA2 +
                ", aA3=" + aA3 +
                ", bT1=" + bT1 +
                ", bT2=" + bT2 +
                ", bT3=" + bT3 +
                ", bT4=" + bT4 +
                ", bT5=" + bT5 +
                ", bT6=" + bT6 +
                ", bH1=" + bH1 +
                ", bH2=" + bH2 +
                ", bAt1=" + bAt1 +
                ", bAt2=" + bAt2 +
                ", cCo=" + cCo +
                ", cCh4=" + cCh4 +
                ", cO2=" + cO2 +
                ", cT=" + cT +
                ", cH=" + cH +
                ", createTime=" + createTime +
                ", frame='" + frame + '\'' +
                '}';
    }
}