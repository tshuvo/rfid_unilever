package com.ga.unilever.rfidscanner.model;

public class MultiSelectLocationDataModel {
    private String text;
    private String value;
    private boolean isChecked;

    public MultiSelectLocationDataModel(String text, String value, boolean isChecked) {
        this.text = text;
        this.value = value;
        this.isChecked = isChecked;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public void toggleChecked() {
        isChecked = !isChecked;
    }
}
