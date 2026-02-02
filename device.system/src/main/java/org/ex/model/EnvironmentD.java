package org.ex.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public  class EnvironmentD {
    private Axis d_x;
    private Axis d_y;
    private Axis d_z;

    // Axis represents the X/Y/Z axis with positive value and measurement value



    public Axis getD_x() {
        return d_x;
    }

    public void setD_x(Axis d_x) {
        this.d_x = d_x;
    }

    public Axis getD_y() {
        return d_y;
    }

    public void setD_y(Axis d_y) {
        this.d_y = d_y;
    }

    public Axis getD_z() {
        return d_z;
    }

    public void setD_z(Axis d_z) {
        this.d_z = d_z;
    }
}

