package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class UpdateRfidResponse implements Serializable {

    @SerializedName("id")
    public long id;

    @SerializedName("success")
    public boolean success;

    @SerializedName("message")
    public String message;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}