package org.ex.domain.device;

import java.util.Date;

public class DeviceFrameRecord {
    private Integer id;
    private String deviceNo;
    private String frameIn;
    private String frameOut;
    private Date createTime;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDeviceNo() {
        return deviceNo;
    }

    public void setDeviceNo(String deviceNo) {
        this.deviceNo = deviceNo;
    }

    public String getFrameIn() {
        return frameIn;
    }

    public void setFrameIn(String frameIn) {
        this.frameIn = frameIn;
    }

    public String getFrameOut() {
        return frameOut;
    }

    public void setFrameOut(String frameOut) {
        this.frameOut = frameOut;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
