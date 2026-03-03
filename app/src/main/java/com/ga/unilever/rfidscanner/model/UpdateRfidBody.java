package com.ga.unilever.rfidscanner.model;

public class UpdateRfidBody {
    long id;
    long fieldDetailId;
    String rfiDnumber;
    String reason;
    String status;
    String comment;

    public UpdateRfidBody(long id, long fieldDetailId, String rfiDnumber, String reason, String status, String comment) {
        this.id = id;
        this.fieldDetailId = fieldDetailId;
        this.rfiDnumber = rfiDnumber;
        this.reason = reason;
        this.status = status;
        this.comment = comment;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getFieldDetailId() {
        return fieldDetailId;
    }

    public void setFieldDetailId(long fieldDetailId) {
        this.fieldDetailId = fieldDetailId;
    }

    public String getRfiDnumber() {
        return rfiDnumber;
    }

    public void setRfiDnumber(String rfiDnumber) {
        this.rfiDnumber = rfiDnumber;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
