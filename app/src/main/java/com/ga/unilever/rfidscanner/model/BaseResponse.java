package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class BaseResponse implements Serializable {

    @SerializedName("status")
    private boolean responseStatus;

    @Expose
    @SerializedName("code")
    private int responseCode;

    @SerializedName("message")
    private String messages;

    public String getMessages() {
        return messages;
    }

    public void setMessages(String messages) {
        this.messages = messages;
    }

    private Throwable serverError;

    public BaseResponse(Throwable serverError) {
        this.serverError = serverError;
    }

    public boolean isResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(boolean responseStatus) {
        this.responseStatus = responseStatus;
    }

    public int getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }

    public Throwable getServerError() {
        return serverError;
    }

    public void setServerError(Throwable serverError) {
        this.serverError = serverError;
    }
}
