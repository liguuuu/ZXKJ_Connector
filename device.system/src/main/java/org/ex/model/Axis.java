package org.ex.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Axis {
    @JsonProperty("positive")
    private Boolean positive;

    @JsonProperty("value")
    private Double value;

    @JsonCreator
    public Axis(@JsonProperty("positive") Boolean positive, @JsonProperty("value") Double value) {
        this.positive = positive;
        this.value = value;
    }

    public Axis() {

    }

    public Boolean getPositive() {
        return positive;
    }

    public void setPositive(Boolean positive) {
        this.positive = positive;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
}
