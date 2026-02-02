package org.ex.model;

public class DeviceHistory {
    private int id;
    private String time;
    private String date;
    private String status;
    private EnvironmentA environmentA;
    private EnvironmentB environmentB;
    private EnvironmentC environmentC;
    private EnvironmentD environmentD;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
