package org.ex.model;

public class DeviceStatusDTO {
    private Integer id;
    private String name;
    private String location;
    private String status;
    private String lastUpdate;
    private Integer device_no;
    private EnvironmentA environmentA;
    private EnvironmentB environmentB;
    private EnvironmentC environmentC;
    private EnvironmentD environmentD;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public Integer getDevice_no() {
        return device_no;
    }

    public void setDevice_no(Integer device_no) {
        this.device_no = device_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public EnvironmentA getEnvironmentA() {
        return environmentA;
    }

    public void setEnvironmentA(EnvironmentA environmentA) {
        this.environmentA = environmentA;
    }

    public EnvironmentB getEnvironmentB() {
        return environmentB;
    }

    public void setEnvironmentB(EnvironmentB environmentB) {
        this.environmentB = environmentB;
    }

    public EnvironmentC getEnvironmentC() {
        return environmentC;
    }

    public void setEnvironmentC(EnvironmentC environmentC) {
        this.environmentC = environmentC;
    }

    public EnvironmentD getEnvironmentD() {
        return environmentD;
    }

    public void setEnvironmentD(EnvironmentD environmentD) {
        this.environmentD = environmentD;
    }
}

