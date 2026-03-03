package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class PlantDataModel implements Serializable {
    @SerializedName("value")
    String value;

    @SerializedName("text")
    String text;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
