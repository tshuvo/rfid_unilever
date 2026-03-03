package com.ga.unilever.rfidscanner.model;

import com.google.gson.annotations.SerializedName;

public class AssetRfidModel {

    @SerializedName("id")
    String id;
    @SerializedName("fieldDetailId")
    String fieldDetailId;
    @SerializedName("rfiDnumber")
    String rfidNumber;
    @SerializedName("reason")
    String reason;
    @SerializedName("assetSapId")
    String assetSapId;

    @SerializedName("comment")
    String comment;

    @SerializedName("status")
    String status;
    @SerializedName("fieldDetail")
    FieldDetailModel fieldDetail;

    public AssetRfidModel() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFieldDetailId() {
        return fieldDetailId;
    }

    public void setFieldDetailId(String fieldDetailId) {
        this.fieldDetailId = fieldDetailId;
    }

    public String getRfidNumber() {
        return rfidNumber;
    }

    public void setRfidNumber(String rfidNumber) {
        this.rfidNumber = rfidNumber;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAssetSapId() {
        return assetSapId;
    }

    public void setAssetSapId(String assetSapId) {
        this.assetSapId = assetSapId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public FieldDetailModel getFieldDetail() {
        return fieldDetail;
    }

    public void setFieldDetail(FieldDetailModel fieldDetail) {
        this.fieldDetail = fieldDetail;
    }
}
